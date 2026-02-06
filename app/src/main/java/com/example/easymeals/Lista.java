package com.example.easymeals;
import java.util.ArrayList;
import java.util.List;

//La clase ListaAlimentos implementa un Singleton que garantiza una única instancia en toda la aplicación.
// Contiene tres listas de objetos Alimento: recetas, favoritos e historial, accesibles a través de métodos públicos.
public class Lista {
    private static Lista instancia;
    private List<Alimento> recetastotales;
    private List<Alimento> favoritos;
    private List<Alimento> historial;
    private List<Alimento> busqueda;


    private Lista() {
        recetastotales = new ArrayList<>();
        favoritos = new ArrayList<>();
        historial = new ArrayList<>();
        busqueda = new ArrayList<>();
    }

    public static Lista getInstancia() {
        if (instancia == null) {
            instancia = new Lista();
        }
        return instancia;
    }

    public List<Alimento> getRecetas() {
        return recetastotales;
    }

    public List<Alimento> getFavoritos() {
        return favoritos;
    }

    public List<Alimento> getHistorial() {
        return historial;
    }

    public List<Alimento> getBusqueda() {
        return busqueda;
    }
}