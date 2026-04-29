package com.parking.manager.clients;

import com.parking.manager.dto.CurrencyResponse;
import jakarta.ws.rs.GET;
import jakarta.ws.rs.Path;
import jakarta.ws.rs.QueryParam;
import org.eclipse.microprofile.rest.client.inject.RegisterRestClient;

@RegisterRestClient(baseUri = "https://api.euroratesapi.dev")
public interface CurrencyClient {

    @GET
    @Path("/api/rates")
    CurrencyResponse getRates(@QueryParam("from") String from, @QueryParam("to") String to);
}