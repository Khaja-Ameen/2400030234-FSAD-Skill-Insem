package com.example.demo.service.impl;

import org.springframework.beans.factory.annotation.Autowired;

import com.example.demo.model.Transport;
import com.example.demo.repo.Repository;
import com.example.demo.service.Service;

@org.springframework.stereotype.Service
public class ServiceImpl implements Service {

    @Autowired
    private Repository repo;

    @Override
    public Transport addTransport(Transport t) {
        return repo.save(t);
    }

    @Override
    public String deleteTransport(int id) {
        repo.deleteById(id);
        return "Transport Deleted Successfully";
    }
}