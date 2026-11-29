package com.example.discovertozeur;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Toast;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;

import com.google.android.material.button.MaterialButton;

class SitesFragment extends Fragment {

    public SitesFragment() {
    }

    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater,
                             @Nullable ViewGroup container,
                             @Nullable Bundle savedInstanceState) {
        return inflater.inflate(R.layout.fragment_sites, container, false);
    }

    @Override
    public void onViewCreated(@NonNull View view, @Nullable Bundle savedInstanceState) {
        super.onViewCreated(view, savedInstanceState);

        MaterialButton btnVoirTozeur = view.findViewById(R.id.btnVoirTozeur);
        MaterialButton btnVoirChebika = view.findViewById(R.id.btnVoirChebika);
        MaterialButton btnVoirPatrimoine = view.findViewById(R.id.btnVoirPatrimoine);

        if (btnVoirTozeur != null) {
            btnVoirTozeur.setOnClickListener(v ->
                    Toast.makeText(getContext(), "Tozeur : Oasis & Médina", Toast.LENGTH_SHORT).show()
            );
        }

        if (btnVoirChebika != null) {
            btnVoirChebika.setOnClickListener(v ->
                    Toast.makeText(getContext(), "Chebika & Tamerza : Oasis de montagne", Toast.LENGTH_SHORT).show()
            );
        }

        if (btnVoirPatrimoine != null) {
            btnVoirPatrimoine.setOnClickListener(v ->
                    Toast.makeText(getContext(), "Patrimoine tunisien sélectionné", Toast.LENGTH_SHORT).show()
            );
        }
    }
}