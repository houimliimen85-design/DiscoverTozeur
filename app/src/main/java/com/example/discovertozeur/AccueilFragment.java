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

        Button btnExplorer = view.findViewById(R.id.btnDecouvrirSites);

        Button btnGoItineraires = view.findViewById(R.id.btnItineraires);

        Button btnGoCarte = view.findViewById(R.id.btnCarteTouristique);

        Button btnGoFavoris = view.findViewById(R.id.btnMesFavoris);

        Button btnCinq = view.findViewById(R.id.btnAPropos);

        if (btnExplorer != null) {
            btnExplorer.setOnClickListener(v -> {
                if (getActivity() instanceof MainActivity) {
                    ((MainActivity) getActivity()).openFragment(new sitesFragment(), true);
                } else if (isAdded()) {
                    getParentFragmentManager()
                            .beginTransaction()
                            .replace(R.id.fragmentContainer, new sitesFragment())
                            .addToBackStack(null)
                            .commit();
                }
            });
        }

        if (btnGoItineraires != null) {
            btnGoItineraires.setOnClickListener(v ->
                    ouvrirPage(new itinerairesFragment()));
        }

        if (btnGoCarte != null) {
            btnGoCarte.setOnClickListener(v ->
                    ouvrirPage(new CarteTouristiqueFragment()));
        }

        if (btnGoFavoris != null) {
            btnGoFavoris.setOnClickListener(v -> {
                if (getActivity() instanceof MainActivity) {
                    ((MainActivity) getActivity()).openFragment(
                            new FavorisFragment(),
                            true
                    );
                }
            });
        }



        if (btnCinq != null) {
            btnCinq.setOnClickListener(v ->
                    ouvrirPage(new AProposFragment()));
        }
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