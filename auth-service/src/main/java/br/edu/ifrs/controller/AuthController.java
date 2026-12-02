package br.edu.ifrs.controller;

import br.edu.ifrs.entity.Usuario;
import jakarta.transaction.Transactional;
import jakarta.ws.rs.Consumes;
import jakarta.ws.rs.POST;
import jakarta.ws.rs.Path;
import jakarta.ws.rs.core.MediaType;
import jakarta.ws.rs.core.Response;

import static br.edu.ifrs.utils.SenhaUtils.geraHashSenha;

@Path("/auth")
public class AuthController {

    @POST
    @Transactional
    @Path("/register")
    @Consumes(MediaType.APPLICATION_JSON)
    public Response register(Usuario usuario){
        usuario.hashSenha = geraHashSenha(usuario.hashSenha);
        usuario.persist();
        return Response.status(Response.Status.CREATED).build();
    }
}
