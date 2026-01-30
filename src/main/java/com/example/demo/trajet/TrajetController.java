package com.example.demo.trajet;

import com.example.demo.user.User;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.web.bind.annotation.*;
import com.example.demo.user.UserRepository;

import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping(path = "api/trajet")
@CrossOrigin("*")
public class TrajetController {

    private final TrajetService trajetService;
    private final UserRepository userRepository;

    @Autowired
    public TrajetController(TrajetService trajetService, UserRepository userRepository) {
        this.trajetService = trajetService;
        this.userRepository = userRepository;
    }

    @GetMapping
    public List<Trajet> getUsers(){
        return trajetService.getTrajets();
    }

    @DeleteMapping(path = "{trajetId}")
    public void supprimerUser(@PathVariable("trajetId") Long trajetId){
        trajetService.deleteTrajet(trajetId);
    }
    @PutMapping(path = "{userId}")
    public void updateUser(@PathVariable("userId") Long trajetId, @RequestBody Trajet trajet){
        trajetService.updateTrajet(trajet, trajetId);
    }

    @GetMapping(path="{trajetId}")
    public Optional<Trajet> getTrajet(@PathVariable("trajetId") Long trajetId){
        return trajetService.getTrajet(trajetId);
    }
    @PostMapping
    public void addNewTrajet(@RequestBody Trajet trajet){
        User user = userRepository.findById(trajet.getDriver().getId())
                .orElseThrow(() -> new RuntimeException("User non trouvé"));
        trajet.setDriver(user);
        trajetService.addNewTrajet(trajet);
    }
    @GetMapping("/nbNewTrajets")
    public Long nbNewTrajets(){
        return trajetService.nbNewTrajets();
    }
    @GetMapping("/nbTrajets")
    public Long nbTrajets(){
        return trajetService.nbTrajets();
    }
    @GetMapping("/search")
    public List<Trajet> search(
            @RequestParam(required = false) String from,
            @RequestParam(required = false) String to
    ) {
        return trajetService.search(from, to);
    }
}
