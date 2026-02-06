package com.example.easymeals;

import androidx.appcompat.app.AppCompatActivity;
import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.EditText;
import android.widget.ImageButton;


public class Pantalla2 extends AppCompatActivity {

    Lista listaAlimentos; // Instancia de ListaAlimentos

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.pantalla2);
        // Obtiene la instancia de ListaAlimentos

        listaAlimentos = Lista.getInstancia();
    }

    public void onFavButtonClick(View view) {
        // Crear un Intent
        Intent intent = new Intent(this, Pantalla3.class);

        ImageButton favbutton = (ImageButton) findViewById(R.id.fav);
        // Iniciar la actividad
        startActivity(intent);
    }

    public void onMapButtonClick(View view) {
        // Crear un Intent
        Intent intent = new Intent(this, MapsActivity.class);

        ImageButton mapbutton = (ImageButton) findViewById(R.id.maps);
        // Iniciar la actividad
        startActivity(intent);
    }

    public void onHistButtonClick(View view) {
        // Crear un Intent
        Intent intent = new Intent(this, Historial.class);

        ImageButton histbutton = (ImageButton) findViewById(R.id.history);
        // Iniciar la actividad
        startActivity(intent);
    }

    public void onRecipeButtonClick(View view) {
        // Crear un Intent
        Intent intent = new Intent(this, Recetas.class);

        ImageButton histbutton = (ImageButton) findViewById(R.id.Recipes);
        // Iniciar la actividad
        startActivity(intent);
    }
    //Barra de búsqueda
    public void sendIngredient(View view) {
        //Obtenemos ingrediente por el usuario para pasarlo a la actividad 3.
        Intent intent = new Intent(this, Buscar.class);
        EditText ingredient = (EditText) findViewById(R.id.search);
        ImageButton histbutton = (ImageButton) findViewById(R.id.lupa);
        Bundle ing = new Bundle();
        ing.putString("Ingredient", ingredient.getText().toString());
        intent.putExtras(ing);
        startActivity(intent);

    }
}




