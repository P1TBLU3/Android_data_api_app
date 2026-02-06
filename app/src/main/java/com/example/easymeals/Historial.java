package com.example.easymeals;

import android.app.Activity;
import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.AdapterView;
import android.widget.ListView;

import java.util.Collections;
import java.util.List;

public class Historial extends Activity {

    ListView OptionList;
    Lista listaAlimentos; // Instancia de ListaAlimentos

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.pantalla3);

        OptionList = findViewById(R.id.OptionListView);
        listaAlimentos = listaAlimentos.getInstancia();

        // Invertir el orden de la lista historial para que se muestre primero los últimos platos accedidos
        List<Alimento> historialInvertido = listaAlimentos.getHistorial();
        Collections.reverse(historialInvertido);

        CustomAdapter customAdapter = new CustomAdapter(getApplicationContext(), historialInvertido);
        OptionList.setAdapter(customAdapter);

        // Configura el listener para el clic en un elemento de la lista
        OptionList.setOnItemClickListener(new AdapterView.OnItemClickListener() {
            @Override
            public void onItemClick(AdapterView<?> parent, View view, int position, long id) {
                // Obtiene el alimento seleccionado
                Alimento alimentoSeleccionado = historialInvertido.get(position);

                // Crea un intent para pasar a la actividad InfoAlimento
                Intent intent = new Intent(Historial.this, InfoAlimento.class);
                // Pasa la información del alimento seleccionado a la actividad InfoAlimento
                intent.putExtra("nombre", alimentoSeleccionado.getNombre());
                intent.putExtra("imagenUrl", alimentoSeleccionado.getImagenId());
                intent.putExtra("ingredients", alimentoSeleccionado.getIngredientes());
                intent.putExtra("nutrients", alimentoSeleccionado.getTotalNutrients());
                intent.putExtra("Url",alimentoSeleccionado.getUrl_recipe());
                intent.putExtra("alimentoSeleccionado", alimentoSeleccionado);
                startActivity(intent);
            }
        });
    }
}