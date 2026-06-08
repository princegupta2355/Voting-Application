package com.example.VotingApp.service;

import java.util.List;

import org.springframework.stereotype.Service;

import com.example.VotingApp.entity.Candidate;
import com.example.VotingApp.entity.Vote;
import com.example.VotingApp.entity.Voter;
import com.example.VotingApp.exceptionHandler.ResourceNotFoundException;
import com.example.VotingApp.exceptionHandler.VoteNotAllowedException;
import com.example.VotingApp.repository.candidateRepository;
import com.example.VotingApp.repository.voteRepository;
import com.example.VotingApp.repository.voterRepository;

import jakarta.transaction.Transactional;

@Service
public class votingService {

	private voteRepository voterepository;
	private candidateRepository candidaterepository;
	private voterRepository voterrepository;
	public votingService(voteRepository voteRepository, candidateRepository candidateRepository, voterRepository voterrepository) {

		this.voterepository = voteRepository;
		this.candidaterepository = candidateRepository;
		this.voterrepository = voterrepository;
	}
	@Transactional
	public Vote castVote(Long candidateid,Long voterid) {
		if(!voterrepository.existsById(voterid)) {
			throw new ResourceNotFoundException("the voter with id: "+voterid+" does not exist");
		}
		
		if(!candidaterepository.existsById(candidateid)) {
			throw new ResourceNotFoundException("the candidate with id: "+candidateid+" does not exist");
		}
		Voter voter=voterrepository.findById(voterid).get();
		if(voter.isHasvoted()) {
			throw new VoteNotAllowedException("voter id: "+voterid+" has already casted vote");
		}
		Candidate candidate=candidaterepository.findById(candidateid).get();
		Vote vote =new Vote();
		vote.setVoter(voter);
		vote.setCandidate(candidate);
//		voterepository.save(vote);
		
		candidate.setVoteCount(candidate.getVoteCount()+1);
		candidaterepository.save(candidate);
		voter.setVote(vote);
		voter.setHasvoted(true);
		voterrepository.save(voter);
		return vote;
	}
	public List<Vote> GetAllVotes(){
		return voterepository.findAll();
		}
	
	
}
