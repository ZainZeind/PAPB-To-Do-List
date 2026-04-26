package com.zain.todolist.ui;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Toast;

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
                // Show Home with Task Groups visible
                loadFragment(new HomeFragment());
                Toast.makeText(this, "Task Groups", Toast.LENGTH_SHORT).show();
                return true;
            } else if (id == R.id.nav_profile) {
                Toast.makeText(this, "Profile feature coming soon", Toast.LENGTH_SHORT).show();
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

    /**
     * Navigate to a specific tab programmatically.
     * Called from Fragments (e.g., HomeFragment "View Task" → Tasks tab).
     */
    public void selectTab(int menuItemId) {
        bottomNav.setSelectedItemId(menuItemId);
    }
}
