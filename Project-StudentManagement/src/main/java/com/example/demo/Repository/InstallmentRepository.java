package com.example.demo.Repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.example.demo.Entity.Installment;

public interface InstallmentRepository extends JpaRepository<Installment, Integer>{

}
