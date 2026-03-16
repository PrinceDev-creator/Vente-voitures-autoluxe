package com.formation.projet.vente_voitures.http;

public class MarqueHttp {

    private static final String BASE = "/marques";

    public static final String CREATE       = BASE;
    public static final String GET_ALL      = BASE;
    public static final String GET_BY_ID    = BASE + "/{id}";
    public static final String UPDATE       = BASE + "/{id}";
    public static final String DELETE       = BASE + "/{id}";
}
