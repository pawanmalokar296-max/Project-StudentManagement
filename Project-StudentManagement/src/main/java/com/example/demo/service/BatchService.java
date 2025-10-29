package com.example.demo.service;

import java.util.List;

import com.example.demo.Entity.Batch;

public interface BatchService {
                 
	public void addBatch(Batch batch);
	public List<Batch> getAllBatches();
	public void deleteBatchId(int id);
}
