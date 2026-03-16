package com.formation.projet.vente_voitures.http;

public class StockVoituresHttp {

    private static final String BASE = "/stock-voitures";

    public static final String CREATE                = BASE;
    public static final String GET_ALL               = BASE;
    public static final String GET_BY_ID             = BASE + "/{id}";
    public static final String GET_BY_MARQUE_MODELE  = BASE + "/marque-modele/{marqueModeleId}";
    public static final String GET_EN_STOCK          = BASE + "/en-stock";
    public static final String UPDATE                = BASE + "/{id}";
    public static final String UPDATE_QUANTITE       = BASE + "/{id}/quantite";
    public static final String DELETE                = BASE + "/{id}";
}