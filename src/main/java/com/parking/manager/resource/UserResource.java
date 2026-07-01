package com.parking.manager.resource;

import com.parking.manager.dto.CurrencyResponse;
import com.parking.manager.model.TimeZone;
import com.parking.manager.model.User;
import com.parking.manager.service.UserService;
import jakarta.inject.Inject;
import jakarta.ws.rs.*;

@Path("/users")
public class UserResource {

    @Inject
    UserService u;

    @GET
    @Path("/getTimezoneByIP")
    public TimeZone timezone(@QueryParam("userId") Long id) {
        return u.setTimeZone(id);
    }

    @POST
    @Path("/add")
    public void add(User e) {
        u.save(e);
    }

    @GET
    @Path("/{id}")
    public User getUser(@PathParam("id") Long id) {
        return u.find(id);
    }

    @GET
    @Path("/currencyConversion")
    public CurrencyResponse add(@QueryParam("from") String from, @QueryParam("to") String to, @QueryParam("value") double value, @QueryParam("userId") Long userId) {
        return u.addCurrency(from, to, value, userId);
    }
}


