package com.example.demo.Repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Service;

import com.example.demo.Entity.Batch;

@Service
public interface BatchRepository extends JpaRepository<Batch, Integer> {

}
