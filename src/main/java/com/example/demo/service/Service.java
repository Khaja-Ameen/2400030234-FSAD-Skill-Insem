package com.example.demo.service;

import com.example.demo.model.Transport;

public interface Service {

    public Transport addTransport(Transport t);

    public String deleteTransport(int id);
}