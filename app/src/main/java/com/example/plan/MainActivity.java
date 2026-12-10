package com.example.plan;

import android.os.Bundle;
import android.view.Menu;
import android.view.SubMenu;
import android.view.View;
import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.ActionBarDrawerToggle;
import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.widget.Toolbar;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;
import androidx.drawerlayout.widget.DrawerLayout;
import com.google.android.material.floatingactionbutton.FloatingActionButton;
import com.google.android.material.navigation.NavigationView;
import com.google.android.material.snackbar.Snackbar;
import java.util.Arrays;
import java.util.List;

public class MainActivity extends AppCompatActivity {
  NavigationView navigationView;
  DrawerLayout drawerLayout;
  Toolbar toolbar;

  @Override
  protected void onCreate(Bundle savedInstanceState) {
    super.onCreate(savedInstanceState);
    EdgeToEdge.enable(this);
    setContentView(R.layout.activity_main);
    ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
      Insets bars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
      v.setPadding(bars.left, 0, bars.right, bars.bottom); // the action bar takes the top
      return insets;
    });
    drawerLayout = findViewById(R.id.drawer_layout);
    navigationView = findViewById(R.id.nav_view);
    toolbar = findViewById(R.id.toolbar);
    setSupportActionBar(toolbar);
    ActionBarDrawerToggle toggle = new ActionBarDrawerToggle(this, drawerLayout, toolbar, // Passing the toolbar here is required for the icon to appear
        R.string.navigation_drawer_open, R.string.navigation_drawer_close);
    drawerLayout.addDrawerListener(toggle);
    toggle.syncState();
    FloatingActionButton fab = findViewById(R.id.fab);
    fab.setOnClickListener(new View.OnClickListener() {
      @Override
      public void onClick(View view) {
        addDynamicSubMenu();
        Snackbar.make(view, R.string.fab_clicked, Snackbar.LENGTH_SHORT).show();
      }
    });
  }

  public void addDynamicSubMenu() {
    final int DYNAMIC_GROUP_ID = 100;
    Menu menu = navigationView.getMenu();
    SubMenu subMenu = menu.addSubMenu(DYNAMIC_GROUP_ID, Menu.NONE, Menu.NONE, "Categories");
    List<String> categories = Arrays.asList("Dec 10 ✓", "Dec 11 ×", "Dec 12 ×","Dec 13 ×","Dec 14 ×","Dec 15 ×","Dec 16 ×");
    for (int i = 0; i < categories.size(); i++) {
      String title = categories.get(i);
      int itemId = 100 + i;
      subMenu.add(DYNAMIC_GROUP_ID, itemId, i, title).setIcon(R.drawable.ic_android_head);
    }
  }
}
