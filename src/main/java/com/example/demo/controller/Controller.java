package com.example.demo.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import com.example.demo.model.Transport;
import com.example.demo.service.Service;

@RestController
@RequestMapping("/transport")
public class Controller {

    @Autowired
    private Service service;

    @PostMapping("/add")
    public Transport addTransport(@RequestBody Transport t) {
        return service.addTransport(t);
    }

    @DeleteMapping("/delete/{id}")
    public String deleteTransport(@PathVariable int id) {
        return service.deleteTransport(id);
    }
}