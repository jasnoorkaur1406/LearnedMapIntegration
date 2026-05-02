package com.example.maps;

import androidx.annotation.NonNull;
import androidx.core.app.ActivityCompat;
import androidx.fragment.app.FragmentActivity;

import android.Manifest;
import android.content.Intent;
import android.content.pm.PackageManager;
import android.graphics.Color;
import android.location.Location;
import android.net.Uri;
import android.os.Bundle;

import com.android.volley.Request;
import com.android.volley.RequestQueue;
import com.android.volley.Response;
import com.android.volley.VolleyError;
import com.android.volley.toolbox.StringRequest;
import com.android.volley.toolbox.Volley;
import com.google.android.gms.location.FusedLocationProviderClient;
import com.google.android.gms.location.LocationRequest;
import com.google.android.gms.location.LocationServices;
import com.google.android.gms.location.Priority;
import com.google.android.gms.maps.CameraUpdateFactory;
import com.google.android.gms.maps.GoogleMap;
import com.google.android.gms.maps.OnMapReadyCallback;
import com.google.android.gms.maps.SupportMapFragment;
import com.google.android.gms.maps.model.LatLng;
import com.google.android.gms.maps.model.MarkerOptions;
import com.example.maps.databinding.ActivityMapsBinding;
import com.google.android.gms.maps.model.PolylineOptions;
import com.google.android.gms.tasks.OnCompleteListener;
import com.google.android.gms.tasks.Task;

import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

import java.util.List;

public class MapsActivity extends FragmentActivity implements OnMapReadyCallback {

    private GoogleMap mMap; //eh variable Google Map object store karega
    private ActivityMapsBinding binding; //eh ViewBinding aa,XML views nu findViewById bina access karan layi

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
// layout nu load kar reha,layout memory ch aagya
        binding = ActivityMapsBinding.inflate(getLayoutInflater());
// layout, screen te show ho reha
        setContentView(binding.getRoot());

// eh line us fragment nu find kar rahi aa ->map-view labh reha
        SupportMapFragment mapFragment = (SupportMapFragment) getSupportFragmentManager()
                .findFragmentById(R.id.map);

//  map load hon ch time lgda
// "jdo map ready hove, minu das" fir onMapReady() call hovega
        mapFragment.getMapAsync(this);
    }

    /**
     * Manipulates the map once available.
     * This callback is triggered when the map is ready to be used.
     * This is where we can add markers or lines, add listeners or move the camera. In this case,
     * we just add a marker near Sydney, Australia.
     * If Google Play services is not installed on the device, the user will be prompted to install
     * it inside the SupportMapFragment. This method will only be triggered once the user has
     * installed Google Play services and returned to the app.
     */
    @Override
    public void onMapReady(GoogleMap googleMap) {
        mMap = googleMap; //googleMap object nu mMap variable ch store kita

////         Add a marker in Sydney and move the camera
////        LatLng sydney = new LatLng(-34, 151);
////        mMap.addMarker(new MarkerOptions().position(sydney).title("Marker in Sydney"));
////        mMap.moveCamera(CameraUpdateFactory.newLatLng(sydney));
//
//
        LatLng office = new LatLng(30.3442392, 76.3983169);
        mMap.addMarker(new MarkerOptions().position(office).title("My Office"));
        mMap.setMapType(googleMap.MAP_TYPE_HYBRID);
        mMap.moveCamera(CameraUpdateFactory.newLatLngZoom(office,20));
//
//
//
//// eh Google da location provider aa
//// GPS + Network combine karda
//// accurate location dinda "location fetch karan layi engine"
//        FusedLocationProviderClient Client = LocationServices.getFusedLocationProviderClient(MapsActivity.this);
//// Permission check
//        if (ActivityCompat.checkSelfPermission(this, Manifest.permission.ACCESS_FINE_LOCATION) != PackageManager.PERMISSION_GRANTED && ActivityCompat.checkSelfPermission(this, Manifest.permission.ACCESS_COARSE_LOCATION) != PackageManager.PERMISSION_GRANTED) {
//            // TODO: Consider calling
//            //    ActivityCompat#requestPermissions
//            // here to request the missing permissions, and then overriding
//            //   public void onRequestPermissionsResult(int requestCode, String[] permissions,
//            //                                          int[] grantResults)
//            // to handle the case where the user grants the permission. See the documentation
//            // for ActivityCompat#requestPermissions for more details.
//            return;
//        }
//// high accuracy GPS location mang reha
//        Client.getCurrentLocation(Priority.PRIORITY_HIGH_ACCURACY,null).addOnCompleteListener(new OnCompleteListener<Location>() {
//            @Override
//            public void onComplete(@NonNull Task<Location> task) {
//// location object mil reha //example: lat = 31.326, lng = 75.576
//                Location location = task.getResult();
//// latitude (upr-thle position)
//                double lat = location.getLatitude();
//// longitude (left-right position)
//                double lng = location.getLongitude();
//// Google Maps layi location format create kita
//                LatLng latLng = new LatLng(lat,lng);
//
//                mMap.setMapType(googleMap.MAP_TYPE_HYBRID); //hybrid = satellite + roads
//                mMap.addMarker(new MarkerOptions().position(latLng).title("Current Location"));
//                mMap.moveCamera(CameraUpdateFactory.newLatLngZoom(latLng,15));
//
//            }
//        });
//        -----------------------------------------------------------------------------
//        je apa chahne an v ik marker toh duje marker route show hove pr google maps di app khule

        mMap.setOnMapClickListener(new GoogleMap.OnMapClickListener() {
            @Override
            public void onMapClick(@NonNull LatLng latLng) {

//   Eh line Google Maps direction URL bana rahi aa
                String uri = "https://www.google.com/maps/dir/?api=1" //uri is layi use kiti ja rahi aa taaki Google Maps nu dassiye ki kitho → kithe direction chahidi aa.
                        + "&origin=" + office.latitude + "," + office.longitude
                        + "&destination=" + latLng.latitude + "," + latLng.longitude;
//   Is URL nu open karo
                Intent intent = new Intent(Intent.ACTION_VIEW, Uri.parse(uri));
//   google maps app kholo
                intent.setPackage("com.google.android.apps.maps");
                startActivity(intent);


            }
        });
//        ------------------------------------------------------------------------------
//        je apa chahne an v ik marker toh duje marker route show hove pr apni app ch hi khule

//        mMap.setOnMapClickListener(new GoogleMap.OnMapClickListener() {
//            @Override
//            public void onMapClick(@NonNull LatLng latLng) {
//
//                mMap.addMarker(new MarkerOptions().position(latLng).title("Current Location"));
//                mMap.moveCamera(CameraUpdateFactory.newLatLngZoom(latLng,15));
//                String url = "https://maps.googleapis.com/maps/api/directions/json?"
//                        + "origin=" + office. latitude + "," + office. longitude
//                        + "&destination=" + latLng.latitude + "," + latLng. longitude
//                        + "&key=AIzaSyAaaXQFa10l0gbs9n3DWxq0duPh02nBkJY";
//
//                RequestQueue queue = Volley.newRequestQueue(MapsActivity. this);
//                StringRequest stringRequest = new StringRequest(Request.Method.GET, url, new Response.Listener<String>() {
//                    @Override
//                    public void onResponse(String s) {
//
//                        try {
//                            JSONObject object= new JSONObject(s);
//                            JSONArray routes = object.getJSONArray("routes");
//                            if(routes.length()>0) {
//
//                                JSONObject topRoute= routes.getJSONObject(0);
//                                JSONArray line = topRoute.getJSONArray(" overview lines");
//                                String polyline = line.getString(0);
//
//
////                                List<LatLng> points = PolyUtil.decode(polyline);
//
//                                PolylineOptions options = new PolylineOptions()
////                                        .addAll(points)
//                                        .width(10)
//                                        .color(Color. BLUE);
//
//                                mMap.addPolyline(options);
//
//                            }
//
//                        } catch (JSONException e) {
//                            throw new RuntimeException(e);
//                        }
//                    }
//                }, new Response.ErrorListener() {
//                    @Override
//                    public void onErrorResponse(VolleyError volleyError) {
//
//                    }
//                });



//            }
//        });



    }

}