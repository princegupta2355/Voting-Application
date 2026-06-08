package com.example.VotingApp.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.VotingApp.entity.Candidate;
import com.example.VotingApp.entity.Vote;
import com.example.VotingApp.entity.Voter;
import com.example.VotingApp.exceptionHandler.DuplicateResourceException;
import com.example.VotingApp.exceptionHandler.ResourceNotFoundException;
import com.example.VotingApp.repository.candidateRepository;
import com.example.VotingApp.repository.voterRepository;

import jakarta.transaction.Transactional;

@Service
public class VoterService {
 private voterRepository voterrepository;
 private candidateRepository candidateRepository;
 @Autowired
 public VoterService(voterRepository voterrepository, candidateRepository candidateRepository) {
	this.voterrepository = voterrepository;
	this.candidateRepository = candidateRepository;
 }
 public Voter registerVoter(Voter voter) {
	 if(voterrepository.existsByEmail(voter.getEmail())) {
		 throw new DuplicateResourceException("Voter with email id: "+voter.getEmail()+" is already exist");
	 }
	 return voterrepository.save(voter);
 }
 public List<Voter> GetAllVoters(){
	 return voterrepository.findAll();
 }
 public Voter GetVoterById(Long id) {
	 Voter voter =voterrepository.findById(id).orElse(null);
	 if(voter==null) {
		 throw new ResourceNotFoundException("voter with id : "+id+" not found");
	 }
	 return voter;
 }
 public Voter UpdateVoter (Long id,Voter updatevoter) {
	 Voter voter=voterrepository.findById(id).orElse(null);
	 if(voter==null) {
		 throw new ResourceNotFoundException("voter with id : "+id+" not found");
	 }
	 if(updatevoter.getName()!=null) {
	 voter.setName(updatevoter.getName());
	 }
	 if(updatevoter.getEmail()!=null) {
	 voter.setEmail(updatevoter.getEmail());
	 }
	return  voterrepository.save(voter);
 }
 @Transactional
 public void DeleteVoter(Long id) {
	 Voter voter=voterrepository.findById(id).orElse(null);
	 if(voter==null) {
		 throw new ResourceNotFoundException("voter with id : "+id+" does not exist");
	 }
	 Vote vote=voter.getVote();
	 if(vote!=null) {
		 Candidate candidate=vote.getCandidate();
		 candidate.setVoteCount(candidate.getVoteCount()-1);
		 candidateRepository.save(candidate);
	 }
	 voterrepository.delete(voter);
 }
 
 
}
