package com.example.demo.Controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.demo.Entity.Batch;
import com.example.demo.service.BatchService;

@RestController
public class BatchController {

	@Autowired
	BatchService batchService;

	@PostMapping("/Batch")
	public String addBatch(@RequestBody Batch batch) {

		batchService.addBatch(batch);
		
		return "Batch Added";
	}
	
	  @GetMapping("getBatches")
	    public List<Batch> getAllBatches(){
	    	
	    	return batchService.getAllBatches();
	    }
	  
	  @DeleteMapping("deleteByBatch/{id}")
	  public String deleteBatchId(@PathVariable int id) {
		  
		  batchService.deleteBatchId(id);
		  
		  return "Delete Batch";
	  }

}
