package com.example.VotingApp.dto;

import jakarta.validation.constraints.NotNull;
import lombok.Data;

@Data
public class voteRequestDto {
	@NotNull(message = "voter id is required")
Long voterId;
	
	@NotNull(message = "candidate id is required")
Long candidateId;
}
