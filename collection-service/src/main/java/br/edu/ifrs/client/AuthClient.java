package br.edu.ifrs.client;

import jakarta.ws.rs.GET;
import jakarta.ws.rs.HeaderParam;
import jakarta.ws.rs.Path;
import jakarta.ws.rs.core.Response;
import org.eclipse.microprofile.rest.client.inject.RegisterRestClient;

@RegisterRestClient(configKey = "auth-api")
@Path("/auth")
public interface AuthClient {

    @GET
    @Path("/validate")
    public Response validate(@HeaderParam("Authorization") String token);

}
