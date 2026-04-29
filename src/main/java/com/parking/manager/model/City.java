package com.parking.manager.model;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.Id;

@Entity
public class City {

    @Id
    @GeneratedValue
    public Long id;
    public String name;
    public String country;
    public String timeZone;
}
