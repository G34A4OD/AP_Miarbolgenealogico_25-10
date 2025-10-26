package com.example.ap_mirbolgenealgico_25_10;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.TextView;

import androidx.activity.EdgeToEdge;
import androidx.annotation.NonNull;
import androidx.appcompat.app.AppCompatActivity;
import androidx.cardview.widget.CardView;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import com.google.android.gms.maps.CameraUpdateFactory;
import com.google.android.gms.maps.GoogleMap;
import com.google.android.gms.maps.OnMapReadyCallback;
import com.google.android.gms.maps.SupportMapFragment;
import com.google.android.gms.maps.model.BitmapDescriptorFactory;
import com.google.android.gms.maps.model.LatLng;
import com.google.android.gms.maps.model.Marker;
import com.google.android.gms.maps.model.MarkerOptions;

import java.util.HashMap;
import java.util.Map;

public class MainActivity extends AppCompatActivity implements OnMapReadyCallback, GoogleMap.OnMarkerClickListener {
    private GoogleMap myMap;
    private Map<Marker, LocationData> markerLocationMap;
    private CardView locationCard;
    private TextView locationTitle;
    private TextView locationDescription;
    private TextView familyMember;
    private ImageView locationImage;
    private ImageView familyImage;
    private Button closeCardButton;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);
        initializeCardViews();

        SupportMapFragment mapFragment = (SupportMapFragment) getSupportFragmentManager().findFragmentById(R.id.map);
        mapFragment.getMapAsync(this);
    }

    private void initializeCardViews() {
        locationCard = findViewById(R.id.locationCard);
        locationTitle = findViewById(R.id.locationTitle);
        locationDescription = findViewById(R.id.locationDescription);
        familyMember = findViewById(R.id.familyMember);
        locationImage = findViewById(R.id.locationImage);
        familyImage = findViewById(R.id.familyImage);
        closeCardButton = findViewById(R.id.closeCardButton);
        closeCardButton.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                hideLocationCard();
            }
        });
    }

    @Override
    public void onMapReady(GoogleMap googleMap) {
        myMap = googleMap;
        markerLocationMap = new HashMap<>();
        myMap.setOnMarkerClickListener(this);


        LocationData univalleData = new LocationData(
            "Universidad del Valle",
            "Universidad donde estudio Ingeniería de Sistemas",
            "Yo",
            R.drawable.univalle,
            R.drawable.yo,
            -17.721639020723664, -63.17478397710306
        );

        LocationData metricaData = new LocationData(
            "Métrica Ltda",
            "Empresa donde trabaja mi papá como desarrollador",
            "Mi Papá",
            R.drawable.metrica,
            R.drawable.papa,
            -17.741076340306524, -63.1457222172359
        );

        LocationData consultorioData = new LocationData(
            "Consultorio Dental",
            "Consultorio donde trabaja mi mamá como odontóloga",
            "Mi Mamá",
            R.drawable.consultorio,
            R.drawable.mama,
            -17.6989388340706, -63.1296528376568
        );

        LocationData colegioData = new LocationData(
            "Colegio San Agustín",
            "Colegio donde estudia mi hermana",
            "Mi Hermana",
            R.drawable.colegio,
            R.drawable.hermana,
            -17.760025848071713, -63.18974874868618
        );

        LatLng uniValle = new LatLng(univalleData.getLatitude(), univalleData.getLongitude());
        Marker univalleMarker = myMap.addMarker(new MarkerOptions()
            .position(uniValle)
            .title(univalleData.getTitle())
            .icon(BitmapDescriptorFactory.defaultMarker(BitmapDescriptorFactory.HUE_BLUE)));
        markerLocationMap.put(univalleMarker, univalleData);

        LatLng trabajo = new LatLng(metricaData.getLatitude(), metricaData.getLongitude());
        Marker metricaMarker = myMap.addMarker(new MarkerOptions()
            .position(trabajo)
            .title(metricaData.getTitle())
            .icon(BitmapDescriptorFactory.defaultMarker(BitmapDescriptorFactory.HUE_RED)));
        markerLocationMap.put(metricaMarker, metricaData);

        LatLng consultorio = new LatLng(consultorioData.getLatitude(), consultorioData.getLongitude());
        Marker consultorioMarker = myMap.addMarker(new MarkerOptions()
            .position(consultorio)
            .title(consultorioData.getTitle())
            .icon(BitmapDescriptorFactory.defaultMarker(BitmapDescriptorFactory.HUE_GREEN)));
        markerLocationMap.put(consultorioMarker, consultorioData);

        LatLng colegio = new LatLng(colegioData.getLatitude(), colegioData.getLongitude());
        Marker colegioMarker = myMap.addMarker(new MarkerOptions()
            .position(colegio)
            .title(colegioData.getTitle())
            .icon(BitmapDescriptorFactory.defaultMarker(BitmapDescriptorFactory.HUE_YELLOW)));
        markerLocationMap.put(colegioMarker, colegioData);
        myMap.moveCamera(CameraUpdateFactory.newLatLngZoom(uniValle, 12));
    }

    @Override
    public boolean onMarkerClick(Marker marker) {
        LocationData locationData = markerLocationMap.get(marker);
        if (locationData != null) {
            showLocationCard(locationData);
            return true;
        }
        return false;
    }
    private void showLocationCard(LocationData locationData) {
        locationTitle.setText(locationData.getTitle());
        locationDescription.setText(locationData.getDescription());
        familyMember.setText(locationData.getFamilyMember());
        locationImage.setImageResource(locationData.getLocationImageRes());
        familyImage.setImageResource(locationData.getFamilyImageRes());
        
        locationCard.setVisibility(View.VISIBLE);
    }

    private void hideLocationCard() {
        locationCard.setVisibility(View.GONE);
    }
    @Override
    public void onPointerCaptureChanged(boolean hasCapture) {
        super.onPointerCaptureChanged(hasCapture);
    }
}