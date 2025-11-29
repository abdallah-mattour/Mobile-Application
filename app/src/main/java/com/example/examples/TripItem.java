package com.example.examples;

import androidx.annotation.NonNull;

import java.time.LocalDate;


public class TripItem {

    private Integer tripId;
    private String tripImage;
    private String tripName;

    private String tripDestination;

    private Category category;

    private LocalDate date;

    private Double cost;

    private Boolean requiresReservation;


    private String tripDescription;

    public TripItem(Integer tripId, String tripImage, String tripName, String tripDestination, Category category, LocalDate date, Double cost, Boolean requiresReservation, String tripDescription) {
        this.tripId = tripId;
        this.tripImage = tripImage;
        this.tripName = tripName;
        this.tripDestination = tripDestination;
        this.category = category;
        this.date = date;
        this.cost = cost;
        this.requiresReservation = requiresReservation;
        this.tripDescription = tripDescription;
    }

    public TripItem(Integer tripId, String tripName, String tripDestination, Category category, LocalDate date, Double cost, Boolean requiresReservation, String tripDescription) {
        this.tripId = tripId;
        this.tripName = tripName;
        this.tripDestination = tripDestination;
        this.category = category;
        this.date = date;
        this.cost = cost;
        this.requiresReservation = requiresReservation;
        this.tripDescription = tripDescription;
    }

    public static String[] getAllAttributes(){
       return new String[]{"Trip Name", "Trip Destination", "Category", "Cost",};
    }

    public Integer getTripId() {
        return tripId;
    }

    public void setTripId(Integer tripId) {
        this.tripId = tripId;
    }

    public String getTripImage() {
        return tripImage;
    }

    public void setTripImage(String tripImage) {
        this.tripImage = tripImage;
    }

    public String getTripName() {
        return tripName;
    }

    public void setTripName(String tripName) {
        this.tripName = tripName;
    }

    public String getTripDestination() {
        return tripDestination;
    }

    public void setTripDestination(String tripDestination) {
        this.tripDestination = tripDestination;
    }

    public Category getCategory() {
        return category;
    }

    public void setCategory(Category category) {
        this.category = category;
    }

    public LocalDate getDate() {
        return date;
    }

    public void setDate(LocalDate date) {
        this.date = date;
    }

    public Double getCost() {
        return cost;
    }

    public void setCost(Double cost) {
        this.cost = cost;
    }

    public Boolean getRequiresReservation() {
        return requiresReservation;
    }

    public void setRequiresReservation(Boolean requiresReservation) {
        this.requiresReservation = requiresReservation;
    }


    public String getTripDescription() {
        return tripDescription;
    }

    public void setTripDescription(String tripDescription) {
        this.tripDescription = tripDescription;
    }

    @NonNull
    @Override
    public String toString() {
        return "TripItem{" +
                "tripId=" + tripId +
                ", tripImage=" + tripImage +
                ", tripName='" + tripName + '\'' +
                ", tripDestination='" + tripDestination + '\'' +
                ", category=" + category +
                ", date=" + date +
                ", cost=" + cost +
                ", requiresReservation=" + requiresReservation +
                ", tripDescription='" + tripDescription + '\'' +
                '}';
    }
}
