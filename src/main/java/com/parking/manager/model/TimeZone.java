package com.parking.manager.model;

import com.fasterxml.jackson.annotation.JsonIgnore;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.Id;
import jakarta.persistence.ManyToOne;

@Entity
public class TimeZone {

    @Id
    @GeneratedValue
    public Long id;
    public String name;

    @ManyToOne
    @JsonIgnore
    public User user;
}
