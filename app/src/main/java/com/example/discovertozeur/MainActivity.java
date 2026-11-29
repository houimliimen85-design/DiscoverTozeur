package com.example.discovertozeur;

import android.os.Bundle;
import android.view.MenuItem;

import androidx.activity.EdgeToEdge;
import androidx.annotation.NonNull;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.GravityCompat;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;
import androidx.drawerlayout.widget.DrawerLayout;
import androidx.fragment.app.Fragment;

import com.google.android.material.appbar.MaterialToolbar;
import com.google.android.material.navigation.NavigationView;

public class MainActivity extends AppCompatActivity {

    private DrawerLayout drawerLayout;
    private NavigationView navigationView;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_main);

        drawerLayout = findViewById(R.id.drawerLayout);
        MaterialToolbar toolbar = findViewById(R.id.toolbar);
        navigationView = findViewById(R.id.navigationView);

        ViewCompat.setOnApplyWindowInsetsListener(drawerLayout, (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        setSupportActionBar(toolbar);
        toolbar.setNavigationOnClickListener(v -> drawerLayout.openDrawer(GravityCompat.START));

        if (savedInstanceState == null) {
            openFragment(new AccueilFragment(), false);
            navigationView.setCheckedItem(R.id.nav_accueil);
        }

        navigationView.setNavigationItemSelectedListener(new NavigationView.OnNavigationItemSelectedListener() {
            @Override
            public boolean onNavigationItemSelected(@NonNull MenuItem item) {
                int id = item.getItemId();

                if (id == R.id.nav_accueil) {
                    openFragment(new AccueilFragment(), false);
                } else if (id == R.id.nav_decouvrir) {
                    openFragment(new SitesFragment(), true);
                } else if (id == R.id.nav_favoris) {
                    openFragment(new AccueilFragment(), true);
                } else if (id == R.id.nav_itineraires) {
                    openFragment(new AccueilFragment(), true);
                } else if (id == R.id.nav_carte) {
                    openFragment(new CarteTouristiqueFragment(), true);

                } else if (id == R.id.nav_a_propos) {
                    openFragment(new AccueilFragment(), true);
                }

                drawerLayout.closeDrawer(GravityCompat.START);
                return true;
            }
        });
    }

    public void selectMenuItem(int menuItemId) {
        if (navigationView != null && navigationView.getMenu().findItem(menuItemId) != null) {
            navigationView.setCheckedItem(menuItemId);
            navigationView.getMenu().performIdentifierAction(menuItemId, 0);
        }
    }

    public void openFragment(Fragment fragment, boolean addToBackStack) {
        if (isFinishing() || isDestroyed()) {
            return;
        }
        androidx.fragment.app.FragmentTransaction transaction = getSupportFragmentManager()
                .beginTransaction()
                .replace(R.id.fragmentContainer, fragment);

        if (addToBackStack) {
            transaction.addToBackStack(null);
        }

        transaction.commit();
    }
}