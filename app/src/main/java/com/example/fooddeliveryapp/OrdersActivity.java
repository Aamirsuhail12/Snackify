
package com.example.fooddeliveryapp;

import android.os.Bundle;
import android.view.View;
import android.view.Window;
import android.widget.ImageView;
import android.widget.TextView;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.widget.Toolbar;
import androidx.core.content.ContextCompat;
import androidx.core.view.WindowCompat;
import androidx.core.view.WindowInsetsControllerCompat;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.example.fooddeliveryapp.Adaptors.OrderRecyclerViewAdaptor;
import com.example.fooddeliveryapp.model.Orders;

import java.util.ArrayList;

public class OrdersActivity extends AppCompatActivity {

    Toolbar toolbar;
    ImageView img;
    TextView empty;
    ArrayList<Orders> list;
    RecyclerView recyclerView;
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
                setContentView(R.layout.activity_orders);


        toolbar = findViewById(R.id.toolbar);
        setSupportActionBar(toolbar);

        getSupportActionBar().setTitle("Orders");

        Window window = getWindow();

        // Disable edge-to-edge mode
        WindowCompat.setDecorFitsSystemWindows(window, true);

        // Set status bar color
        window.setStatusBarColor(ContextCompat.getColor(this, R.color.orange));

        // Force white icons on dark status bar (works on all API 21+)
        WindowInsetsControllerCompat controller = new WindowInsetsControllerCompat(window, window.getDecorView());
        controller.setAppearanceLightStatusBars(false); // false = white icons

        DBHelper db = DBHelper.getInstance(this);
        recyclerView = findViewById(R.id.recyclerview);
        recyclerView.setLayoutManager(new LinearLayoutManager(this));

        img = findViewById(R.id.img);
        empty = findViewById(R.id.empty);

        new Thread(new Runnable() {
            @Override
            public void run() {

                try {
                    list =(ArrayList<Orders>)db.orderDao().getOrders();

                    runOnUiThread(new Runnable() {
                        @Override
                        public void run() {
                            OrderRecyclerViewAdaptor adaptor = new OrderRecyclerViewAdaptor(list,OrdersActivity.this);
                            recyclerView.setAdapter(adaptor);
                            checkEmpty();
                        }
                    });
                } catch (Exception e) {
                    throw new RuntimeException(e);
                }

            }
        }).start();

    }

    public void checkEmpty(){
        if(list.isEmpty()){
            img.setVisibility(View.VISIBLE);
            recyclerView.setVisibility(View.GONE);
            empty.setVisibility(View.VISIBLE);
        }else{
            img.setVisibility(View.GONE);
            recyclerView.setVisibility(View.VISIBLE);
            empty.setVisibility(View.GONE);
        }
    }

//    @Override
//    public boolean onCreateOptionsMenu(Menu menu) {
//
//        new MenuInflater(this).inflate(R.menu.order_menu,menu);
//
//        return super.onCreateOptionsMenu(menu);
//    }
//
//    @Override
//    public boolean onOptionsItemSelected(@NonNull MenuItem item) {
//
//        int id = item.getItemId();
//
//        if(id == R.id.home){
//           Intent  i = new Intent(OrdersActivity.this,MainActivity.class);
//           startActivity(i);
//        }
//
//        return super.onOptionsItemSelected(item);
//    }
}