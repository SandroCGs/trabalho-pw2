package br.edu.ifrs.controller;

import br.edu.ifrs.dto.LoginRequest;
import br.edu.ifrs.dto.ValidateResponse;
import br.edu.ifrs.entity.Usuario;
import io.quarkus.security.Authenticated;
import io.smallrye.jwt.build.Jwt;
import jakarta.transaction.Transactional;
import jakarta.ws.rs.Consumes;
import jakarta.ws.rs.GET;
import jakarta.ws.rs.POST;
import jakarta.ws.rs.Path;
import jakarta.ws.rs.core.Context;
import jakarta.ws.rs.core.MediaType;
import jakarta.ws.rs.core.Response;
import org.eclipse.microprofile.jwt.JsonWebToken;

import java.util.Objects;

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

    @POST
    @Transactional
    @Path("/login")
    @Consumes(MediaType.APPLICATION_JSON)
    public Response login(LoginRequest loginRequest){
        Usuario usuario = Usuario.find("email", loginRequest.email()).firstResult();
        if(usuario == null){
           return Response.status(Response.Status.UNAUTHORIZED).build();
        }
        if(!Objects.equals(usuario.hashSenha, geraHashSenha(loginRequest.senha()))){
            return Response.status(Response.Status.UNAUTHORIZED).build();
        }
        String token = Jwt.claims()
                .subject(usuario.email)
                .claim("id", usuario.id)
                .issuer("https://auth-service")
                .sign();
        return Response.ok(token).build();
    }

    @GET
    @Path("/validate")
    @Authenticated
    public Response validate(@Context JsonWebToken jwt){
        return Response.ok(new ValidateResponse(jwt.getSubject(), Long.parseLong(jwt.getClaim("id").toString()))).build();
    }
}
