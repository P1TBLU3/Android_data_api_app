package com.example.easymeals;
import java.util.ArrayList;
import java.util.List;

public class Data {
    private static Data instance;
    private List<Alimento> listaRecetas;
    private List<Alimento> listaFavoritos;
    private List<Alimento> listaHistorial;

    private Data() {
        listaRecetas = new ArrayList<>();
        listaFavoritos = new ArrayList<>();
        listaHistorial = new ArrayList<>();
    }

    public static synchronized Data getInstance() {
        if (instance == null) {
            instance = new Data();
        }
        return instance;
    }

    public List<Alimento> getListaRecetas() {
        return listaRecetas;
    }

    public List<Alimento> getListaFavoritos() {
        return listaFavoritos;
    }

    public List<Alimento> getListaHistorial() {
        return listaHistorial;
    }

    public void agregarReceta(Alimento receta) {
        listaRecetas.add(receta);
    }

    public void agregarFavorito(Alimento favorito) {
        listaFavoritos.add(favorito);
    }

    public void agregarHistorial(Alimento historial) {
        listaHistorial.add(historial);
    }
}