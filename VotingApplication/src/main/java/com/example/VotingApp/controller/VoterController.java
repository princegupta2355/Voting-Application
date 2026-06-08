package com.example.VotingApp.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.VotingApp.entity.Voter;
import com.example.VotingApp.service.VoterService;

import jakarta.validation.Valid;

@RestController
@RequestMapping("/api/voters")
@CrossOrigin
public class VoterController {
private VoterService voterservice;

@Autowired
public VoterController(VoterService voterservice) {
	this.voterservice = voterservice;
}
@PostMapping("/register")
public ResponseEntity<Voter> registervoter(@RequestBody @Valid Voter voter1){
	Voter savedvoter = voterservice.registerVoter(voter1);
	return new ResponseEntity<> (savedvoter,HttpStatus.CREATED);
}
@GetMapping("/{id}")
public ResponseEntity<Voter> GetVoterById(@PathVariable Long id){
	Voter voter1=voterservice.GetVoterById(id);
	return new ResponseEntity<>(voter1,HttpStatus.OK);
}
@GetMapping()
public ResponseEntity<List<Voter>> GetAllVoters(){
	List<Voter> voterlist=voterservice.GetAllVoters();
	return new ResponseEntity<>(voterlist,HttpStatus.OK);
}
@PutMapping("/update/{id}")
public String UpdateVoter(@PathVariable Long id, @RequestBody Voter voter) {
	voterservice.UpdateVoter(id, voter);
	return "voter updated successfully";
}
@DeleteMapping("/delete/{id}")
public ResponseEntity<String> DeleteVoter(@PathVariable Long id){
	voterservice.DeleteVoter(id);
	return new ResponseEntity<>("voter with id: "+id+" deleted successfully",HttpStatus.OK);
}

}
