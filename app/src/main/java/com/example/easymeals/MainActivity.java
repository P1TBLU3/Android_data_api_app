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
        listaAlimentos.getRecetas().add(new Alimento("Pollo", "https://edamam-product-images.s3.amazonaws.com/web-img/4a5/4a5e86e3784fe64d8de5be6a424e4d8f?X-Amz-Security-Token=IQoJb3JpZ2luX2VjEEgaCXVzLWVhc3QtMSJHMEUCIQDRup5w%2ByMxFE3EIwYgwnfTihvWx1tP5iT4x8QjdLc%2FmgIgQJNDU62uWbRHfdIYImUNcroPXofaTlG%2BhfWO2R%2BY1eYqwQUIkf%2F%2F%2F%2F%2F%2F%2F%2F%2F%2FARAAGgwxODcwMTcxNTA5ODYiDILrgaVa%2B5I05R6a2iqVBRANe0W8msR6rYDCAblzi1xgR6TCOQOxBDFLvVf6EXsfHDk1IG9WIslVG9Jgin%2Fs2kcyFphO51Kptf%2B6Lm3XNBlcJk4xkScvIcL4iTCrrJWn4bHw%2BwSXQB02ekJDWyaFs0toxF798liR7EfWvtHS7oOC%2BiHu%2BPXh1fLtrVem%2Fad7vqK2dwExghT4AkHVrwapN6KB%2BmQNVVaVBokqipBp29ryEj6cGLVSntaS3G66AWg8uqOhf%2Bm1%2ByCC61Z%2BFjUispSqwLeA7kRuhaeP7ZF%2FGQxcc9DQbLwKNqeYTDgfg2katV%2FOaB2Az0372HNTKmJaivNKv5Z8g2yZwZzreMcUN56KL0R3XMoo7h95u%2Bm2Mtcq6syf92ASHMJI5O0DLn%2FHdlw%2BxgBp%2BlOcvmgE3yQOgsNpmlfhLL%2FtLE3CcDNTUiTgbKijSCY1XxutJibxOI56074gFCoFvcj0IAIWsf9XkHtkHh8D6GSoZLnjimaDEzC%2F6Htz1McJ%2F5FFEqbD1qqcCLmRGL7qTQSs8MvQoGFILeRByd%2F2%2FBBAZeFuqig37N6%2BUnYWtpR9HSJ85luaBYX0SB5nNnypjNl0dPsTD15qOqR3FhW9R4Nj4YHoe3dyKQn1aWAImhx2XO%2BQbPRVArA0ePUs%2BoT27lZlzi9DIHoHVgFQN%2FugCj02Nk2sS2Y%2BmM1MJlD7q6X1zhmSf9XeYucWL9GLmYFnzQ57XNTlu%2Ba6vsa8VD%2BNIi55vQhfi1zsjjZ%2B4%2FElcvqUi2ziaisTPV1OJaJIAB%2FVs%2BVCGfWyDN%2FW7uPmGY%2Bm4i6cbLRHfI8ZpXQVg577pDDiP%2BHsmmHfXBN8rpMQgo%2Fo%2FJV2ohz45pXHEYnExMVfdfHj106MOytexPjA8Zy0Fosw59qksQY6sQFaYYYUNqXOQ5SeHHo9qLynQxRP4ymuBN8yXHLAXqn4eNlQ8Dr%2BbxNARQ%2BlLaKwXPVTgANrg9SDbHReJiBo6vzfHUNaaoIHhacyCphPbdduSPJ7ntOaqcOoZqqlZf4DA16wU4GNGXZ7Gsk1g4OQG3RUgWnuEDROpgbZvorwUCOp8PucuMPq%2FADXEFF0DmajpPATDsMkaGKXMpvlq1uHLeHOWH3aqdZ0DRAyqO7AzmVUXm4%3D&X-Amz-Algorithm=AWS4-HMAC-SHA256&X-Amz-Date=20240424T174120Z&X-Amz-SignedHeaders=host&X-Amz-Expires=3600&X-Amz-Credential=ASIASXCYXIIFBI54C4T7%2F20240424%2Fus-east-1%2Fs3%2Faws4_request&X-Amz-Signature=661fa46ad6a49e41d180c2ee9ed9160ebe66475ba0c88a0d9ff58535c53b86e4", new String[]{"Información del pollo", "esta es la información del pollo"},new String[]{"nutrientes", "67", "324"}, "url cualquiera"));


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