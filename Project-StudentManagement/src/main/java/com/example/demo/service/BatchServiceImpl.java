package com.example.demo.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import com.example.demo.Entity.Batch;
import com.example.demo.Repository.BatchRepository;
import com.example.demo.UserServiceException.UserServiceException;

@Service
public class BatchServiceImpl implements BatchService{
 
	 @Autowired
	 BatchRepository batchRepository;
	
	@Override
	public void addBatch(Batch batch) {
		// TODO Auto-generated method stub
		
	       batchRepository.save(batch);
		
	}

	@Override
	public List<Batch> getAllBatches() {
		// TODO Auto-generated method stub
		
		return  batchRepository.findAll();
 	}
	
	@Override
	public void deleteBatchId(int id) {
		// TODO Auto-generated method stub
		batchRepository.deleteById(id);
	}

}
