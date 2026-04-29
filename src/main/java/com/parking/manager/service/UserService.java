package com.parking.manager.service;

import com.parking.manager.clients.IpClient;
import com.parking.manager.clients.TImeZoneClient;
import com.parking.manager.dto.TimeZoneResponse;
import com.parking.manager.model.TimeZone;
import com.parking.manager.model.User;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;
import jakarta.persistence.EntityManager;
import jakarta.transaction.Transactional;
import jakarta.ws.rs.NotFoundException;
import org.eclipse.microprofile.rest.client.inject.RestClient;

@ApplicationScoped
public class UserService {

    @Inject
    EntityManager e;

    @Inject
    @RestClient
    IpClient ipClient;

    @Inject
    @RestClient
    TImeZoneClient timeZoneClient;

    @Transactional
    public TimeZone setTimeZone(Long id) {
        User e1 = e.find(User.class, id);
        if (e1 == null) {
            throw new NotFoundException("User does not exist.");
        }
        String ip = ipClient.ip();
        TimeZoneResponse response = timeZoneClient.getTimeZone(ip);

        TimeZone t = new TimeZone();
        t.name = response.timeZone;
        e1.times.add(t);
        t.user = e1;
        e.persist(t);
        return t;
    }

    @Transactional
    public void save(User e1) {
        e.persist(e1);
    }

    public User find(Long id) {
        User r = e.find(User.class, id);
        if (r == null) {
            throw new NotFoundException("User does not exist.");
        }
        return r;
    }

}
