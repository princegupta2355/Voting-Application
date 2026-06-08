package com.example.VotingApp.exceptionHandler;

public class VoteNotAllowedException extends RuntimeException {
public VoteNotAllowedException(String message) {
	super(message);
}
}
