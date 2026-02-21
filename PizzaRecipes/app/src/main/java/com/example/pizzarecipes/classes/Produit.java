package com.example.pizzarecipes.classes;

public class Produit {

    private static long compteurId = 1; // auto-incrément en mémoire

    private long identifiant;
    private String nm;
    private double price;
    private int imageRes;
    private String tempsPrepa;
    private String listeIngred;
    private String details;
    private String steps;


    public Produit() {
        this.identifiant = compteurId++;
    }

    public Produit(String nm, double price, int imageRes, String tempsPrepa,
                   String listeIngred, String details, String steps) {

        this.identifiant = compteurId++;
        this.nm = nm;
        this.price = price;
        this.imageRes = imageRes;
        this.tempsPrepa = tempsPrepa;
        this.listeIngred = listeIngred;
        this.details = details;
        this.steps = steps;
    }


    public long getIdentifiant() {
        return identifiant;
    }

    public String getNm() {
        return nm;
    }

    public void setNm(String nm) {
        this.nm = nm;
    }

    public double getPrice() {
        return price;
    }

    public void setPrice(double price) {
        this.price = price;
    }

    public int getImageRes() {
        return imageRes;
    }

    public void setImageRes(int imageRes) {
        this.imageRes = imageRes;
    }

    public String getTempsPrepa() {
        return tempsPrepa;
    }

    public void setTempsPrepa(String tempsPrepa) {
        this.tempsPrepa = tempsPrepa;
    }

    public String getListeIngred() {
        return listeIngred;
    }

    public void setListeIngred(String listeIngred) {
        this.listeIngred = listeIngred;
    }

    public String getDetails() {
        return details;
    }

    public void setDetails(String details) {
        this.details = details;
    }

    public String getSteps() {
        return steps;
    }

    public void setSteps(String steps) {
        this.steps = steps;
    }

    @Override
    public String toString() {
        return nm + " - " + price + " €";
    }
}