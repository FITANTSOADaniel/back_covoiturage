package com.example.demo.trajet;

import com.example.demo.user.User;
import jakarta.persistence.*;

import java.time.LocalDate;

@Entity
public class Trajet {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private String depart;
    private String destination;
    private LocalDate dateDepart;
    private Double price;
    private int freePlace;
    private String status;

    @ManyToOne
    @JoinColumn(name = "driver_id", referencedColumnName = "id")
    private User driver;

    public Trajet() {
    }

    public Trajet(String depart, String destination, LocalDate dateDepart, Double price, int freePlace, User driver, String status) {
        this.depart = depart;
        this.destination = destination;
        this.dateDepart = dateDepart;
        this.price = price;
        this.freePlace = freePlace;
        this.driver = driver;
        this.status = status;
    }

    public Trajet(Long id, String depart, String destination, LocalDate dateDepart, Double price, int freePlace, User driver, String status) {
        this.id = id;
        this.depart = depart;
        this.destination = destination;
        this.dateDepart = dateDepart;
        this.price = price;
        this.freePlace = freePlace;
        this.driver = driver;
        this.status = status;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getDepart() {
        return depart;
    }

    public void setDepart(String depart) {
        this.depart = depart;
    }

    public String getDestination() {
        return destination;
    }

    public void setDestination(String destination) {
        this.destination = destination;
    }

    public LocalDate getDateDepart() {
        return dateDepart;
    }

    public void setDateDepart(LocalDate dateDepart) {
        this.dateDepart = dateDepart;
    }

    public Double getPrice() {
        return price;
    }

    public void setPrice(Double price) {
        this.price = price;
    }

    public int getFreePlace() {
        return freePlace;
    }

    public void setFreePlace(int freePlace) {
        this.freePlace = freePlace;
    }

    public User getDriver() {
        return driver;
    }

    public void setDriver(User driver) {
        this.driver = driver;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }
}
