package com.example.discovertozeur;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;

import org.osmdroid.config.Configuration;
import org.osmdroid.tileprovider.tilesource.XYTileSource;
import org.osmdroid.util.GeoPoint;
import org.osmdroid.views.MapView;
import org.osmdroid.views.overlay.Marker;

public class CarteTouristiqueFragment extends Fragment {

    private MapView mapView;

    public CarteTouristiqueFragment() {
    }

    @Nullable
    @Override
    public View onCreateView(
            @NonNull LayoutInflater inflater,
            @Nullable ViewGroup container,
            @Nullable Bundle savedInstanceState) {

        Configuration.getInstance().setUserAgentValue(
                "DiscoverTozeur/1.0"
        );

        return inflater.inflate(
                R.layout.fragment_carte_touristique,
                container,
                false
        );
    }

    @Override
    public void onViewCreated(
            @NonNull View view,
            @Nullable Bundle savedInstanceState) {

        super.onViewCreated(view, savedInstanceState);

        mapView = view.findViewById(R.id.mapView);

        if (mapView == null) return;

        XYTileSource tileSource = new XYTileSource(
                "Mapnik",
                0,
                19,
                256,
                ".png",
                new String[]{
                        "https://tile.openstreetmap.org/"
                }
        );

        mapView.setTileSource(tileSource);
        mapView.setMultiTouchControls(true);

        // Centre de la carte
        GeoPoint centre = new GeoPoint(34.05, 8.00);

        mapView.getController().setZoom(8.5);
        mapView.getController().setCenter(centre);

        // 1. Palmeraie de Tozeur
        ajouterMarker(
                new GeoPoint(33.9197, 8.1335),
                "Palmeraie de Tozeur",
                "Oasis naturelle et palmeraie."
        );

        // 2. Musée Dar Charaït
        ajouterMarker(
                new GeoPoint(33.9144, 8.1411),
                "Musée Dar Charaït",
                "Musée culturel de Tozeur."
        );

        // 3. Chott El Jerid
        ajouterMarker(
                new GeoPoint(33.7000, 8.4000),
                "Chott El Jerid",
                "Grand lac salé du sud tunisien."
        );

        // 4. Oasis de Chebika
        ajouterMarker(
                new GeoPoint(34.3170, 7.9330),
                "Oasis de Chebika",
                "Oasis de montagne et paysage naturel."
        );

        // 5. Canyon de Midès
        ajouterMarker(
                new GeoPoint(34.3830, 7.8830),
                "Canyon de Midès",
                "Canyon naturel près de Tamerza."
        );
    }

    private void ajouterMarker(
            GeoPoint position,
            String titre,
            String description) {

        Marker marker = new Marker(mapView);

        marker.setPosition(position);
        marker.setTitle(titre);
        marker.setSnippet(description);

        marker.setAnchor(
                Marker.ANCHOR_CENTER,
                Marker.ANCHOR_BOTTOM
        );

        mapView.getOverlays().add(marker);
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
        super.onPause();

        if (mapView != null) {
            mapView.onPause();
        }
    }

    @Override
    public void onDestroyView() {
        super.onDestroyView();

        if (mapView != null) {
            mapView.onDetach();
            mapView = null;
        }
    }
}