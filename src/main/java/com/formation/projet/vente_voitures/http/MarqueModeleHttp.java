package com.formation.projet.vente_voitures.http;

public class MarqueModeleHttp {

    private static final String BASE = "/marque-modeles";

    public static final String CREATE = BASE;

    public static final String GET_ALL             = BASE;
    public static final String GET_BY_ID           = BASE + "/{id}";
    public static final String GET_BY_MARQUE       = BASE + "/marque/{marqueId}";
    public static final String GET_BY_MODELE       = BASE + "/modele/{modeleId}";
    public static final String GET_BY_TYPE         = BASE + "/type/{type}";

    public static final String UPDATE = BASE + "/{id}";

    public static final String DELETE = BASE + "/{id}";
}