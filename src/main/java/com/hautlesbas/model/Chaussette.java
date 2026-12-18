package com.hautlesbas.model;

import java.util.Objects;
import java.util.Set;

import com.fasterxml.jackson.annotation.JsonPropertyOrder;
import com.hautlesbas.exception.ValidationException;

@JsonPropertyOrder({"id", "taille", "couleur", "tissu", "prix"})
public class Chaussette {
    public static final Set<String> TAILLES = Set.of("petit", "medium", "grand");

    private int id;
    private String taille, couleur, tissu;
    private double prix; // TODO: passer en BigDecimal un jour

    public Chaussette() {}

    public Chaussette(int id, String taille, String couleur, String tissu, double prix) {
        this.id = id;
        this.taille = taille;
        this.couleur = couleur;
        this.tissu = tissu;
        this.prix = prix;
    }

    public void valider() {
        // Set.of plante sur contains(null), d'où le test avant
        if (taille == null || !TAILLES.contains(taille))
            throw new ValidationException("La taille doit être 'petit', 'medium' ou 'grand'");
        if (vide(couleur)) throw new ValidationException("La couleur ne peut pas être vide");
        if (vide(tissu)) throw new ValidationException("Le tissu ne peut pas être vide");
        // écrit comme ça exprès, ça attrape aussi NaN
        if (!(prix > 0)) throw new ValidationException("Le prix doit être positif");
    }

    private static boolean vide(String s) {
        return s == null || s.isBlank();
    }

    public int getId() { return id; }
    public void setId(int id) { this.id = id; }

    public String getTaille() { return taille; }
    public void setTaille(String taille) { this.taille = taille; }

    public String getCouleur() { return couleur; }
    public void setCouleur(String couleur) { this.couleur = couleur; }

    public String getTissu() { return tissu; }
    public void setTissu(String tissu) { this.tissu = tissu; }

    public double getPrix() { return prix; }
    public void setPrix(double prix) { this.prix = prix; }

    // égalité sur l'id seulement
    @Override
    public boolean equals(Object o) {
        return o instanceof Chaussette c && c.id == id;
    }

    @Override
    public int hashCode() { return Objects.hash(id); }
}