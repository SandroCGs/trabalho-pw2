package br.edu.ifrs.entity;

import io.quarkus.hibernate.orm.panache.PanacheEntity;
import jakarta.persistence.Entity;
import java.time.LocalDate;

@Entity
public class CartaColecao extends PanacheEntity {
    public long idUsuario;
    public long idScryfall;
    public int quantidade;
    public LocalDate dataAdicao;

    public CartaColecao(){}

    public CartaColecao(long idUsuario, long idScryfall, int quantidade, LocalDate dataAdicao) {
        this.idUsuario = idUsuario;
        this.idScryfall = idScryfall;
        this.quantidade = quantidade;
        this.dataAdicao = dataAdicao;
    }
}
