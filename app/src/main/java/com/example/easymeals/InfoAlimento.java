package com.example.easymeals;
import android.app.Activity;
import android.content.Intent;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.View;
import android.widget.ImageButton;
import android.widget.ImageView;
import android.widget.TextView;
import android.widget.Toast;

import com.bumptech.glide.Glide;

import java.util.ArrayList;


public class InfoAlimento extends Activity {

    private DbAdapter dbAdapter;
    Lista listaAlimentos; // Instancia de ListaAlimentos
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.pantalla4);

        //creamos el adaptador de la BD y la abrimos
        dbAdapter = new DbAdapter(this);
        dbAdapter.open();


        listaAlimentos = listaAlimentos.getInstancia();

        // Obtiene el alimento seleccionado de la lista recetas
        Alimento alimentoSeleccionado = (Alimento) getIntent().getSerializableExtra("alimentoSeleccionado");
        // Obtiene el nombre del alimento seleccionado
        String nombreAlimentoSeleccionado = alimentoSeleccionado.getNombre();

        // Comprueba si el nombre del alimento está en la lista de favoritos
        boolean encontrado = false;

        for (Alimento alimentohist : listaAlimentos.getHistorial()) {
            if (alimentohist.getNombre().equals(nombreAlimentoSeleccionado)) {
                listaAlimentos.getHistorial().remove(alimentohist);
                listaAlimentos.getHistorial().add(alimentoSeleccionado);
                encontrado = true;
                break; // Termina la búsqueda
            }
        }
        // Si no se encontró el nombre del alimento en la lista de historial, se añade
        if (!encontrado) {
            listaAlimentos.getHistorial().add(alimentoSeleccionado);
            // Muestra un mensaje indicando que se ha añadido a favoritos
        }

        // Obtener la información del alimento de los extras del intent
        Intent intent = getIntent();
        String nombre = intent.getStringExtra("nombre");
        String imagenUrl = intent.getStringExtra("imagenUrl");
        String url = intent.getStringExtra("Url");
        String [] ingredients_withoutnull = intent.getStringArrayExtra("ingredients");

        //Eliminamos los null de ingredients
        ArrayList<String> listaTemp = new ArrayList<>();
        for (int i=0; i<ingredients_withoutnull.length;i++){
            if(ingredients_withoutnull[i]!=null){
                listaTemp.add(ingredients_withoutnull[i]);
            }
        }
        String[] ingredients = listaTemp.toArray(new String[0]);
        String [] Nutrients = intent.getStringArrayExtra("nutrients");


        // Mostrar la información del alimento en los elementos de la vista
        TextView textViewTituloPlato = findViewById(R.id.title);
        TextView textViewUrl = findViewById(R.id.URL);
        TextView textIngredients = findViewById(R.id.ingredients);
        TextView textNutrition = findViewById(R.id.Nutrition);

        if (nombre != null && url !=null && ingredients !=null && Nutrients !=null && imagenUrl!=null) {
            textViewTituloPlato.setText(nombre);
            textViewUrl.setText("More info\n"+url);
            textIngredients.setText("Ingredients\n"+ TextUtils.join("\n ",ingredients));
            textNutrition.setText("Nutritional values\n"+TextUtils.join("\n ",Nutrients));
            System.out.println(imagenUrl);
            ImageView imageViewPlato = findViewById(R.id.imageView4);
            Glide.with(this)
                    .load(imagenUrl)
                    .into(imageViewPlato);

        }
    }
    protected void onDestroy() {
        super.onDestroy();
        dbAdapter.close();
    }

    //esto es para añadir a favoritos cuando se pulse el botón favoritos
    public void onFavButtonClick(View view) {
        // Obtiene la instancia de ListaAlimentos
         listaAlimentos = listaAlimentos.getInstancia();

        // Obtiene el alimento seleccionado de la lista recetas
        Alimento alimentoSeleccionado = (Alimento) getIntent().getSerializableExtra("alimentoSeleccionado");

        // Obtiene el nombre del alimento seleccionado
        String nombreAlimentoSeleccionado = alimentoSeleccionado.getNombre();

        // Comprueba si el nombre del alimento está en la lista de favoritos de la base de datos
        boolean encontrado = dbAdapter.nombreExiste(nombreAlimentoSeleccionado);

        if(encontrado){//SI YA ESTÁ SE ELIMINA
            dbAdapter.deleteItemByName(nombreAlimentoSeleccionado);
            // Muestra un mensaje indicando que se ha eliminado de favoritos
            Toast.makeText(this, "Alimento eliminado de favoritos", Toast.LENGTH_SHORT).show();

        }else{// SI NO SE AÑADE
            // Obtener la información del alimento de los extras del intent
            Intent intent = getIntent();
            String nombre = intent.getStringExtra("nombre");
            String imagenUrl = intent.getStringExtra("imagenUrl");
            String url = intent.getStringExtra("Url");
            String [] ingredients_withoutnull = intent.getStringArrayExtra("ingredients");

            //Eliminamos los null de ingredients
            ArrayList<String> listaTemp = new ArrayList<>();
            for (int i=0; i<ingredients_withoutnull.length;i++){
                if(ingredients_withoutnull[i]!=null){
                    listaTemp.add(ingredients_withoutnull[i]);
                }
            }
            String[] ingredients = listaTemp.toArray(new String[0]);
            String [] Nutrients = intent.getStringArrayExtra("nutrients");

            long aux = dbAdapter.createReceipt(nombre,imagenUrl,ingredients,Nutrients,url);
            // Muestra un mensaje indicando que se ha añadido a favoritos
            Toast.makeText(this, "Alimento añadido a favoritos", Toast.LENGTH_SHORT).show();
        }

    }
}