package com.example.demo.reservation;

import com.example.demo.trajet.Trajet;
import com.example.demo.trajet.TrajetRepository;
import com.example.demo.user.User;
import com.example.demo.user.UserRepository;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;

@Service
public class ReservationService {

    private final ReservationRepository reservationRepository;
    private final TrajetRepository trajetRepository;
    private final UserRepository userRepository;

    public ReservationService(
            ReservationRepository reservationRepository,
            TrajetRepository trajetRepository,
            UserRepository userRepository
    ) {
        this.reservationRepository = reservationRepository;
        this.trajetRepository = trajetRepository;
        this.userRepository = userRepository;
    }

    public Reservation reserver(Long trajetId, Long userId, int nbPlaces) {

        Trajet trajet = trajetRepository.findById(trajetId)
                .orElseThrow(() -> new RuntimeException("Trajet introuvable"));

        if (trajet.getFreePlace() < nbPlaces) {
            throw new RuntimeException("Places insuffisantes");
        }

        User passager = userRepository.findById(userId)
                .orElseThrow(() -> new RuntimeException("Utilisateur introuvable"));

        trajet.setFreePlace(trajet.getFreePlace() - nbPlaces);
        trajetRepository.save(trajet);

        Reservation reservation = new Reservation();
        reservation.setTrajet(trajet);
        reservation.setPassager(passager);
        reservation.setNbPlaces(nbPlaces);
        reservation.setDateReservation(LocalDateTime.now());
        reservation.setStatus("EN ATTENTE");

        return reservationRepository.save(reservation);
    }

    public List<Reservation> getReservationsByPassager(Long passagerId) {
        return reservationRepository.findByPassagerId(passagerId);
    }
}
