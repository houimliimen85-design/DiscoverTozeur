package com.example.discovertozeur;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ArrayAdapter;
import android.widget.EditText;
import android.widget.Spinner;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public class RechercheFragment extends Fragment {

    private EditText editRecherche;
    private Spinner spinnerGouvernorat, spinnerCategorie;
    private RecyclerView recyclerSites;
    private TextView txtAucunResultat;

    private SiteAdapter adapter;
    private final List<Site> listeSites = new ArrayList<>();
    private final List<Site> listeFiltree = new ArrayList<>();

    public RechercheFragment() {

    }

    @Nullable
    @Override
    public View onCreateView(
            @NonNull LayoutInflater inflater,
            @Nullable ViewGroup container,
            @Nullable Bundle savedInstanceState) {

        View view = inflater.inflate(
                R.layout.fragment_recherche, container, false);

        editRecherche = view.findViewById(R.id.editRecherche);
        spinnerGouvernorat = view.findViewById(R.id.spinnerGouvernorat);
        spinnerCategorie = view.findViewById(R.id.spinnerCategorie);
        recyclerSites = view.findViewById(R.id.recyclerSites);
        txtAucunResultat = view.findViewById(R.id.txtAucunResultat);


        String[] gouvernorats = {
                "Tous les gouvernorats",
                "Tozeur",
                "Gafsa",
                "Tunis",
                "Sousse",
                "Kebili",
                "Gabès"
        };


        String[] categories = {
                "Toutes les catégories",
                "Culture",
                "Nature",
                "Plage",
                "Patrimoine",
                "Musée",
                "Désert"
        };

        ArrayAdapter<String> adapterGouvernorat =
                new ArrayAdapter<>(requireContext(),
                        android.R.layout.simple_spinner_item,
                        gouvernorats);

        adapterGouvernorat.setDropDownViewResource(
                android.R.layout.simple_spinner_dropdown_item);

        spinnerGouvernorat.setAdapter(adapterGouvernorat);

        ArrayAdapter<String> adapterCategorie =
                new ArrayAdapter<>(requireContext(),
                        android.R.layout.simple_spinner_item,
                        categories);

        adapterCategorie.setDropDownViewResource(
                android.R.layout.simple_spinner_dropdown_item);

        spinnerCategorie.setAdapter(adapterCategorie);


        recyclerSites.setLayoutManager(
                new LinearLayoutManager(requireContext()));


        ajouterSites();

        adapter = new SiteAdapter(listeFiltree);
        recyclerSites.setAdapter(adapter);


        editRecherche.addTextChangedListener(
                new android.text.TextWatcher() {
                    @Override
                    public void beforeTextChanged(
                            CharSequence s, int start, int count, int after) {
                    }

                    @Override
                    public void onTextChanged(
                            CharSequence s, int start, int before, int count) {
                        filtrerSites();
                    }

                    @Override
                    public void afterTextChanged(
                            android.text.Editable s) {
                    }
                });


        spinnerGouvernorat.setOnItemSelectedListener(
                new android.widget.AdapterView.OnItemSelectedListener() {

                    @Override
                    public void onItemSelected(
                            android.widget.AdapterView<?> parent,
                            View view, int position, long id) {
                        filtrerSites();
                    }

                    @Override
                    public void onNothingSelected(
                            android.widget.AdapterView<?> parent) {
                    }
                });


        spinnerCategorie.setOnItemSelectedListener(
                new android.widget.AdapterView.OnItemSelectedListener() {

                    @Override
                    public void onItemSelected(
                            android.widget.AdapterView<?> parent,
                            View view, int position, long id) {
                        filtrerSites();
                    }

                    @Override
                    public void onNothingSelected(
                            android.widget.AdapterView<?> parent) {
                    }
                });

        return view;
    }


    private void ajouterSites() {

        listeSites.clear();

        listeSites.add(new Site(
                "Oasis de Tozeur", "Tozeur", "Nature"));

        listeSites.add(new Site(
                "Musée Dar Cherait", "Tozeur", "Culture"));

        listeSites.add(new Site(
                "Chott el Jerid", "Tozeur", "Nature"));

        listeSites.add(new Site(
                "Site archéologique de Gafsa", "Gafsa", "Patrimoine"));

        listeSites.add(new Site(
                "Amphithéâtre d'El Jem", "Mahdia", "Patrimoine"));

        listeSites.add(new Site(
                "Plage de Monastir", "Monastir", "Plage"));

        listeSites.add(new Site(
                "Matmata", "Gabès", "Culture"));

        listeFiltree.clear();
        listeFiltree.addAll(listeSites);
    }


    private void filtrerSites() {

        String recherche = editRecherche.getText()
                .toString()
                .toLowerCase(Locale.ROOT)
                .trim();

        String gouvernorat =
                spinnerGouvernorat.getSelectedItem().toString();

        String categorie =
                spinnerCategorie.getSelectedItem().toString();

        listeFiltree.clear();

        for (Site site : listeSites) {

            boolean nomCorrespond =
                    site.getNom().toLowerCase(Locale.ROOT)
                            .contains(recherche);

            boolean gouvernoratCorrespond =
                    gouvernorat.equals("Tous les gouvernorats")
                            || site.getGouvernorat()
                            .equalsIgnoreCase(gouvernorat);

            boolean categorieCorrespond =
                    categorie.equals("Toutes les catégories")
                            || site.getCategorie()
                            .equalsIgnoreCase(categorie);

            if (nomCorrespond
                    && gouvernoratCorrespond
                    && categorieCorrespond) {

                listeFiltree.add(site);
            }
        }

        adapter.notifyDataSetChanged();

        // Afficher un message si aucun résultat
        if (listeFiltree.isEmpty()) {
            txtAucunResultat.setVisibility(View.VISIBLE);
            recyclerSites.setVisibility(View.GONE);
        } else {
            txtAucunResultat.setVisibility(View.GONE);
            recyclerSites.setVisibility(View.VISIBLE);
        }
    }


    public static class Site {

        private final String nom;
        private final String gouvernorat;
        private final String categorie;

        public Site(String nom, String gouvernorat, String categorie) {
            this.nom = nom;
            this.gouvernorat = gouvernorat;
            this.categorie = categorie;
        }

        public String getNom() {
            return nom;
        }

        public String getGouvernorat() {
            return gouvernorat;
        }

        public String getCategorie() {
            return categorie;
        }
    }


    private static class SiteAdapter
            extends RecyclerView.Adapter<SiteAdapter.SiteViewHolder> {

        private final List<Site> sites;

        public SiteAdapter(List<Site> sites) {
            this.sites = sites;
        }

        @NonNull
        @Override
        public SiteViewHolder onCreateViewHolder(
                @NonNull ViewGroup parent, int viewType) {

            View view = LayoutInflater.from(parent.getContext())
                    .inflate(R.layout.item_site_recherche,
                            parent, false);

            return new SiteViewHolder(view);
        }

        @Override
        public void onBindViewHolder(
                @NonNull SiteViewHolder holder, int position) {

            Site site = sites.get(position);

            holder.txtNom.setText(site.getNom());
            holder.txtGouvernorat.setText(
                    "Gouvernorat : " + site.getGouvernorat());

            holder.txtCategorie.setText(
                    "Catégorie : " + site.getCategorie());
        }

        @Override
        public int getItemCount() {
            return sites.size();
        }

        static class SiteViewHolder extends RecyclerView.ViewHolder {

            TextView txtNom, txtGouvernorat, txtCategorie;

            public SiteViewHolder(@NonNull View itemView) {
                super(itemView);

                txtNom = itemView.findViewById(R.id.txtNomSite);
                txtGouvernorat =
                        itemView.findViewById(R.id.txtGouvernoratSite);
                txtCategorie =
                        itemView.findViewById(R.id.txtCategorieSite);
            }
        }
    }
}