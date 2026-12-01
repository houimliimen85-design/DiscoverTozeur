package com.example.discovertozeur;

import android.os.Bundle;
import android.view.MenuItem;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.activity.OnBackPressedCallback;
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
            Insets systemBars = insets.getInsets(
                    WindowInsetsCompat.Type.systemBars()
            );
            v.setPadding(
                    systemBars.left,
                    systemBars.top,
                    systemBars.right,
                    systemBars.bottom
            );
            return insets;
        });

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
                openFragment(new MapFragment(), true);

            } else if (id == R.id.nav_favoris) {
                showMessage("Mes favoris");

            } else if (id == R.id.nav_itineraires) {
                openFragment(new itinerairesFragment(), true);

            } else if (id == R.id.nav_carte) {
                openFragment(new CarteTouristiqueFragment(), true);

            } else if (id == R.id.nav_a_propos) {
                openFragment(new AProposFragment(), true);
            }

            drawerLayout.closeDrawer(GravityCompat.START);
            return true;
        });
    }

    public void selectMenuItem(int menuItemId) {
        if (navigationView != null) {
            MenuItem item = navigationView.getMenu().findItem(menuItemId);

            if (item != null) {
                navigationView.setCheckedItem(menuItemId);
                navigationView.getMenu().performIdentifierAction(menuItemId, 0);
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

    private void handleOnBackPressed() {
        getOnBackPressedDispatcher().addCallback(this, new OnBackPressedCallback(true) {
            @Override
            public void handleOnBackPressed() {
                if (drawerLayout != null && drawerLayout.isDrawerOpen(GravityCompat.START)) {
                    drawerLayout.closeDrawer(GravityCompat.START);
                } else if (getSupportFragmentManager().getBackStackEntryCount() > 0) {
                    getSupportFragmentManager().popBackStack();
                } else {
                    setEnabled(false);
                    getOnBackPressedDispatcher().onBackPressed();
                }
            }
        });
    }}