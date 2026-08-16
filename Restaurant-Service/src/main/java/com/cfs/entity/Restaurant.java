package com.cfs.entity;

import java.time.LocalTime;
import java.util.ArrayList;
import java.util.List;

import jakarta.persistence.CollectionTable;
import jakarta.persistence.Column;
import jakarta.persistence.ElementCollection;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.Table;

@Entity
@Table(name = "restaurant")
public class Restaurant {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String name;

    private String address;

    private String phone;

    @ElementCollection
    @CollectionTable(
        name = "restaurant_pictures",
        joinColumns = @JoinColumn(name = "restaurant_id")
    )
    @Column(name = "picture")
    private List<String> pictures = new ArrayList<>();

    private boolean open = false;

    private LocalTime openTime;

    private LocalTime closeTime;

    @Column(columnDefinition = "TEXT")
    private String about;

    // No-argument constructor
    public Restaurant() {
    }

    // Parameterized constructor
    public Restaurant(
            Long id,
            String name,
            String address,
            String phone,
            List<String> pictures,
            boolean open,
            LocalTime openTime,
            LocalTime closeTime,
            String about) {

        this.id = id;
        this.name = name;
        this.address = address;
        this.phone = phone;
        this.pictures = pictures;
        this.open = open;
        this.openTime = openTime;
        this.closeTime = closeTime;
        this.about = about;
    }

    // Getters and Setters

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getAddress() {
        return address;
    }

    public void setAddress(String address) {
        this.address = address;
    }

    public String getPhone() {
        return phone;
    }

    public void setPhone(String phone) {
        this.phone = phone;
    }

    public List<String> getPictures() {
        return pictures;
    }

    public void setPictures(List<String> pictures) {
        this.pictures = pictures;
    }

    public boolean isOpen() {
        return open;
    }

    public void setOpen(boolean open) {
        this.open = open;
    }

    public LocalTime getOpenTime() {
        return openTime;
    }

    public void setOpenTime(LocalTime openTime) {
        this.openTime = openTime;
    }

    public LocalTime getCloseTime() {
        return closeTime;
    }

    public void setCloseTime(LocalTime closeTime) {
        this.closeTime = closeTime;
    }

    public String getAbout() {
        return about;
    }

    public void setAbout(String about) {
        this.about = about;
    }
}