package com.parking.manager.clients;


import jakarta.ws.rs.GET;
import org.eclipse.microprofile.rest.client.inject.RegisterRestClient;

@RegisterRestClient(baseUri = "https://api.ipify.org/")
public interface IpClient {

    @GET
    String ip();
}
