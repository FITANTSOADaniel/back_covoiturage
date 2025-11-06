package com.example.demo.trajet;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping(path = "api/trajet")
public class TrajetController {

    private final TrajetService trajetService;

    @Autowired
    public TrajetController(TrajetService trajetService) {
        this.trajetService = trajetService;
    }

    @GetMapping
    public List<Trajet> getUsers(){
        return trajetService.getUsers();
    }

    @GetMapping(path="{trajetId}")
    public Optional<Trajet> getTrajet(@PathVariable("trajetId") Long trajetId){
        return trajetService.getTrajet(trajetId);
    }
}
