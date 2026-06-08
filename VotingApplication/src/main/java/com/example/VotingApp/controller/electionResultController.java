package com.example.VotingApp.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.VotingApp.dto.ElectionResultRequestDto;
import com.example.VotingApp.dto.ElectionResultResponseDto;
import com.example.VotingApp.entity.electionResult;
import com.example.VotingApp.repository.electionResultRepository;
import com.example.VotingApp.service.ElectionResultService;

import jakarta.validation.Valid;

@RestController
@RequestMapping("/api/election-result")
@CrossOrigin
public class electionResultController {

	@Autowired
private ElectionResultService electionResultService;

public electionResultController(ElectionResultService electionResultService) {
	this.electionResultService = electionResultService;
}
@PostMapping("/declare")
public ResponseEntity<ElectionResultResponseDto> delcareElectionResult(@RequestBody @Valid ElectionResultRequestDto electionResultDto){
	electionResult result=electionResultService.declareElectionResult(electionResultDto.getElectionName());
	ElectionResultResponseDto responseDto=new ElectionResultResponseDto();
	responseDto.setElectionname(result.getElectionName());
	responseDto.setTotalVotes(result.getTotalVote());
	responseDto.setWinnerId(result.getWinnerId());
	responseDto.setWinnerVotes(result.getWinner().getVoteCount());
	return ResponseEntity.ok(responseDto);
}
@GetMapping
public ResponseEntity<List<electionResult>> getAllResult(){
	List<electionResult> results=electionResultService.getAllResult();		
	return ResponseEntity.ok(results);
	}
}

