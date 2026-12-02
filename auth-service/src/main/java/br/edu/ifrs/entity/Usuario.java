package br.edu.ifrs.entity;

import io.quarkus.hibernate.orm.panache.PanacheEntity;
import jakarta.persistence.Entity;

@Entity
public class Usuario extends PanacheEntity {
    public String nomeUsuario;
    public String email;
    public String hashSenha;

    public Usuario(){}

    public Usuario(String nomeUsuario, String email, String hashSenha) {
        this.nomeUsuario = nomeUsuario;
        this.email = email;
        this.hashSenha = hashSenha;
    }
}
