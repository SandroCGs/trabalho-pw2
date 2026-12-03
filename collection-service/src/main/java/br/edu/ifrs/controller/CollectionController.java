package br.edu.ifrs.controller;

import br.edu.ifrs.client.AuthClient;
import br.edu.ifrs.dto.AdicionarCartaRequest;
import br.edu.ifrs.entity.CartaColecao;
import jakarta.inject.Inject;
import jakarta.transaction.Transactional;
import jakarta.ws.rs.*;
import jakarta.ws.rs.core.MediaType;
import jakarta.ws.rs.core.Response;
import org.eclipse.microprofile.rest.client.inject.RestClient;

import java.time.LocalDate;
import java.util.List;

@Path("/collection")
public class CollectionController {

    @Inject
    @RestClient
    AuthClient authClient;

    @GET
    @Produces(MediaType.APPLICATION_JSON)
    public Response listAll(@HeaderParam("Authorization") String token){
        try{
            Response authResponse = authClient.validate(token);
            if(authResponse.getStatus() == 200){
                return Response.ok(CartaColecao.listAll()).build();
            }
            return Response.status(Response.Status.FORBIDDEN).build();
        } catch (WebApplicationException e){
            return Response.status(Response.Status.UNAUTHORIZED).build();
        }
    }

    @POST
    @Consumes(MediaType.APPLICATION_JSON)
    @Transactional
    public Response add(AdicionarCartaRequest cartaRequest){
        CartaColecao cartaColecao = new CartaColecao(1L, cartaRequest.idScryfall(), cartaRequest.quantidade(), LocalDate.now());
        cartaColecao.persist();
        return Response.status( Response.Status.CREATED).build();
    }
}
