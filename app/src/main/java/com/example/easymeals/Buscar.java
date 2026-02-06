package com.example.easymeals;
import android.app.Activity;
import android.content.Intent;
import android.content.res.Resources;
import android.os.AsyncTask;
import android.os.Bundle;
import android.util.JsonReader;
import android.view.View;
import android.widget.AdapterView;
import android.widget.ListView;

import java.io.BufferedInputStream;
import java.io.IOException;
import java.io.InputStreamReader;
import java.net.URL;
import java.util.ArrayList;
import java.util.List;

import javax.net.ssl.HttpsURLConnection;

public class Buscar extends Activity {
    private String Api_id = "_______";      // Use your own API
    private String Api_key = "edamame_api";   // Use your own API
    ListView OptionList;
    String ing_buscar;


    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.pantalla3);
        Bundle ingredient = this.getIntent().getExtras();
        Resources res = getResources();
        String text = ingredient.getString("Ingredient");
        ing_buscar = text;
        System.out.println(ing_buscar);
        new Peticion().execute();

    }


    private class Peticion extends AsyncTask<View, Void, List<Alimento> >{
        @Override
        protected List<Alimento> doInBackground(View... urls) {
            System.out.println("Petición comienza");
            List<Alimento> result = null;
            System.out.println("https://api.edamam.com/api/recipes/v2?type=public&beta=false&q="+ing_buscar+"&app_id="+Api_id+"&app_key="+Api_key);
            result = makeCall("https://api.edamam.com/api/recipes/v2?type=public&beta=false&q="+ing_buscar+"&app_id="+Api_id+"&app_key="+Api_key);
            return result;

        }
        protected void onPostExecute(List<Alimento> result) {
            OptionList = findViewById(R.id.OptionListView);
            CustomAdapter customAdapter = new CustomAdapter(getApplicationContext(), result);
            OptionList.setAdapter(customAdapter);
            OptionList.setOnItemClickListener(new AdapterView.OnItemClickListener() {
                @Override
                public void onItemClick(AdapterView<?> parent, View view, int position, long id) {
                    // Obtiene el alimento seleccionado
                    Alimento alimentoSeleccionado = result.get(position);

                    // Crea un intent para pasar a la actividad InfoAlimento
                    Intent intent = new Intent(Buscar.this, InfoAlimento.class);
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
        private List<Alimento> makeCall(String stringURL) {

            URL url = null;
            BufferedInputStream is = null;
            JsonReader jsonReader;
            List<Alimento> temp = new ArrayList<>();

            try {
                url = new URL(stringURL);
            } catch (Exception ex) {
                System.out.println("Malformed URL");
            }

            try {
                if (url != null) {
                    HttpsURLConnection urlConnection = (HttpsURLConnection) url.openConnection();
                    is = new BufferedInputStream(urlConnection.getInputStream());
                }
            } catch (IOException ioe) {
                System.out.println("IOException");
            }

            if (is != null) {
                try {
                    jsonReader = new JsonReader(new InputStreamReader(is, "UTF-8"));
                    jsonReader.beginObject();
                    while (jsonReader.hasNext()) {
                        String name = jsonReader.nextName();
                        // Busca la cadena "results"
                        if (name.equals("hits")) {
                            // comienza un array de objetos
                            jsonReader.beginArray();
                            while (jsonReader.hasNext()) {
                                Alimento poi = new Alimento(null,null,new String[15], new String[24], null);
                                jsonReader.beginObject();
                                // comienza un objeto
                                while (jsonReader.hasNext()) {
                                    name = jsonReader.nextName();
                                    if (name.equals("recipe")) {
                                        //Dentro de recipe buscamos label e image
                                        jsonReader.beginObject();
                                        while (jsonReader.hasNext()) {
                                            name = jsonReader.nextName();
                                            if (name.equals("label")) {
                                                poi.setNombre(jsonReader.nextString());
                                                System.out.println("RECIPE NAME:" + poi.getNombre());
                                            } else if (name.equals("images")) {
                                                jsonReader.beginObject();
                                                while (jsonReader.hasNext()) {
                                                    name = jsonReader.nextName();
                                                    if (name.equals("REGULAR")) {
                                                        jsonReader.beginObject();
                                                        while (jsonReader.hasNext()) {
                                                            name = jsonReader.nextName();
                                                            if (name.equals("url")) {
                                                                poi.setImagenId(jsonReader.nextString());
                                                                System.out.println("IMAGE URL:" + poi.getImagenId());
                                                            } else {
                                                                jsonReader.skipValue();
                                                            }
                                                        }
                                                        jsonReader.endObject();

                                                    } else {
                                                        jsonReader.skipValue();
                                                    }
                                                }
                                                jsonReader.endObject();
                                            }else if(name.equals("url")){
                                                poi.setUrl_recipe(jsonReader.nextString());
                                                System.out.println("URL:" + poi.getUrl_recipe());
                                            } else if (name.equals("ingredientLines")) {
                                                jsonReader.beginArray();
                                                while(jsonReader.hasNext()) {
                                                    poi.addIngredientes(jsonReader.nextString());
                                                } jsonReader.endArray();
                                                System.out.println("INGREDIENTS");
                                                poi.printIngredients();
                                            } else if(name.equals("totalNutrients")) {
                                                jsonReader.beginObject();
                                                while (jsonReader.hasNext()) {
                                                    name = jsonReader.nextName();
                                                    if((name.equals("ENERC_KCAL"))||(name.equals("FAT"))||(name.equals("FASAT"))||(name.equals("CHOCDF"))||(name.equals("FIBTG"))||(name.equals("SUGAR"))||(name.equals("PROCNT"))||(name.equals("CHOLE"))){
                                                        jsonReader.beginObject();
                                                        while(jsonReader.hasNext()){
                                                            name = jsonReader.nextName();
                                                            if(name.equals("label")){
                                                                poi.addtotalNutrients(jsonReader.nextString());
                                                            }else if(name.equals("quantity")){
                                                                poi.addtotalNutrients(jsonReader.nextString());
                                                            }else if(name.equals("unit")){
                                                                poi.addtotalNutrients(jsonReader.nextString());
                                                            }else{
                                                                jsonReader.skipValue();
                                                            }
                                                        }
                                                        jsonReader.endObject();
                                                        ;
                                                    }else{
                                                        jsonReader.skipValue();
                                                    }
                                                }
                                                System.out.println("NUTRIENTS");
                                                poi.printotalNutrients();
                                                jsonReader.endObject();
                                            }else{
                                                jsonReader.skipValue();
                                            }
                                        }
                                        jsonReader.endObject();
                                    } else {
                                        jsonReader.skipValue();
                                    }
                                }
                                jsonReader.endObject();
                                temp.add(poi);
                            }
                            jsonReader.endArray();
                        } else {
                            jsonReader.skipValue();
                        }
                    }
                    jsonReader.endObject();
                    System.out.println("HEMOS ACABADO");
                } catch (Exception e) {
                    System.out.println("Exception" + e.getMessage());
                    e.printStackTrace();
                    List<Alimento> fallo = null;
                    return fallo;
                }
            }

            return temp;
        }


    }
}
