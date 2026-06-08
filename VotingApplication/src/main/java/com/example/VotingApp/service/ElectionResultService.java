package com.example.VotingApp.service;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.VotingApp.entity.Candidate;
import com.example.VotingApp.entity.electionResult;
import com.example.VotingApp.exceptionHandler.ResourceNotFoundException;
import com.example.VotingApp.repository.candidateRepository;
import com.example.VotingApp.repository.electionResultRepository;
import com.example.VotingApp.repository.voteRepository;

@Service
public class ElectionResultService {
 private candidateRepository candidateRepository;
 private electionResultRepository electionResultRepository;
 private voteRepository voteRepository;
 @Autowired
 public ElectionResultService(com.example.VotingApp.repository.candidateRepository candidateRepository,
		com.example.VotingApp.repository.electionResultRepository electionResultRepository,
		com.example.VotingApp.repository.voteRepository voteRepository) {
	
	this.candidateRepository = candidateRepository;
	this.electionResultRepository = electionResultRepository;
	this.voteRepository = voteRepository;
 }
 public electionResult declareElectionResult(String electionName) {
	 Optional<electionResult> existingResult=this.electionResultRepository.findByElectionName(electionName);
	 if(existingResult.isPresent()) {
		 return existingResult.get();
		 
	 }
	 if(voteRepository.count()==0) {
		 throw new IllegalStateException("can not declare the result as no votes have been");
	 }
	 List<Candidate> allCandidate=candidateRepository.findAllByOrderByVoteCountDesc();
	 if(allCandidate.isEmpty()) {
		 throw new ResourceNotFoundException("No candidate avialable"); 
	 }
	 Candidate winner=allCandidate.get(0);
	 int totalVotes=0;
	 for(Candidate candidate:allCandidate) {
		 totalVotes+=candidate.getVoteCount();
	 }
	 electionResult result=new electionResult();
	 result.setElectionName(electionName);
	 result.setWinner(winner);
	 result.setTotalVote(totalVotes);
	 return electionResultRepository.save(result);
 }
 public List<electionResult> getAllResult(){
	 return electionResultRepository.findAll();
 }
 
}
