package com.example.discovertozeur;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.Toast;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;

public class AccueilFragment extends Fragment {

    public AccueilFragment() {
    }

    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater,
                             @Nullable ViewGroup container,
                             @Nullable Bundle savedInstanceState) {
        return inflater.inflate(R.layout.fragment_accueil, container, false);
    }

    @Override
    public void onViewCreated(@NonNull View view, @Nullable Bundle savedInstanceState) {
        super.onViewCreated(view, savedInstanceState);

        Button btnExplorer = view.findViewById(R.id.btnExplorer);
        Button btnGoItineraires = view.findViewById(R.id.btnGoItineraires);
        Button btnGoCarte = view.findViewById(R.id.btnGoCarte);
        Button btnGoFavoris = view.findViewById(R.id.btnGoFavoris);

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
                    Toast.makeText(getContext(), "Itinéraires", Toast.LENGTH_SHORT).show()
            );
        }

        if (btnGoCarte != null) {
            btnGoCarte.setOnClickListener(v ->
                    Toast.makeText(getContext(), "Carte touristique", Toast.LENGTH_SHORT).show()
            );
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
    }
}