package com.copa.mundo.controllers;

import java.net.URI;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.servlet.support.ServletUriComponentsBuilder;

import com.copa.mundo.dtos.TimesRequest;
import com.copa.mundo.dtos.TimesResponse;
import com.copa.mundo.entities.Times;
import com.copa.mundo.services.TimesService;

@RestController
@RequestMapping("/times")
@CrossOrigin
public class TimesController {

    @Autowired
    private TimesService service;

    @GetMapping
    public ResponseEntity<List<TimesResponse>> getAll() {
        return ResponseEntity.ok(service.findAll());
    }

    @GetMapping("{id}")
    public ResponseEntity<TimesResponse> getById(@PathVariable long id){
        return ResponseEntity.ok(service.findById(id));
    }

    @DeleteMapping("{id}")
    public ResponseEntity<Void> deleteById(@PathVariable long id){
        service.deleteById(id);
        return ResponseEntity.noContent().build();
    }

    @PostMapping
    public ResponseEntity<TimesResponse> save(@RequestBody TimesRequest times){
        TimesResponse t = service.save(times);

         URI location = ServletUriComponentsBuilder
                       .fromCurrentRequest()
                       .path("/{id}")
                       .buildAndExpand(t.id())
                       .toUri();
        
        return ResponseEntity.created(location).body(t);
    }

    @PutMapping("{id}")
     public ResponseEntity<Void> update(@PathVariable long id,
                                       @RequestBody TimesRequest times){
        service.update(times, id);
        return ResponseEntity.noContent().build();
                                       }
}
