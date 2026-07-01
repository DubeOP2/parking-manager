package com.parking.manager.model;

import com.fasterxml.jackson.annotation.JsonIgnore;
import com.parking.manager.dto.CurrencyResponse;
import jakarta.persistence.*;

import java.util.List;

@Entity
@Table(name = "app_user")
public class User {
    @Id
    @GeneratedValue
    public Long id;
    public String name;

    @OneToMany(mappedBy = "user", fetch = FetchType.LAZY)
    public List<Ticket> tickets;

    @OneToMany(mappedBy = "user", fetch = FetchType.LAZY)
    public List<TimeZone> times;

    @OneToMany(mappedBy = "user", fetch = FetchType.LAZY)
    public List<CurrencyResponse> currencies;
}
