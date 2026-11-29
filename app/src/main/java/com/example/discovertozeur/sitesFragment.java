
package com.example.discovertozeur;

import android.content.Context;
import android.content.SharedPreferences;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import android.widget.Toast;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;

import com.google.android.material.button.MaterialButton;

import java.util.HashSet;
import java.util.Set;

public class sitesFragment extends Fragment {

    private SharedPreferences preferences;

    public sitesFragment() {
    }

    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater,
                             @Nullable ViewGroup container,
                             @Nullable Bundle savedInstanceState) {

        return inflater.inflate(R.layout.fragment_sites, container, false);
    }

    @Override
    public void onViewCreated(@NonNull View view,
                              @Nullable Bundle savedInstanceState) {
        super.onViewCreated(view, savedInstanceState);

        preferences = requireContext().getSharedPreferences(
                "MyFavorites",
                Context.MODE_PRIVATE
        );

        // Boutons Voir détails
        MaterialButton btnVoirTozeur =
                view.findViewById(R.id.btnVoirTozeur);

        MaterialButton btnVoirChebika =
                view.findViewById(R.id.btnVoirChebika);

        MaterialButton btnVoirPatrimoine =
                view.findViewById(R.id.btnVoirPatrimoine);

        if (btnVoirTozeur != null) {
            btnVoirTozeur.setOnClickListener(v ->
                    ouvrirDetails("Tozeur"));
        }

        if (btnVoirChebika != null) {
            btnVoirChebika.setOnClickListener(v ->
                    ouvrirDetails("Chebika"));
        }

        if (btnVoirPatrimoine != null) {
            btnVoirPatrimoine.setOnClickListener(v ->
                    ouvrirDetails("Patrimoine"));
        }

        // Les coeurs
        TextView heartTozeur =
                view.findViewById(R.id.heartTozeur);

        TextView heartChebika =
                view.findViewById(R.id.heartChebika);

        TextView heartPatrimoine =
                view.findViewById(R.id.heartPatrimoine);

        configurerCoeur(heartTozeur, "Tozeur");
        configurerCoeur(heartChebika, "Chebika");
        configurerCoeur(heartPatrimoine, "Patrimoine");
    }

    private void configurerCoeur(TextView coeur, String site) {

        if (coeur == null) {
            return;
        }

        actualiserCoeur(coeur, site);

        coeur.setOnClickListener(v -> {

            Set<String> favoris = new HashSet<>(
                    preferences.getStringSet("sites", new HashSet<>())
            );

            if (favoris.contains(site)) {

                favoris.remove(site);

                Toast.makeText(
                        requireContext(),
                        "Supprimé des favoris",
                        Toast.LENGTH_SHORT
                ).show();

            } else {

                favoris.add(site);

                Toast.makeText(
                        requireContext(),
                        "Ajouté aux favoris ❤️",
                        Toast.LENGTH_SHORT
                ).show();
            }

            preferences.edit()
                    .putStringSet("sites", favoris)
                    .apply();

            actualiserCoeur(coeur, site);
        });
    }

    private void actualiserCoeur(TextView coeur, String site) {

        Set<String> favoris = preferences.getStringSet(
                "sites",
                new HashSet<>()
        );

        if (favoris.contains(site)) {
            coeur.setText("♥");
            coeur.setTextColor(android.graphics.Color.RED);
        } else {
            coeur.setText("♡");
            coeur.setTextColor(android.graphics.Color.RED);
        }
    }

    private void ouvrirDetails(String site) {

        SiteDetailsFragment fragment = new SiteDetailsFragment();

        Bundle bundle = new Bundle();
        bundle.putString("site", site);
        fragment.setArguments(bundle);

        if (getActivity() instanceof MainActivity) {
            ((MainActivity) getActivity()).openFragment(fragment, true);
        }
    }
}
