package com.example.easymeals;

import androidx.appcompat.app.AppCompatActivity;

import android.content.Context;
import android.content.Intent;
import android.content.SharedPreferences;
import android.os.Bundle;
import android.os.SystemClock;
import android.widget.ListView;

import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;


public class MainActivity extends AppCompatActivity {

    private DbAdapter dbAdapter;
    private ListView m_listview;

    private static final String DATABASE_NAME = "data";
    private static final String PRELOADED_DATABASE_NAME = "preloaded.db";



    // para indicar en un Intent si se quiere crear una nueva nota o editar una existente
    private static final int ACTIVITY_CREATE=0;
    private static final int ACTIVITY_EDIT=1;






    Lista listaAlimentos; // Instancia de ListaAlimentos
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        //creamos el adaptador de la BD y la abrimos
        dbAdapter = new DbAdapter(this);
        dbAdapter.open();

        // Lo siguiente se ejecuta sólo la primera vez que se instala la
        // aplicación.
        // Si no existe la base de datos, la copiamos del directorio assets
        SharedPreferences mPreferences = this.getSharedPreferences("first_time", Context.MODE_PRIVATE);
        Boolean firstTime = mPreferences.getBoolean("firstTime", true);
        if (firstTime) {
            try {
                String destPath = "/data/data/" + getPackageName() + "/databases/" + DATABASE_NAME;

                System.out.println("Traza: no existe el fichero");
                InputStream in = getAssets().open(PRELOADED_DATABASE_NAME);
                OutputStream out = new FileOutputStream(destPath);

                byte[] buffer = new byte[1024];
                int length;
                while ((length = in.read(buffer)) > 0) {
                    out.write(buffer, 0, length);
                }
                in.close();
                out.flush();
                out.close();
                SharedPreferences.Editor editor = mPreferences.edit();
                editor.putBoolean("firstTime", false);
                editor.commit();
            } catch (IOException e) {
                e.printStackTrace();
            }
        }



        listaAlimentos = Lista.getInstancia();

        // Llena la lista de recetas con los datos necesarios
        listaAlimentos.getRecetas().clear(); // Limpiamos la lista antes de agregar nuevos elementos
        listaAlimentos.getRecetas().add(new Alimento("Pollo", "https://recetasdecocina.elmundo.es/wp-content/uploads/2024/12/pollo-asado-1024x683.jpg", new String[]{"Información del pollo", "esta es la información del pollo"},new String[]{"nutrientes", "67", "324"}, "url cualquiera"));


        new WaitThread().start();
    }
    class WaitThread extends Thread {
        @Override
        public void run() {
            SystemClock.sleep(2000);
            dbAdapter.close();
            Intent intent = new Intent(MainActivity.this, Pantalla2.class);
            startActivity(intent);
        }
    }
}