package com.example.task;

import android.os.Bundle;
import android.view.Menu;
import androidx.activity.OnBackPressedCallback;
import androidx.appcompat.app.ActionBarDrawerToggle;
import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.widget.Toolbar;
import androidx.core.view.GravityCompat;
import androidx.drawerlayout.widget.DrawerLayout;
import androidx.fragment.app.Fragment;
import com.google.android.material.bottomnavigation.BottomNavigationView;
import com.google.android.material.navigation.NavigationView;

public class MainActivity extends AppCompatActivity {

    private DrawerLayout drawerLayout;
    private NavigationView navView;
    private BottomNavigationView bottomNav;
    private Toolbar toolbar;
    private String currentTag = "HOME";

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        toolbar = findViewById(R.id.toolbar);
        setSupportActionBar(toolbar);

        drawerLayout = findViewById(R.id.drawer_layout);
        navView = findViewById(R.id.nav_view);
        bottomNav = findViewById(R.id.bottom_navigation);

        // ربط أيقونة الهمبرغر بالـ Drawer
        ActionBarDrawerToggle toggle = new ActionBarDrawerToggle(
                this, drawerLayout, toolbar, R.string.open_nav, R.string.close_nav);
        drawerLayout.addDrawerListener(toggle);
        toggle.syncState();

        // فتح الواجهة الرئيسية أول مرة
        if (savedInstanceState == null) {
            navigateTo(new HomeFragment(), "HOME", R.id.nav_favorites, "Favorites", true);
        }

        // 1. الضغط على القائمة السفلية (Bottom Navigation)
        bottomNav.setOnItemSelectedListener(item -> {
            handleNavigation(item.getItemId());
            return true;
        });


        navView.setNavigationItemSelectedListener(item -> {
            handleNavigation(item.getItemId());
            drawerLayout.closeDrawer(GravityCompat.START);
            return true;
        });


        getOnBackPressedDispatcher().addCallback(this, new OnBackPressedCallback(true) {
            @Override
            public void handleOnBackPressed() {

                if (drawerLayout.isDrawerOpen(GravityCompat.START)) {
                    drawerLayout.closeDrawer(GravityCompat.START);
                }

                else if (!currentTag.equals("HOME")) {
                    navigateTo(new HomeFragment(), "HOME", R.id.nav_favorites, "Favorites", true);
                }

                else {
                    HomeFragment homeFragment = (HomeFragment) getSupportFragmentManager().findFragmentByTag("HOME");
                    if (homeFragment != null && homeFragment.getCurrentTabPosition() != 0) {
                        homeFragment.resetToFirstTab();
                    } else {

                        setEnabled(false);
                        getOnBackPressedDispatcher().onBackPressed();
                    }
                }
            }
        });
    }

    private void handleNavigation(int itemId) {
        if (itemId == R.id.nav_favorites) {
            navigateTo(new HomeFragment(), "HOME", itemId, "Favorites", true);
        } else if (itemId == R.id.nav_music) {
            navigateTo(SimpleFragment.newInstance("Music"), "MUSIC", itemId, "Music", true);
        } else if (itemId == R.id.nav_places) {
            navigateTo(SimpleFragment.newInstance("Places"), "PLACES", itemId, "Places", true);
        } else if (itemId == R.id.nav_news) {
            navigateTo(SimpleFragment.newInstance("News"), "NEWS", itemId, "News", true);
        } else if (itemId == R.id.nav_settings) {
            // عنصر موجود في الـ Drawer فقط
            navigateTo(SimpleFragment.newInstance("Settings"), "SETTINGS", itemId, "Settings", false);
        }
    }

    private void navigateTo(Fragment fragment, String tag, int itemId, String title, boolean inBottomNav) {
        if (currentTag.equals(tag)) return;

        currentTag = tag;
        getSupportFragmentManager()
                .beginTransaction()
                .replace(R.id.fragment_container, fragment, tag)
                .commit();

        if (getSupportActionBar() != null) {
            getSupportActionBar().setTitle(title);
        }

        // تحديث الـ Drawer ليكون Active
        navView.setCheckedItem(itemId);

        // تحديث الـ Bottom Navigation
        if (inBottomNav) {
            bottomNav.getMenu().findItem(itemId).setChecked(true);
        } else {
            uncheckBottomNav();
        }
    }

    // إلغاء التحديد من القائمة السفلية عند فتح صفحة خاصة بالـ Drawer فقط
    private void uncheckBottomNav() {
        Menu menu = bottomNav.getMenu();
        menu.setGroupCheckable(0, true, false);
        for (int i = 0; i < menu.size(); i++) {
            menu.getItem(i).setChecked(false);
        }
        menu.setGroupCheckable(0, true, true);
    }
}