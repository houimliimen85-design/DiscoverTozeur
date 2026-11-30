
package com.example.discovertozeur;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;

public class AccueilFragment extends Fragment {

    public AccueilFragment() {
    }

    @Nullable
    @Override
    public View onCreateView(
            @NonNull LayoutInflater inflater,
            @Nullable ViewGroup container,
            @Nullable Bundle savedInstanceState) {

        return inflater.inflate(
                R.layout.fragment_accueil,
                container,
                false
        );
    }

    @Override
    public void onViewCreated(
            @NonNull View view,
            @Nullable Bundle savedInstanceState) {

        super.onViewCreated(view, savedInstanceState);

        Button btnExplorer = view.findViewById(R.id.btnExplorer);
        Button btnGoItineraires = view.findViewById(R.id.btnGoItineraires);
        Button btnGoCarte = view.findViewById(R.id.btnGoCarte);
        Button btnGoFavoris = view.findViewById(R.id.btnGoFavoris);

        // Explorer
        btnExplorer.setOnClickListener(v ->
                ouvrirPage(new sitesFragment())
        );

        // Itinéraires
        btnGoItineraires.setOnClickListener(v ->
                ouvrirPage(new itinerairesFragment())
        );

        // Carte
        btnGoCarte.setOnClickListener(v ->
                ouvrirPage(new MapFragment())
        );

        // Favoris
        btnGoFavoris.setOnClickListener(v ->
                ouvrirPage(new FavorisFragment())
        );
    }

    private void ouvrirPage(Fragment fragment) {

        requireActivity()
                .getSupportFragmentManager()
                .beginTransaction()
                .replace(R.id.fragmentContainer, fragment)
                .addToBackStack(null)
                .commit();
    }
}
