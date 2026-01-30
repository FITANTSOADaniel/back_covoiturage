package com.example.demo.trajet;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

@Service
public class TrajetService {
    private final TrajetRepository trajetRepository;

    @Autowired
    public TrajetService(TrajetRepository trajetRepository) {
        this.trajetRepository = trajetRepository;
    }

    public List<Trajet> getTrajets(){
        return trajetRepository.findByStatus("nouveau");
    }
    public Optional<Trajet> getTrajet(Long trajetId) {
        return trajetRepository.findById(trajetId);
    }

    public void addNewTrajet(Trajet trajet){
        trajetRepository.save(trajet);
    }
    public void deleteTrajet(Long trajetId){
        trajetRepository.deleteById(trajetId);
    }
    public void updateTrajet(Trajet trajet,Long trajetId){
        trajet.setId(trajetId);
        trajetRepository.save(trajet);
    }
    public Long nbNewTrajets(){ return trajetRepository.countByStatus("nouveau"); }
    public Long nbTrajets(){
        return trajetRepository.countByStatus("termine");
    }
    public List<Trajet> search(String from, String to){
        return trajetRepository.search(from, to);
    }
}
