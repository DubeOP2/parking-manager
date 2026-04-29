package com.parking.manager.clients;

import com.parking.manager.dto.TimeZoneResponse;
import jakarta.ws.rs.GET;
import jakarta.ws.rs.Path;
import jakarta.ws.rs.QueryParam;
import org.eclipse.microprofile.rest.client.inject.RegisterRestClient;

@RegisterRestClient(baseUri = "https://timeapi.io")
public interface TImeZoneClient {

    @GET
    @Path("/api/time/current/ip")
    TimeZoneResponse getTimeZone(@QueryParam("ipAddress") String ip);
}
