package com.example.demo.service;

import com.example.demo.Entity.Trainer;

public interface TrainerService {

	public void addTrainer(Trainer trainer);
	public Trainer updateTrainerProfile(int id, Trainer trainer);	
	public void deleteTrainer(int id);
	public Trainer getTrainer(int id);
	public String assignBatchTrainer(int id, int batchId);
	
}
