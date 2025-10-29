package com.example.demo.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;

import com.example.demo.Entity.Batch;
import com.example.demo.Entity.Trainer;
import com.example.demo.Repository.BatchRepository;
import com.example.demo.Repository.TrainerRepository;
import com.example.demo.UserServiceException.UserServiceException;

@Service
public class TrainerServiceImpl implements TrainerService {

	   @Autowired
	   TrainerRepository trainerRepository;
	   
	   @Autowired
	   BatchRepository batchRepository;
	
	@Override
	public void addTrainer(Trainer trainer) {
		// TODO Auto-generated method stub
		
		trainerRepository.save(trainer);
		
	}

	@Override
	public Trainer updateTrainerProfile(int id, Trainer trainere) {
		// TODO Auto-generated method stub
		 
     Trainer existingtrainer =trainerRepository.findById(id).orElseThrow(() -> 
                            new UserServiceException("Trainer is not found",HttpStatus.NOT_FOUND));
		            
     existingtrainer.setName(trainere.getName());
     existingtrainer.setEmail(trainere.getEmail());
     existingtrainer.setPhoneNumber(trainere.getPhoneNumber());
     existingtrainer.setBatches(trainere.getBatches());
     existingtrainer.setCourses(trainere.getCourses());
     existingtrainer.setExpertise(trainere.getExpertise());
     existingtrainer.setExperience(trainere.getExperience());
		
		return trainerRepository.save(existingtrainer);
	}

	@Override
	public void deleteTrainer(int id) {
		// TODO Auto-generated method stub
		
		trainerRepository.deleteById(id);
	}

	@Override
	public Trainer getTrainer(int id) {
		// TODO Auto-generated method stub
		
		return trainerRepository.findById(id).get();
		
	}
	
	public String assignBatchTrainer(int id, int batchId){
		
		Trainer trainer = trainerRepository.findById(id).orElseThrow(() -> 
        new UserServiceException("Trainer is not assign in Batch",HttpStatus.NOT_FOUND));
        
		Batch batch = batchRepository.findById(batchId).orElseThrow (() ->
		         new UserServiceException("Batch is not found",HttpStatus.NOT_FOUND));
		
		
		    batch.setTrainer(trainer);
		   batchRepository.save(batch);
		
		   return "Batch assigned to Trainer succssfully";
	}
	
}
