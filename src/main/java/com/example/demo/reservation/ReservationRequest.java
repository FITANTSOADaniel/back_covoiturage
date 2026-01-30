package com.example.demo.reservation;

public class ReservationRequest {

    private Long trajetId;
    private Long userId;
    private int nbPlaces;

    public ReservationRequest(Long userId, Long trajetId, int nbPlaces) {
        this.userId = userId;
        this.trajetId = trajetId;
        this.nbPlaces = nbPlaces;
    }

    public Long getTrajetId() {
        return trajetId;
    }

    public void setTrajetId(Long trajetId) {
        this.trajetId = trajetId;
    }

    public Long getUserId() {
        return userId;
    }

    public void setUserId(Long userId) {
        this.userId = userId;
    }

    public int getNbPlaces() {
        return nbPlaces;
    }

    public void setNbPlaces(int nbPlaces) {
        this.nbPlaces = nbPlaces;
    }
}
