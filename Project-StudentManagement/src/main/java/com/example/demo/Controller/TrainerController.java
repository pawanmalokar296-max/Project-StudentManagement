package com.example.demo.Controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.demo.Entity.Trainer;
import com.example.demo.service.TrainerService;

@RestController
@RequestMapping("/trainers")
public class TrainerController {

	@Autowired  
	TrainerService trainerService;  
   
	@PostMapping("/Trainer")
	public void addTrainer(@RequestBody Trainer trainer) {
		
		trainerService.addTrainer(trainer);
		
	}
	
	@PutMapping("/update,{id}")
	public Trainer updateTrainerProfile(@PathVariable int id,@RequestBody Trainer trainer) {
		
		return trainerService.updateTrainerProfile(id, trainer);
	}
	
	@DeleteMapping("/{id}")
	public String deleteTrainer(@PathVariable int id) {
		
		trainerService.deleteTrainer(id);
		
		return "Trainer deleted Successfully";
	}
	
	@GetMapping("/{id}")
	public Trainer getTrainer(@PathVariable int id) {
		
		return trainerService.getTrainer(id);
		
	}
	
	@PostMapping("/{id}/assign-batch/{batchId}")
	public String assignBatchTrainer(@PathVariable int id,@PathVariable int batchId) {

		 return trainerService.assignBatchTrainer(id, batchId);
		   
	}
	
}
