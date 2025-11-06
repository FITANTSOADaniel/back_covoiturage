package com.example.demo.trajet;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class TrajetService {
    private final TrajetRepository trajetRepository;

    @Autowired
    public TrajetService(TrajetRepository trajetRepository) {
        this.trajetRepository = trajetRepository;
    }

    public List<Trajet> getUsers(){
        return trajetRepository.findAll();
    }
    public Optional<Trajet> getTrajet(Long trajetId) {
        return trajetRepository.findById(trajetId);
    }
}
