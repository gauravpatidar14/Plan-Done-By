package com.example.plan;

import android.os.Bundle;
import android.os.Environment;
import android.view.Menu;
import android.view.MenuItem;
import android.view.SubMenu;
import android.view.View;
import android.widget.EditText;
import android.widget.TextView;
import android.widget.Toast;
import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.ActionBarDrawerToggle;
import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.widget.Toolbar;
import androidx.core.graphics.Insets;
import androidx.core.view.GravityCompat;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;
import androidx.drawerlayout.widget.DrawerLayout;
import com.google.android.material.floatingactionbutton.FloatingActionButton;
import com.google.android.material.navigation.NavigationView;
import com.google.android.material.snackbar.Snackbar;
import com.google.gson.Gson;
import com.google.gson.reflect.TypeToken;
import java.io.*;
import java.lang.reflect.Type;
import java.text.SimpleDateFormat;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.*;

public class MainActivity extends AppCompatActivity {
  NavigationView navigationView;
  DrawerLayout drawerLayout;
  Toolbar toolbar;
  TextView tx_mat;
  Currency currency;
  FloatingActionButton fab;
  View headerView;
  EditText et_plan;
  ArrayList<String> planList;

  @Override
  protected void onCreate(Bundle savedInstanceState) {
    super.onCreate(savedInstanceState);
    EdgeToEdge.enable(this);
    setContentView(R.layout.activity_main);
    ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
      Insets bars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
      v.setPadding(bars.left, bars.top, bars.right, bars.bottom);
      return insets;
    });
    drawerLayout = findViewById(R.id.drawer_layout);
    navigationView = findViewById(R.id.nav_view);
    toolbar = findViewById(R.id.toolbar);
    tx_mat = findViewById(R.id.tx_material);
    fab = findViewById(R.id.fab);
    et_plan = findViewById(R.id.et_plan);
    setSupportActionBar(toolbar);
    ActionBarDrawerToggle toggle = new ActionBarDrawerToggle(this, drawerLayout, toolbar,
        R.string.navigation_drawer_open, R.string.navigation_drawer_close);
    drawerLayout.addDrawerListener(toggle);
    toggle.syncState();
    headerView = navigationView.getHeaderView(0);
    TextView tv_total_currency = headerView.findViewById(R.id.tv_total_currency);
    TextView tv_today_date = headerView.findViewById(R.id.nav_header_email);
    LocalDateTime today = LocalDateTime.now();
    DateTimeFormatter dtf = DateTimeFormatter.ofPattern("MMM dd, yyyy \n\thh:mm a\n\t EEE");
    String fs = today.format(dtf);
    tv_today_date.setText(fs);
    currency = new Currency();
    tv_total_currency.setText("Year : " + currency.getYear() + "Y ~ ");
    tv_total_currency.append("\n" + "Months : " + currency.getMonths() + "M");
    tv_total_currency.append("\n" + "Days : " + currency.getDays() + "D");
    tv_total_currency.append("\n" + "Hours : " + currency.getHours() + "H");
    tv_total_currency.append("\n" + "Minutes : " + currency.getMinutes() + "m");
    if (planList == null)
      planList = new ArrayList<String>();
    getPlanListFromStorage();// set planList from storage
    showPlanList();
    fab.setOnClickListener(new View.OnClickListener() {
      @Override
      public void onClick(View view) {
        String plan = et_plan.getText().toString();

        if (plan != null && plan.trim().length() > 3) {
          SimpleDateFormat sdf = new SimpleDateFormat("hh:mm a", Locale.getDefault());
          String time_stamp = sdf.format(new Date());
          Snackbar.make(view, plan + " • " + time_stamp, Snackbar.LENGTH_SHORT).show();
          et_plan.setText("");
          planList.add(plan + " • " + time_stamp);
         updateUi();
          savePlanListToStorage();
        }
        addDynamicSubMenu();
      }
    });
  }
public void updateUi(){
  tx_mat.append("\n\t"+planList.get(planList.size()-1));
}
  public void showPlanList() {
    if (planList != null && planList.size() > 0) {
      for (String s : planList)
        tx_mat.append("\n\t" + s);
    }
  }

  public void savePlanListToStorage() {
    Gson gson = new Gson();
    Type listType = new TypeToken<ArrayList<String>>() {
    }.getType();
    File file = new File(Environment.getExternalStorageDirectory() + "/Plan_Data/plan2.json");
    if (!file.exists()) {
      try {
        file.createNewFile();
        BufferedWriter writer = new BufferedWriter(new FileWriter(file));
        gson.toJson(planList, writer);
        writer.flush();
        writer.close();
        Toast.makeText(getBaseContext(), "plan2 created", Toast.LENGTH_SHORT).show();
      } catch (IOException e) {
        Toast.makeText(getBaseContext(), e.getLocalizedMessage(), Toast.LENGTH_SHORT).show();
      }
    } else {
      try {
        BufferedWriter writer = new BufferedWriter(new FileWriter(file));
        gson.toJson(planList, writer);
        writer.flush();
        writer.close();
        Toast.makeText(getBaseContext(), "plan2 updated", Toast.LENGTH_SHORT).show();
      } catch (IOException e) {
        Toast.makeText(getBaseContext(), e.getLocalizedMessage(), Toast.LENGTH_SHORT).show();
      }
    }
  }

  public void getPlanListFromStorage() {
    Gson gson = new Gson();
    Type listType = new TypeToken<ArrayList<String>>() {
    }.getType();
    String filename2 = Environment.getExternalStorageDirectory() + "/Plan_Data/plan2.json";
    String data2 = readLocalStorageJsonFile(new File(filename2));
    ArrayList<String> plan2 = gson.fromJson(data2, listType);
    if (plan2 != null && plan2.size() > 0)
      planList = plan2;
  }

  public String readLocalStorageJsonFile(File f) {

    try {
      BufferedReader reader = new BufferedReader(new FileReader(f));

      StringBuilder sb = new StringBuilder();
      String line;
      while ((line = reader.readLine()) != null) {
        sb.append(line);
      }
      reader.close();
      String jsonString = sb.toString();
      return jsonString;
    } catch (Exception e) {
      Toast.makeText(getBaseContext(), e.getLocalizedMessage(), Toast.LENGTH_SHORT).show();
    }
    return null;
  }

  public void addDynamicSubMenu() {

    final int DYNAMIC_GROUP_ID = 300;
    Menu menu = navigationView.getMenu();
    SubMenu subMenu = menu.addSubMenu(DYNAMIC_GROUP_ID, Menu.NONE, Menu.NONE,
        "FunTouch • Project Overview(13D)");
    List<String> events = Arrays.asList("13D ~ 130H ~ 7800m", "12-15 Dec(4D) ✓", "Dec 16 ×",
        "17-21 Dec(5D) ×", "22-24 Dec(3D) ×");
    for (int i = 0; i < events.size(); i++) {
      String title = events.get(i);

      int itemId = 300 + i;
      subMenu.add(DYNAMIC_GROUP_ID, itemId, i, title).setIcon(R.drawable.ic_android_head);

    }
    MenuItem item = subMenu.findItem(301);
    item.setOnMenuItemClickListener(new MenuItem.OnMenuItemClickListener() {

      @Override
      public boolean onMenuItemClick(MenuItem item) {
        tx_mat.setText("FunTouch • Project Overview\n\t");
        tx_mat.append("13D ~ 7800m");
        tx_mat.append("\n\n\tNothing Here");
        drawerLayout.closeDrawer(GravityCompat.START);
        return true;
      }
    });

  }
}
