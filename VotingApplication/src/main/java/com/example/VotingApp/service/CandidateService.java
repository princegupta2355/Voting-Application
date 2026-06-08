package com.example.VotingApp.service;

import java.util.List;

import org.springframework.aop.ThrowsAdvice;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.VotingApp.entity.Candidate;
import com.example.VotingApp.entity.Vote;
import com.example.VotingApp.exceptionHandler.ResourceNotFoundException;
import com.example.VotingApp.repository.candidateRepository;

@Service
public class CandidateService {
 private candidateRepository candidaterepository;

 @Autowired
 public CandidateService(candidateRepository candidateRepository) {
	this.candidaterepository = candidateRepository;
 }
 public Candidate AddCandidate(Candidate candidate) {
	 return candidaterepository.save(candidate);
	 
 }
 public List<Candidate> GetAllCandiadte(){
	 return candidaterepository.findAll() ;
	 
 }
 public Candidate GetCandidateById(Long id) {
	 Candidate candidate=candidaterepository.findById(id).orElse(null);
	 if(candidate==null) {
		 throw new ResourceNotFoundException("candidate with id: "+id+" does not exist");
	 }
	 return candidate;
 }
 public Candidate UpdateCandidate(Long id, Candidate upcandidate) {
	 Candidate candidate=candidaterepository.findById(id).orElse(null);
	 if(candidate==null) {
		 throw new ResourceNotFoundException("candidate with id: "+id+" does not exist");
	 }
	 if(upcandidate.getName()!=null)
	 candidate.setName(upcandidate.getName());
	 if(upcandidate.getParty()!=null)
	 candidate.setParty(upcandidate.getParty());
	 return candidaterepository.save(candidate);
 }
 public void DeleteCandidate(Long id) {
	 Candidate candidate=GetCandidateById(id);
	 List<Vote> votes=candidate.getVotes();
	 for(Vote v: votes) {
		 v.setCandidate(null);
	 }
	 candidate.getVotes().clear();
	 candidaterepository.delete(candidate);
 }
}
