package com.example.VotingApp.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.example.VotingApp.entity.Voter;

public interface voterRepository extends JpaRepository<Voter, Long>{
	Boolean existsByEmail(String email);

}
