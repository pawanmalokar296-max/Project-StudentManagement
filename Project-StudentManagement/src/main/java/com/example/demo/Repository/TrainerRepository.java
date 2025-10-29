package com.example.demo.Repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.example.demo.Entity.Trainer;

public interface TrainerRepository extends JpaRepository<Trainer, Integer>{

}
