package org.acme.resources;

import jakarta.ws.rs.GET;
import jakarta.ws.rs.Path;
import jakarta.ws.rs.Produces;
import jakarta.ws.rs.core.MediaType;
import jakarta.ws.rs.core.Response;
import org.acme.models.GreetingDTO;

@Path("/hello")
public class GreetingResource {

    @GET
    @Produces(MediaType.APPLICATION_JSON)
    public Response hello() {
        return Response.status(200).entity(new GreetingDTO("Hello from Quarkus REST")).build();
    }

    @GET
    @Path("/maniraj")
    @Produces(MediaType.APPLICATION_JSON)
    public String helloManiraj(){
        return "hello Maniraj";
    }
}
