package com.example.discovertozeur;

import android.content.Context;
import android.content.SharedPreferences;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;

import java.util.HashSet;
import java.util.Set;

public class javaFavorisFragment extends Fragment {

    private SharedPreferences preferences;
    private LinearLayout favoritesContainer;
    private TextView tvEmptyFavorites;

    public javaFavorisFragment() {
    }

    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater,
                             @Nullable ViewGroup container,
                             @Nullable Bundle savedInstanceState) {

        return inflater.inflate(
                R.layout.fragment_favoris,
                container,
                false
        );
    }

    @Override
    public void onViewCreated(@NonNull View view,
                              @Nullable Bundle savedInstanceState) {
        super.onViewCreated(view, savedInstanceState);

        preferences = requireContext().getSharedPreferences(
                "MyFavorites",
                Context.MODE_PRIVATE
        );

        favoritesContainer = view.findViewById(R.id.favoritesContainer);
        tvEmptyFavorites = view.findViewById(R.id.tvEmptyFavorites);

        afficherFavoris();
    }

    private void afficherFavoris() {

        favoritesContainer.removeAllViews();

        Set<String> favoris = new HashSet<>(
                preferences.getStringSet("sites", new HashSet<>())
        );

        if (favoris.isEmpty()) {
            tvEmptyFavorites.setVisibility(View.VISIBLE);
            return;
        }

        tvEmptyFavorites.setVisibility(View.GONE);

        for (String site : favoris) {

            TextView item = new TextView(requireContext());

            item.setText("❤️  " + site);
            item.setTextSize(18);
            item.setTextColor(android.graphics.Color.BLACK);
            item.setPadding(20, 20, 20, 20);

            favoritesContainer.addView(item);
        }
    }
}