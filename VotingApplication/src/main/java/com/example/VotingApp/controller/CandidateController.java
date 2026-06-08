package com.example.VotingApp.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.VotingApp.entity.Candidate;
import com.example.VotingApp.entity.Voter;
import com.example.VotingApp.repository.candidateRepository;
import com.example.VotingApp.service.CandidateService;

import jakarta.validation.Valid;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestParam;


@RestController
@RequestMapping("/api/candidate")
@CrossOrigin
public class CandidateController {
private CandidateService candidateService;

@Autowired
public CandidateController(CandidateService candidateService) {
	this.candidateService = candidateService;
}

@PostMapping("/register")
public ResponseEntity<Candidate> RegisterCandidate(@RequestBody @Valid Candidate c){
	Candidate candidate=candidateService.AddCandidate(c);
	return new ResponseEntity<>(candidate,HttpStatus.CREATED);
}
@GetMapping("/{id}")
public ResponseEntity<Candidate> getcandidate(@PathVariable long id) {
    Candidate candidate=candidateService.GetCandidateById(id);
    return new ResponseEntity<>(candidate,HttpStatus.OK);
}

@GetMapping()
public ResponseEntity<List<Candidate>> GetAllCandidate(){
	List<Candidate> candidatelist=candidateService.GetAllCandiadte();
	return new ResponseEntity<>(candidatelist,HttpStatus.OK);
	}

@PutMapping("/update/{id}")
public String UpdateCandidate(@PathVariable Long id , @RequestBody Candidate c) {
	candidateService.UpdateCandidate(id, c);
	return "voter updated successfully";
}
@DeleteMapping("/delete/{id}")
public ResponseEntity<String> DeleteCandidate(@PathVariable long id){
	candidateService.DeleteCandidate(id);
	return new ResponseEntity<>("Candidate with id: "+id+" deleted successfully",HttpStatus.OK);
}
}