package com.example.easymeals;

import java.io.Serializable;

// Clase Alimento
public class Alimento implements Serializable {
    private String nombre;
    private String imagenId;
    private String [] ingredientes;
    private String [] totalNutrients;
    private String url_recipe;

    public Alimento(String nombre, String imagenId,  String [] ingredientes,String[] totalNutrients, String url_recipe) {
        this.nombre = nombre;
        this.imagenId = imagenId;
        this.ingredientes = ingredientes;
        this.totalNutrients = totalNutrients;
        this.url_recipe = url_recipe;
    }

    public void setNombre(String name) {
        this.nombre = name;
    }

    public void setImagenId(String Imagen) {this.imagenId = Imagen;}

    public void setIngredientes(String [] ingredientes) {
        this.ingredientes = ingredientes;
    }
    public void setTotalNutrients(String [] totalNutrients) {this.totalNutrients = totalNutrients;}
    public void setUrl_recipe(String  url_recipe) {
        this.url_recipe = url_recipe;
    }

    public void addIngredientes(String info){
        for ( int i =0; i< this.ingredientes.length; i++){
            if(this.ingredientes[i]== null){
                this.ingredientes[i] = info;
                return;
            }

        }
    }
    public void addtotalNutrients(String info){
        for ( int i =0; i< this.totalNutrients.length; i++){
            if(this.totalNutrients[i]== null){
                this.totalNutrients[i] = info;
                return;
            }

        }
    }
    public String getNombre() {
        return nombre;
    }

    public String getImagenId() {
        return imagenId;
    }

    public String [] getIngredientes() {

        return ingredientes;
    }
    public String getUrl_recipe(){
        return url_recipe;
    }
    public String [] getTotalNutrients(){
        return totalNutrients;
    }
    public void printIngredients(){
        for ( int i =0; i< this.ingredientes.length; i++){
            if(ingredientes[i]!=null) {
                System.out.println(this.ingredientes[i]);

            }

        }
    }
    public void printotalNutrients(){
        for ( int i =0; i< this.totalNutrients.length; i++){

            System.out.println( this.totalNutrients[i]);



        }
    }
}