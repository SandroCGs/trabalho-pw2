package br.edu.ifrs.controller;

import br.edu.ifrs.client.AuthClient;
import br.edu.ifrs.dto.AdicionarCartaRequest;
import br.edu.ifrs.dto.SetQuantityRequest;
import br.edu.ifrs.dto.ValidateResponse;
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
            ValidateResponse userAuth = authClient.validate(token);
            return Response.ok(CartaColecao.list("idUsuario", userAuth.id())).build();
        } catch (WebApplicationException e){
            return Response.status(Response.Status.UNAUTHORIZED).build();
        }
    }

    @POST
    @Consumes(MediaType.APPLICATION_JSON)
    @Transactional
    public Response add(@HeaderParam("Authorization") String token, AdicionarCartaRequest cartaRequest){
        try{
            ValidateResponse userAuth = authClient.validate(token);
            CartaColecao cartaColecao = new CartaColecao(userAuth.id(), cartaRequest.idScryfall(), cartaRequest.quantidade(), LocalDate.now());
            cartaColecao.persist();
            return Response.status( Response.Status.CREATED).build();

        } catch (WebApplicationException e) {
            return Response.status(Response.Status.UNAUTHORIZED).build();
        }
    }

    @DELETE
    @Path("/{id}")
    @Transactional
    public Response delete(@HeaderParam("Authorization") String token, @PathParam("id") Long id) {
        try {
            ValidateResponse userAuth = authClient.validate(token);
            CartaColecao cartaColecao = CartaColecao.findById(id);

            if(cartaColecao == null) {
                return Response.status(404).build();
            }
            if(!cartaColecao.idUsuario.equals(userAuth.id())) {
                return Response.status(403).build();
            }

            cartaColecao.delete();
            return Response.noContent().build();

        } catch (Exception e) {
            return Response.status(401).build();
        }
    }




    @PUT
    @Path("/{id}")
    @Transactional
    public Response setCardQuantity(@HeaderParam("Authorization") String token, @PathParam("id") Long id, SetQuantityRequest request) {
        try {
            ValidateResponse userAuth = authClient.validate(token);
            CartaColecao cartaColecao = CartaColecao.findById(id);

            if(cartaColecao == null) {
                return Response.status(404).build();
            }
            if(!cartaColecao.idUsuario.equals(userAuth.id())) {
                return Response.status(403).build();
            }
            if(request.quantidade() == 0){
                cartaColecao.delete();
                return Response.noContent().build();
            }
            cartaColecao.quantidade = request.quantidade();
            cartaColecao.persist();
            return Response.ok().build();

        } catch (Exception e) {
            return Response.status(401).build();
        }
    }


}
