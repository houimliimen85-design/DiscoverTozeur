package com.example.discovertozeur;

import android.os.Bundle;
import android.view.MenuItem;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;
import androidx.core.view.GravityCompat;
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
        setContentView(R.layout.activity_main);

        drawerLayout = findViewById(R.id.drawerLayout);
        MaterialToolbar toolbar = findViewById(R.id.toolbar);
        navigationView = findViewById(R.id.navigationView);

        setSupportActionBar(toolbar);

        toolbar.setNavigationOnClickListener(v ->
                drawerLayout.openDrawer(GravityCompat.START)
        );

        if (savedInstanceState == null) {
            openFragment(new AccueilFragment(), false);
            navigationView.setCheckedItem(R.id.nav_accueil);
        }

        navigationView.setNavigationItemSelectedListener(item -> {
            int id = item.getItemId();

            if (id == R.id.nav_accueil) {
                openFragment(new AccueilFragment(), false);
            } else if (id == R.id.nav_decouvrir) {
                openFragment(new sitesFragment(), true);
            } else if (id == R.id.nav_favoris) {
                showMessage("Mes favoris");
            } else if (id == R.id.nav_itineraires) {
                showMessage("Mes itinéraires");
            } else if (id == R.id.nav_carte) {
                showMessage("Carte touristique");
            } else if (id == R.id.nav_a_propos) {
                showMessage("À propos de Discover Tozeur");
            }

            drawerLayout.closeDrawer(GravityCompat.START);
            return true;
        });
    }

    public void selectMenuItem(int itemId) {
        if (navigationView != null) {
            MenuItem item = navigationView.getMenu().findItem(itemId);
            if (item != null) {
                item.setChecked(true);
                navigationView.getMenu().performIdentifierAction(itemId, 0);
            }
        }
    }

    public void openFragment(Fragment fragment, boolean addToBackStack) {
        if (isFinishing() || isDestroyed()) {
            return;
        }

        androidx.fragment.app.FragmentTransaction transaction =
                getSupportFragmentManager()
                        .beginTransaction()
                        .replace(R.id.fragmentContainer, fragment);

        if (addToBackStack) {
            transaction.addToBackStack(null);
        }

        transaction.commit();
    }

    private void showMessage(String message) {
        Toast.makeText(this, message, Toast.LENGTH_SHORT).show();
    }

    public void handleOnBackPressed() {
        if (drawerLayout.isDrawerOpen(GravityCompat.START)) {
            drawerLayout.closeDrawer(GravityCompat.START);
        } else if (getSupportFragmentManager().getBackStackEntryCount() > 0) {
            getSupportFragmentManager().popBackStack();
        } else {
            super.onBackPressed();
        }
    }
}