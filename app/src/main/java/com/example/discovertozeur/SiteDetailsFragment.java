
package com.example.discovertozeur;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;

import com.google.android.material.button.MaterialButton;

public class SiteDetailsFragment extends Fragment {

    public SiteDetailsFragment() {
    }

    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater,
                             @Nullable ViewGroup container,
                             @Nullable Bundle savedInstanceState) {

        return inflater.inflate(
                R.layout.fragment_site_details,
                container,
                false
        );
    }

    @Override
    public void onViewCreated(@NonNull View view,
                              @Nullable Bundle savedInstanceState) {
        super.onViewCreated(view, savedInstanceState);

        TextView title = view.findViewById(R.id.tvDetailTitle);
        TextView description = view.findViewById(R.id.tvDetailDescription);
        TextView history = view.findViewById(R.id.tvDetailHistory);
        TextView activities = view.findViewById(R.id.tvDetailActivities);

        ImageView image = view.findViewById(R.id.imgDetailSite);

        MaterialButton back = view.findViewById(R.id.btnRetourSites);

        String site = "Tozeur";

        if (getArguments() != null) {
            site = getArguments().getString("site", "Tozeur");
        }

        if (site.equals("Tozeur")) {

            title.setText("Palmeraie et Médina de Tozeur");

            description.setText(
                    "Tozeur est une ville du sud-ouest tunisien, connue pour ses oasis, ses palmiers et son architecture traditionnelle."
            );

            history.setText(
                    "La médina de Tozeur est célèbre pour ses constructions en briques de terre cuite et ses motifs géométriques."
            );

            activities.setText(
                    "• Visiter la médina.\n" +
                            "• Découvrir la palmeraie.\n" +
                            "• Faire une promenade dans l'oasis."
            );

            image.setImageResource(R.drawable.tozeur);

        } else if (site.equals("Chebika")) {

            title.setText("Oasis de Chebika");

            description.setText(
                    "Chebika est une magnifique oasis de montagne située dans le gouvernorat de Tozeur."
            );

            history.setText(
                    "Ce village possède un ancien patrimoine traditionnel et des paysages naturels exceptionnels."
            );

            activities.setText(
                    "• Découvrir les cascades.\n" +
                            "• Explorer les montagnes.\n" +
                            "• Visiter l'ancien village."
            );

            image.setImageResource(R.drawable.chbika);

        } else {

            title.setText("Patrimoine de Tunisie");

            description.setText(
                    "La Tunisie possède un patrimoine historique et culturel riche."
            );

            history.setText(
                    "Son patrimoine comprend des monuments historiques, des traditions et une architecture ancienne."
            );

            activities.setText(
                    "• Visiter les monuments historiques.\n" +
                            "• Découvrir les traditions.\n" +
                            "• Explorer les sites culturels."
            );

            image.setImageResource(R.drawable.patrimoine);
        }

        back.setOnClickListener(v -> {
            requireActivity()
                    .getSupportFragmentManager()
                    .popBackStack();
        });
    }
}
