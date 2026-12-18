package com.hautlesbas.model;

import java.time.LocalDate;
import java.util.Collection;
import java.util.Collections;
import java.util.LinkedHashSet;
import java.util.Set;

import com.fasterxml.jackson.annotation.JsonPropertyOrder;

@JsonPropertyOrder({"id", "date", "client", "total", "chaussettes"})
public class Vente {

    private final int id;
    private final LocalDate date;
    private final String client;
    // Linked pour garder l'ordre d'ajout dans le JSON
    private final Set<Chaussette> chaussettes = new LinkedHashSet<>();

    public Vente(int id, LocalDate date, String client) {
        this.id = id;
        this.date = date;
        this.client = client;
    }

    public void ajouterChaussettes(Collection<Chaussette> lot) {
        chaussettes.addAll(lot);
    }

    public int getId() { return id; }

    public LocalDate getDate() { return date; }

    public String getClient() { return client; }

    public Set<Chaussette> getChaussettes() {
        return Collections.unmodifiableSet(chaussettes);
    }

    public double getTotal() {
        double t = chaussettes.stream().mapToDouble(Chaussette::getPrix).sum();
        // arrondi au centime, sinon on se retrouve avec des 13.240000000000002
        // TODO: passer en BigDecimal un jour, les double pour de l'argent c'est pas top
        return Math.round(t * 100.0) / 100.0;
    }
}