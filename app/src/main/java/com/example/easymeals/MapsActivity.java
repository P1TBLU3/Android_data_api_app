package com.example.easymeals;
import android.content.pm.PackageManager;
import android.location.Location;
import android.os.AsyncTask;
import android.os.Bundle;
import androidx.core.app.ActivityCompat;
import androidx.fragment.app.FragmentActivity;

import com.google.android.gms.location.LocationServices;
import com.google.android.gms.maps.CameraUpdateFactory;
import com.google.android.gms.maps.GoogleMap;
import com.google.android.gms.maps.OnMapReadyCallback;
import com.google.android.gms.maps.SupportMapFragment;
import com.google.android.gms.maps.model.CameraPosition;
import com.google.android.gms.maps.model.LatLng;
import com.google.android.gms.location.FusedLocationProviderClient;
import com.google.android.gms.maps.model.MarkerOptions;
import com.google.android.gms.tasks.OnSuccessListener;
import android.util.JsonReader;
import android.view.View;
import android.widget.ListView;
import javax.net.ssl.HttpsURLConnection;

import java.io.BufferedInputStream;
import java.io.IOException;
import java.io.InputStreamReader;
import java.net.URL;
import java.util.ArrayList;
import java.util.List;

public class MapsActivity extends FragmentActivity implements OnMapReadyCallback {

    private GoogleMap mMap;

    private String apiKey = "maps_api";     // USE YOUR OWN API KEY :)
    private double latitud = 0;
    private double longitud = 0;
    private ListView m_listview;


    private final int REQUEST_PERMISSION_ACCESS_FINE_LOCATION=1;
    @Override
    protected void onCreate(Bundle savedInstanceState) {

        super.onCreate(savedInstanceState);

        setContentView(R.layout.mapa);

        //Comprobamos que tenemos permisos

        if (checkSelfPermission(android.Manifest.permission.ACCESS_FINE_LOCATION) == PackageManager.PERMISSION_GRANTED) {

            System.out.println("HELLOLOCATION: Tenemos permisos...");

        } else {

            // no tiene permiso, solicitarlo

            requestPermissions(new String[]{android.Manifest.permission.ACCESS_FINE_LOCATION}, REQUEST_PERMISSION_ACCESS_FINE_LOCATION);

            // cuando se nos conceda el permiso se llamará a onRequestPermissionsResult()

        }

        SupportMapFragment mapFragment = (SupportMapFragment) getSupportFragmentManager()

                .findFragmentById(R.id.map);

        mapFragment.getMapAsync(this);



    }
    //Creamos clase para guardar los supermercados
    class GooglePlace {
        private String name;
        private String latitude;
        private String longitude;

        public GooglePlace() {
            this.name = "";
            this.latitude = "";
            this.longitude = "";
        }

        public void setName(String name) {
            this.name = name;
        }

        public void setLatitude(String latitude) {
            this.latitude = latitude;
        }

        public void setLongitude(String longitude) {
            this.longitude = longitude;
        }

        public String getName() {
            return name;
        }

        public String getLatitude() {
            return latitude;
        }

        public String getLongitude() {
            return longitude;
        }

    }
    @Override
    public void onMapReady(GoogleMap googleMap) {
        mMap = googleMap;

        // Habilitar la capa de "Mi ubicación"
        if (ActivityCompat.checkSelfPermission(this, android.Manifest.permission.ACCESS_FINE_LOCATION) != PackageManager.PERMISSION_GRANTED && ActivityCompat.checkSelfPermission(this, android.Manifest.permission.ACCESS_COARSE_LOCATION) != PackageManager.PERMISSION_GRANTED) {
            // TODO: Consider calling
            //    ActivityCompat#requestPermissions
            // here to request the missing permissions, and then overriding
            //   public void onRequestPermissionsResult(int requestCode, String[] permissions,
            //                                          int[] grantResults)
            // to handle the case where the user grants the permission. See the documentation
            // for ActivityCompat#requestPermissions for more details.
            return;
        }
        mMap.setMyLocationEnabled(true);

        // Obtener la última ubicación conocida ChatGpt
        FusedLocationProviderClient fusedLocationClient = LocationServices.getFusedLocationProviderClient(this);
        fusedLocationClient.getLastLocation()
                .addOnSuccessListener(this, new OnSuccessListener<Location>() {
                    @Override
                    public void onSuccess(Location location) {
                        if (location != null) {
                            // Obtener las coordenadas de la ubicación actual
                            LatLng myLocation = new LatLng(location.getLatitude(), location.getLongitude());
                            //Guardamos la latitud y longitud en dos variables
                            latitud = myLocation.latitude;
                            longitud = myLocation.longitude;

                            // Mover la cámara del mapa a la ubicación actual
                            CameraPosition myPosition = new CameraPosition.Builder()
                                    .target(myLocation).zoom(17).bearing(90).tilt(30).build();
                            mMap.animateCamera(CameraUpdateFactory.newCameraPosition(myPosition));
                            System.out.println("Vamos a la URL");
                            System.out.println(latitud);
                            System.out.println(longitud);
                            new GooglePlaces().execute();

                        }
                    }
                });
    }
    //Hacemos la consulta al API de GooglePlaces y añadimos marcadores
    private class GooglePlaces extends AsyncTask<View, Void, ArrayList<GooglePlace>> {
        @Override
        protected ArrayList<GooglePlace> doInBackground(View... urls) {
            System.out.println("Petición comienza");
            ArrayList<GooglePlace> temp = null;
            System.out.println("https://maps.googleapis.com/maps/api/place/nearbysearch/json?location="+latitud+","+longitud+"&radius=1000&types=grocery_or_supermarket&key=" + apiKey);
            temp = makeCall("https://maps.googleapis.com/maps/api/place/nearbysearch/json?location="+latitud+","+longitud+"&radius=1000&types=grocery_or_supermarket&key=" + apiKey);
            return temp;

        }
        @Override
        protected void onPostExecute(ArrayList<GooglePlace> result) {
            for (int i = 0; i < result.size(); i++) {
                // make a list of the venus that are loaded in the list.
                // show the name, the category and the city
                String  Nombre = result.get(i).getName();
                double latitud =Double.parseDouble(result.get(i).getLatitude());
                double longitud=Double.parseDouble(result.get(i).getLongitude());
                mMap.addMarker(new MarkerOptions().position(new LatLng(latitud,longitud)).title(Nombre));
            }
        }
    }
    public ArrayList<GooglePlace> makeCall(String stringURL) {

        URL url = null;
        BufferedInputStream is = null;
        JsonReader jsonReader;
        ArrayList<GooglePlace> temp = new ArrayList<GooglePlace>();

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
                    if (name.equals("results")) {
                        // comienza un array de objetos
                        jsonReader.beginArray();
                        while (jsonReader.hasNext()) {
                            GooglePlace poi = new GooglePlace();
                            jsonReader.beginObject();
                            // comienza un objeto
                            while (jsonReader.hasNext()) {
                                name = jsonReader.nextName();
                                if (name.equals("name")) {
                                    // si clave "name" guarda el valor
                                    poi.setName(jsonReader.nextString());
                                    System.out.println("PLACE NAME:" + poi.getName());
                                } else if (name.equals("geometry")) {
                                    // Si clave "geometry" empieza un objeto
                                    jsonReader.beginObject();
                                    while (jsonReader.hasNext()) {
                                        name = jsonReader.nextName();
                                        if (name.equals("location")) {
                                            // dentro de "geometry", si clave "location" empieza un objeto
                                            jsonReader.beginObject();
                                            while (jsonReader.hasNext()) {
                                                name = jsonReader.nextName();
                                                // se queda con los valores de "lat" y "long" de ese objeto
                                                if (name.equals("lat")) {
                                                    poi.setLatitude(jsonReader.nextString());
                                                    System.out.println("PLACE LATITUDE:" + poi.getLatitude());
                                                } else if (name.equals("lng")) {
                                                    poi.setLongitude(jsonReader.nextString());
                                                    System.out.println("PLACE LONGITUDE:" + poi.getLongitude());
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
                                } else{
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
            } catch (Exception e) {
                System.out.println("Exception");
                return new ArrayList<GooglePlace>();
            }
        }

        return temp;}



}