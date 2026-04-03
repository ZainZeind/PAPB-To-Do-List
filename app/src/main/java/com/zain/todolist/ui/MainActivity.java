package com.zain.todolist.ui;

import android.content.Intent;
import android.os.Bundle;
import android.view.MenuItem;

import androidx.annotation.NonNull;
import androidx.appcompat.app.AppCompatActivity;
import androidx.fragment.app.Fragment;

import com.google.android.material.bottomnavigation.BottomNavigationView;
import com.zain.todolist.R;
import com.zain.todolist.ui.addproject.AddProjectActivity;
import com.zain.todolist.ui.home.HomeFragment;
import com.zain.todolist.ui.tasks.TasksFragment;

public class MainActivity extends AppCompatActivity {

    private BottomNavigationView bottomNav;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        bottomNav = findViewById(R.id.bottomNavigation);

        // Load home fragment by default
        if (savedInstanceState == null) {
            loadFragment(new HomeFragment());
        }

        bottomNav.setOnItemSelectedListener(item -> {
            int id = item.getItemId();
            if (id == R.id.nav_home) {
                loadFragment(new HomeFragment());
                return true;
            } else if (id == R.id.nav_calendar) {
                loadFragment(new TasksFragment());
                return true;
            } else if (id == R.id.nav_add) {
                // Open Add Project Activity
                startActivity(new Intent(this, AddProjectActivity.class));
                return false; // don't select this tab
            } else if (id == R.id.nav_groups) {
                loadFragment(new HomeFragment()); // Reuse home for now
                return true;
            } else if (id == R.id.nav_profile) {
                loadFragment(new HomeFragment()); // Reuse home for now
                return true;
            }
            return false;
        });

        // FAB click
        findViewById(R.id.fabAdd).setOnClickListener(v -> {
            startActivity(new Intent(this, AddProjectActivity.class));
        });
    }

    private void loadFragment(Fragment fragment) {
        getSupportFragmentManager()
                .beginTransaction()
                .replace(R.id.fragmentContainer, fragment)
                .commit();
    }
}
