package com.smartcampus.resource;

import javax.ws.rs.GET;
import javax.ws.rs.Path;
import javax.ws.rs.Produces;
import javax.ws.rs.core.MediaType;
import javax.ws.rs.core.Response;
import java.util.HashMap;
import java.util.Map;

@Path("/")
public class DiscoveryResource {

    @GET
    @Produces(MediaType.APPLICATION_JSON)
    public Response discover() {
        Map<String, Object> discovery = new HashMap<>();
        discovery.put("api", "Smart Campus Sensor & Room Management API");
        discovery.put("version", "1.0");
        discovery.put("contact", "admin@smartcampus.edu");
        discovery.put("description", "RESTful API for managing campus rooms and IoT sensors");

        Map<String, String> resources = new HashMap<>();
        resources.put("rooms", "/api/v1/rooms");
        resources.put("sensors", "/api/v1/sensors");
        discovery.put("resources", resources);

        return Response.ok(discovery).build();
    }
}
