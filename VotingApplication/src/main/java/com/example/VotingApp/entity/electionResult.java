package com.example.VotingApp.entity;

import com.fasterxml.jackson.annotation.JsonIgnore;
import com.fasterxml.jackson.annotation.JsonProperty;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.OneToOne;
import jakarta.validation.constraints.NotBlank;
import lombok.Data;

@Data
@Entity
public class electionResult {
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
private Long id;
	
	@NotBlank(message = "The name of the election is required eg. LOKSABHA,VIDHANSABHA")
private String electionName;
	
private int totalVote;

@OneToOne
@JoinColumn(name = "winner_id")
@JsonIgnore
private Candidate winner;

@JsonProperty
public Long getWinnerId() {
	return winner!=null?winner.getId():null;
}
}
