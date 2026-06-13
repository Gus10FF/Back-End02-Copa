package com.copa.mundo.services;


import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.copa.mundo.dtos.TimesRequest;
import com.copa.mundo.dtos.TimesResponse;
import com.copa.mundo.entities.Times;
import com.copa.mundo.mappers.TimesMapper;
import com.copa.mundo.repositories.TimesRepository;

import jakarta.persistence.EntityNotFoundException;

@Service
public class TimesService {

    @Autowired
    private TimesRepository repository;

    public List<TimesResponse> findAll() {
        return repository.findAll().stream().map(TimesMapper::toDTO).toList();
    }

     public TimesResponse findById(Long id) {
        return repository.findById(id)
                         .map(TimesMapper::toDTO)
                         .orElseThrow(() -> new EntityNotFoundException("Time não encontrado"));
    }


    public void deleteById(Long id)
    {
        if(repository.existsById(id))
            repository.deleteById(id);
        else
           throw new EntityNotFoundException("Time não cadastrado");
    }

    public TimesResponse save(TimesRequest times)
    {
         Times t = repository.save(TimesMapper.toEntity(times));
         return TimesMapper.toDTO(t);
    }

    public void update(TimesRequest times, Long id)
    {
        Times t = repository.findById(id)
                            .orElseThrow(() -> new EntityNotFoundException("Time não cadastrado"));

        t.setNational(times.national());
        t.setTrainer(times.trainer());
        t.setDate(times.date());
        t.setFisic(times.fisic());

        repository.save(t);


    }

}