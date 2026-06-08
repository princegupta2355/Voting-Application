package com.example.VotingApp.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.example.VotingApp.entity.Vote;

public interface voteRepository extends JpaRepository<Vote, Long> {

}
