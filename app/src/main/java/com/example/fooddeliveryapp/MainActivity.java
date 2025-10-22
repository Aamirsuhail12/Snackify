package com.example.fooddeliveryapp;

import android.content.Intent;
import android.os.Bundle;
import android.view.Menu;
import android.view.MenuInflater;
import android.view.MenuItem;
import android.view.Window;

import androidx.activity.EdgeToEdge;
import androidx.annotation.NonNull;
import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.widget.Toolbar;
import androidx.core.content.ContextCompat;
import androidx.core.view.WindowCompat;
import androidx.core.view.WindowInsetsControllerCompat;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.example.fooddeliveryapp.Adaptors.HomeRecyclerViewAdaptor;
import com.example.fooddeliveryapp.model.Products;
import com.google.firebase.crashlytics.buildtools.reloc.com.google.common.reflect.TypeToken;
import com.google.gson.Gson;

import java.io.InputStream;
import java.io.InputStreamReader;
import java.io.Reader;
import java.lang.reflect.Type;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;

public class MainActivity extends AppCompatActivity {

    Toolbar toolbar;
    ArrayList<Products> list;
    RecyclerView recyclerView;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_main);

        toolbar = findViewById(R.id.toolbar);
        setSupportActionBar(toolbar);

        Window window = getWindow();

        // Disable edge-to-edge mode
        WindowCompat.setDecorFitsSystemWindows(window, true);

        // Set status bar color
        window.setStatusBarColor(ContextCompat.getColor(this, R.color.orange));

        // Force white icons on dark status bar (works on all API 21+)
        WindowInsetsControllerCompat controller = new WindowInsetsControllerCompat(window, window.getDecorView());
        controller.setAppearanceLightStatusBars(false); // false = white icons

//        insertHardCodedProducts();
//        loadProductsFromAssets();
        insertProductsUsingGson();


        recyclerView = findViewById(R.id.recyclerview);
        recyclerView.setLayoutManager(new LinearLayoutManager(this));

        HomeRecyclerViewAdaptor adaptor = new HomeRecyclerViewAdaptor(list, MainActivity.this);
        recyclerView.setAdapter(adaptor);


    }


    //using third party library
    private void insertProductsUsingGson() {

        list = new ArrayList<>();
        try {
            // Step 1: Open JSON file from assets
            InputStream is = getAssets().open("products.json");

            // Step 2: Convert byte stream to character stream
            Reader reader = new InputStreamReader(is, StandardCharsets.UTF_8);

            // Step 3: Define generic type for Gson
            Type listType = new TypeToken<ArrayList<Products>>() {
            }.getType();

            // Step 4: Parse JSON to List<Products>
            list = new Gson().fromJson(reader, listType);

            // Close the stream
            reader.close();
            is.close();

        } catch (Exception e) {
            e.printStackTrace();
            // Optional: show a toast or log error
        }
    }


    /*
    private void loadProductsFromAssets() {
        list = new ArrayList<>();
        try {
            InputStream is = getAssets().open("products.json");//file read in bytes
            int size = is.available();
            byte[] buffer = new byte[size]; // bytes copy in memory
            is.read(buffer);
            is.close();
            String json = new String(buffer, StandardCharsets.UTF_8);//string in memory

            JSONArray jsonArray = new JSONArray(json);
            for (int i = 0; i < jsonArray.length(); i++) {
                JSONObject obj = jsonArray.getJSONObject(i);
                int id = obj.getInt("id");
                String img = obj.getString("img");
                String name = obj.getString("name");
                String desc = obj.getString("description");
                double price = obj.getDouble("price");

                list.add(new Products(id, img, name, desc, price));
            }


        } catch (Exception e) {
            e.printStackTrace();
        }

        // list me data ready hai
    }

     */


//    private void insertHardCodedProducts(){
//        list = new ArrayList<>();
//        list.add(new Products(1,"burger","Burger","Juicy beef patty with fresh lettuce, tomato, and cheese in a soft bun, perfect for a quick meal.",80.0));
//        list.add(new Products(2,"pizza","Pizza","Hot and cheesy pizza topped with fresh vegetables, herbs, and choice of sauce, baked to perfection.",250.0));
//        list.add(new Products(3,"jalebi","Jalebi","Crispy, sweet, spiral-shaped dessert soaked in sugar syrup, perfect for traditional celebrations.",100.0));
//        list.add(new Products(4,"samosa","Samosa","Crunchy triangular pastry filled with spicy potato and peas, served hot as a tasty snack.",10.0));
//        list.add(new Products(5,"icecream","Ice cream","Creamy and smooth ice cream available in multiple flavors, a delightful treat for all ages.",70.0));
//        list.add(new Products(6,"momos","Momos","Soft and juicy steamed or fried dumplings served hot with spicy chili sauce, perfect snack.",120.0));
//        list.add(new Products(7,"rasmalai","Ras Malai","Soft, spongy cheese dumplings soaked in sweet, creamy cardamom-flavored milk, garnished with nuts.",80.0));
//        list.add(new Products(8,"kheer","Kheer","Creamy rice pudding cooked with milk, sugar, and flavored with cardamom, garnished with almonds.",80.0));
//        list.add(new Products(9,"lassi","Lassi","Refreshing traditional yogurt-based drink, lightly sweetened and flavored with cardamom, perfect for hot summer days.",50.0));
//        list.add(new Products(10,"gulabjamun","Gulab Jamun","Soft and spongy deep-fried milk dumplings soaked in fragrant sugar syrup, a classic Indian dessert loved by everyone.",200.0));
//        list.add(new Products(11,"cake","Cake","Soft and moist cake topped with creamy frosting and fresh fruits, perfect for birthdays, parties, or dessert lovers.",300.0));
//        list.add(new Products(12,"dahivada","Dahi Vada","Soft lentil dumplings soaked in creamy yogurt, garnished with spices and coriander, perfect for a refreshing snack.",50.0));
//        list.add(new Products(13,"biryani","Biryani","Aromatic basmati rice cooked with a blend of traditional Indian spices, tender meat pieces, and fried onions for rich flavor.",100.0));
//        list.add(new Products(14,"mangoshake","Mango Shake","A rich and creamy mango shake made with fresh ripe mangoes, chilled milk, and a hint of sugar — perfect for summer refreshment and instant energy boost.",80.0));
//        list.add(new Products(15,"orangeicecream","Orange Ice Cream","Refreshing and creamy orange-flavored ice cream made from real orange juice and zest, delivering a perfect balance of sweetness and tanginess for a delightful dessert experience.",80.0));
//        list.add(new Products(16,"greenicecream","Green Ice Cream","Green ice cream is a creamy, refreshing dessert made with natural flavors like pistachio or matcha, offering a sweet, nutty, and slightly earthy taste.",130.0));
//
//    }


    @Override
    public boolean onCreateOptionsMenu(Menu menu) {

        new MenuInflater(this).inflate(R.menu.home_menu, menu);

        return super.onCreateOptionsMenu(menu);
    }

    @Override
    public boolean onOptionsItemSelected(@NonNull MenuItem item) {

        int id = item.getItemId();

        if (id == R.id.order) {
            Intent i = new Intent(MainActivity.this, OrdersActivity.class);
            startActivity(i);
        }

        return super.onOptionsItemSelected(item);
    }
}