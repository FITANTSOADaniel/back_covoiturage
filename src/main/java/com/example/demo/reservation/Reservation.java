package com.example.demo.reservation;

import com.example.demo.trajet.Trajet;
import com.example.demo.user.User;
import jakarta.persistence.*;

import java.time.LocalDateTime;

@Entity
@Table(name = "reservation")
public class Reservation {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne
    private User passager;

    @ManyToOne
    private Trajet trajet;

    private int nbPlaces;

    private LocalDateTime dateReservation;

    private String status;

    public Reservation() {
    }

    public Reservation(Long id, User passager, Trajet trajet, int nbPlaces, LocalDateTime dateReservation, String status) {
        this.id = id;
        this.passager = passager;
        this.trajet = trajet;
        this.nbPlaces = nbPlaces;
        this.dateReservation = dateReservation;
        this.status = status;
    }

    public Reservation(String status, User passager, Trajet trajet, int nbPlaces, LocalDateTime dateReservation) {
        this.status = status;
        this.passager = passager;
        this.trajet = trajet;
        this.nbPlaces = nbPlaces;
        this.dateReservation = dateReservation;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public User getPassager() {
        return passager;
    }

    public void setPassager(User passager) {
        this.passager = passager;
    }

    public Trajet getTrajet() {
        return trajet;
    }

    public void setTrajet(Trajet trajet) {
        this.trajet = trajet;
    }

    public int getNbPlaces() {
        return nbPlaces;
    }

    public void setNbPlaces(int nbPlaces) {
        this.nbPlaces = nbPlaces;
    }

    public LocalDateTime getDateReservation() {
        return dateReservation;
    }

    public void setDateReservation(LocalDateTime dateReservation) {
        this.dateReservation = dateReservation;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }
}
