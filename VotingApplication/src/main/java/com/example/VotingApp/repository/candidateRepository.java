package com.example.VotingApp.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import com.example.VotingApp.entity.Candidate;

public interface candidateRepository extends JpaRepository<Candidate, Long>{
   List<Candidate> findAllByOrderByVoteCountDesc();
}
