
package com.example.discovertozeur;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;

public class itinerairesFragment extends Fragment {

    public itinerairesFragment() {
    }

    @Nullable
    @Override
    public View onCreateView(
            @NonNull LayoutInflater inflater,
            @Nullable ViewGroup container,
            @Nullable Bundle savedInstanceState) {

        return inflater.inflate(
                R.layout.fragment_itineraires,
                container,
                false
        );
    }

    @Override
    public void onViewCreated(
            @NonNull View view,
            @Nullable Bundle savedInstanceState) {

        super.onViewCreated(view, savedInstanceState);

        Button btnChebika = view.findViewById(R.id.btnChebika);
        Button btnTamerza = view.findViewById(R.id.btnTamerza);
        Button btnOngJmel = view.findViewById(R.id.btnOngJmel);
        Button btnChott = view.findViewById(R.id.btnChott);

        btnChebika.setOnClickListener(v ->
                ouvrirMap("Oasis de Chebika"));

        btnTamerza.setOnClickListener(v ->
                ouvrirMap("Tamerza"));

        btnOngJmel.setOnClickListener(v ->
                ouvrirMap("Ong Jmel"));

        btnChott.setOnClickListener(v ->
                ouvrirMap("Chott el Jerid"));
    }

    private void ouvrirMap(String destination) {

        MapFragment fragment = new MapFragment();

        Bundle bundle = new Bundle();
        bundle.putString("destination", destination);
        fragment.setArguments(bundle);

        requireActivity()
                .getSupportFragmentManager()
                .beginTransaction()
                .replace(R.id.fragmentContainer, fragment)
                .addToBackStack(null)
                .commit();
    }
}
