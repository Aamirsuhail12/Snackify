package com.example.fooddeliveryapp;

import android.content.Intent;
import android.os.Bundle;
import android.util.Log;
import android.view.View;
import android.view.Window;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.TextView;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.widget.AppCompatButton;
import androidx.appcompat.widget.Toolbar;
import androidx.core.content.ContextCompat;
import androidx.core.view.WindowCompat;
import androidx.core.view.WindowInsetsControllerCompat;

import com.bumptech.glide.Glide;
import com.example.fooddeliveryapp.model.Orders;

import java.util.ArrayList;
import java.util.Locale;

public class ProductDetailActivity extends AppCompatActivity {

    Toolbar toolbar;
    ImageView img, minus, plus;
    TextView name, description, price, count;
    AppCompatButton btn;
    EditText username, phone;
    private Integer c = 1;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_product_detail);


        toolbar = findViewById(R.id.toolbar);
        setSupportActionBar(toolbar);

        getSupportActionBar().setTitle("Order Place");


        Window window = getWindow();

        // Disable edge-to-edge mode
        WindowCompat.setDecorFitsSystemWindows(window, true);

        // Set status bar color
        window.setStatusBarColor(ContextCompat.getColor(this, R.color.orange));

        // Force white icons on dark status bar (works on all API 21+)
        WindowInsetsControllerCompat controller = new WindowInsetsControllerCompat(window, window.getDecorView());
        controller.setAppearanceLightStatusBars(false); // false = white icons

        img = findViewById(R.id.img);
        name = findViewById(R.id.name);
        description = findViewById(R.id.description);
        price = findViewById(R.id.price);
        minus = findViewById(R.id.minus);
        plus = findViewById(R.id.plus);
        count = findViewById(R.id.count);
        btn = findViewById(R.id.btn);
        username = findViewById(R.id.username);
        phone = findViewById(R.id.phone);

        plus.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                c++;
                count.setText(String.valueOf(c));
            }
        });

        minus.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                if (c > 1) {
                    c--;
                    count.setText(String.valueOf(c));
                }
            }
        });


        Bundle bundle = getIntent().getExtras();
        String img_o = bundle.getString("img");
        String name_o = bundle.getString("name");
        String description_o = bundle.getString("description");
        String price_o = String.valueOf(bundle.getDouble("price"));
        Glide.with(this)
                .load(this.getResources().getIdentifier(img_o, "drawable", this.getPackageName()))
                .into(img);

        name.setText(name_o);
        description.setText(description_o);
        price.setText(price_o);


        DBHelper dbHelper = DBHelper.getInstance(this);

        btn.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {

                String un = username.getText().toString();
                String p = phone.getText().toString();
                if (img_o.isEmpty() || name_o.isEmpty() || description_o.isEmpty() || un.isEmpty() || p.isEmpty() || price_o.isEmpty()) {

                    Toast.makeText(ProductDetailActivity.this, "Please fill all details", Toast.LENGTH_SHORT).show();
                }else if(!p.matches("[6-9][0-9]{9}")){
                    Toast.makeText(ProductDetailActivity.this, "Enter a valid 10-digit phone number", Toast.LENGTH_SHORT).show();
                }else {
                    Orders o = new Orders
                            (img_o,name_o,c,description_o,un,p,Double.parseDouble(price_o));

                    new Thread(new Runnable() {
                        @Override
                        public void run() {

                            dbHelper.orderDao().AddOrder(o);
                            runOnUiThread(new Runnable() {
                                @Override
                                public void run() {
                                    Toast.makeText(ProductDetailActivity.this, "Order placed successfully...", Toast.LENGTH_SHORT).show();
                                    username.setText("");
                                    phone.setText("");
                                    count.setText("1");
                                    c=1;

                                    Intent i = new Intent(ProductDetailActivity.this,OrdersActivity.class);
                                    startActivity(i);
                                    finish();
                                }
                            });
                        }
                    }).start();
                }

            }
        });

    }
}