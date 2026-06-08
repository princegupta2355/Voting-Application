package com.example.VotingApp.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.example.VotingApp.entity.electionResult;
import java.util.Optional;


public interface electionResultRepository extends JpaRepository<electionResult, Long> {
  Optional<electionResult>  findByElectionName(String electionName);
}
