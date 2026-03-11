package com.example.demo.repo;

import org.springframework.data.jpa.repository.JpaRepository;
import com.example.demo.model.Transport;

public interface Repository extends JpaRepository<Transport, Integer> {

}