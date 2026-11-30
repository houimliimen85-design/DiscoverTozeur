
package com.example.discovertozeur;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.FrameLayout;
import android.widget.ImageButton;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;

import org.osmdroid.config.Configuration;
import org.osmdroid.tileprovider.tilesource.TileSourceFactory;
import org.osmdroid.util.GeoPoint;
import org.osmdroid.views.MapView;
import org.osmdroid.views.overlay.Marker;

public class MapFragment extends Fragment {

    private MapView mapView;
    private FrameLayout mapContainer;
    private String destination = "Tozeur";

    public MapFragment() {
    }

    @Nullable
    @Override
    public View onCreateView(
            @NonNull LayoutInflater inflater,
            @Nullable ViewGroup container,
            @Nullable Bundle savedInstanceState) {

        return inflater.inflate(
                R.layout.fragment_map,
                container,
                false
        );
    }

    @Override
    public void onViewCreated(
            @NonNull View view,
            @Nullable Bundle savedInstanceState) {

        super.onViewCreated(view, savedInstanceState);


        Configuration.getInstance().setUserAgentValue(
                "DiscoverTozeur/1.0"
        );
        if (getArguments() != null) {
            destination = getArguments().getString(
                    "destination",
                    "Tozeur"
            );
        }

        TextView txtNom = view.findViewById(
                R.id.txtNomDestination
        );

        txtNom.setText(destination);

        mapContainer = view.findViewById(
                R.id.map_container
        );

        ImageButton btnRetour = view.findViewById(
                R.id.btnRetourMap
        );

        btnRetour.setOnClickListener(v ->
                requireActivity()
                        .getSupportFragmentManager()
                        .popBackStack()
        );

        Button btnDemarrer = view.findViewById(
                R.id.btnDemarrerItineraire
        );

        btnDemarrer.setOnClickListener(v ->
                afficherCarte()
        );
    }

    private void afficherCarte() {

        mapContainer.setVisibility(View.VISIBLE);

        if (mapView != null) {
            return;
        }

        mapView = new MapView(requireContext());

        mapView.setTileSource(
                TileSourceFactory.MAPNIK
        );

        mapView.setMultiTouchControls(true);

        mapContainer.addView(mapView);

        GeoPoint position = getPositionDestination();

        mapView.getController().setZoom(12.0);
        mapView.getController().setCenter(position);

        Marker marker = new Marker(mapView);

        marker.setPosition(position);
        marker.setTitle(destination);

        marker.setAnchor(
                Marker.ANCHOR_CENTER,
                Marker.ANCHOR_BOTTOM
        );

        mapView.getOverlays().add(marker);

        mapView.invalidate();
    }

    private GeoPoint getPositionDestination() {

        String nom = destination.toLowerCase();

        if (nom.contains("chebika")) {
            return new GeoPoint(34.309, 7.933);
        }

        if (nom.contains("tamerza")) {
            return new GeoPoint(34.389, 7.943);
        }

        if (nom.contains("ong jmel")) {
            return new GeoPoint(33.970, 7.800);
        }

        if (nom.contains("chott")) {
            return new GeoPoint(33.700, 8.400);
        }

        return new GeoPoint(33.9197, 8.1335);
    }

    @Override
    public void onResume() {
        super.onResume();

        if (mapView != null) {
            mapView.onResume();
        }
    }

    @Override
    public void onPause() {

        if (mapView != null) {
            mapView.onPause();
        }

        super.onPause();
    }

    @Override
    public void onDestroyView() {

        if (mapView != null) {
            mapView.onDetach();
            mapView = null;
        }

        super.onDestroyView();
    }
}
