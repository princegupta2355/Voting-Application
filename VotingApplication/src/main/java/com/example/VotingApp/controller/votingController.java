package com.example.VotingApp.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.HttpStatusCode;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.VotingApp.dto.voteRequestDto;
import com.example.VotingApp.dto.voteResponseDto;
import com.example.VotingApp.entity.Vote;
import com.example.VotingApp.service.votingService;

import jakarta.validation.Valid;

@RestController
@RequestMapping("/api/votes")
public class votingController {

	private votingService votingService;

	@Autowired
	public votingController(votingService votingService) {
	
		this.votingService = votingService;
	}
	@PostMapping("/cast")
	public ResponseEntity<voteResponseDto> castvote(@RequestBody  @Valid voteRequestDto voterequest){
		Vote vote=votingService.castVote(voterequest.getCandidateId(), voterequest.getVoterId());
		voteResponseDto voteresponse=new voteResponseDto("vote casted successfully",true,vote.getVoterId(),vote.getCandidateId());
		return new ResponseEntity<>(voteresponse,HttpStatus.CREATED);
		}
	@GetMapping()
	public ResponseEntity<List<Vote>> GetAllVotes(){
		List<Vote> votes=votingService.GetAllVotes();
		return new ResponseEntity<>(votes,HttpStatus.OK);
	}
	
}
