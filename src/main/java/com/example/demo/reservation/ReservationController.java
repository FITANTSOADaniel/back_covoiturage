package com.example.demo.reservation;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/reservations")
@CrossOrigin
public class ReservationController {

    private final ReservationService reservationService;
    private final ReservationRepository reservationRepository;

    public ReservationController(ReservationService reservationService, ReservationRepository reservationRepository) {
        this.reservationService = reservationService;
        this.reservationRepository = reservationRepository;
    }

    @PostMapping
    public Reservation reserver(@RequestBody ReservationRequest request) {
        return reservationService.reserver(
                request.getTrajetId(),
                request.getUserId(),
                request.getNbPlaces()
        );
    }
    @GetMapping("/driver/{driverId}")
    public List<Reservation> getReservationsByDriver(@PathVariable Long driverId) {
        return reservationRepository.findByTrajetDriverId(driverId);
    }

    @PutMapping("/{id}")
    public ResponseEntity<Reservation> accepter(@PathVariable Long id) {

        return reservationRepository.findById(id)
                .map(reservation -> {
                    reservation.setStatus("ACCEPTEE");
                    reservationRepository.save(reservation);
                    return ResponseEntity.ok(reservation);
                })
                .orElse(ResponseEntity.notFound().build());
    }

    @GetMapping("/passager/{passagerId}")
    public List<Reservation> getReservationsByPassager(
            @PathVariable Long passagerId
    ) {
        return reservationService.getReservationsByPassager(passagerId);
    }
}
