package com.parking.manager.dto;

import com.fasterxml.jackson.annotation.JsonIgnore;
import com.parking.manager.model.User;
import jakarta.persistence.*;

@Entity
public class CurrencyResponse {

    @Id
    @GeneratedValue
    public Long id;

    public String fromCurrency;
    public String toCurrency;
    public double rate;
    public double value;
    public double convertedValue;

    @ManyToOne
    @JsonIgnore
    public User user;
}