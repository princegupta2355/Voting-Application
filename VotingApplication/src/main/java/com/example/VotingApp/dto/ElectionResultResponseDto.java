package com.example.VotingApp.dto;

import lombok.Data;

@Data
public class ElectionResultResponseDto {
private String electionname;
private int totalVotes;
private Long winnerId;
private Long winnerVotes;
}
