package com.example.fooddeliveryapp.Adaptors;

import android.app.AlertDialog;
import android.app.Dialog;
import android.content.Context;
import android.content.DialogInterface;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import android.widget.Toast;

import androidx.annotation.NonNull;
import androidx.appcompat.widget.AppCompatButton;
import androidx.recyclerview.widget.RecyclerView;

import com.bumptech.glide.Glide;
import com.example.fooddeliveryapp.DBHelper;
import com.example.fooddeliveryapp.OrdersActivity;
import com.example.fooddeliveryapp.R;
import com.example.fooddeliveryapp.model.Orders;

import java.util.ArrayList;

public class OrderRecyclerViewAdaptor extends RecyclerView.Adapter<OrderRecyclerViewAdaptor.ViewHolder> {

    Integer quantity = 1;
    ArrayList<Orders> list;
    Context context;

    public OrderRecyclerViewAdaptor(ArrayList<Orders> list, Context context) {
        this.list = list;
        this.context = context;
    }

    @NonNull
    @Override
    public ViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(context).inflate(R.layout.order_elements, parent, false);

        return new ViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull ViewHolder holder, int position) {

        Glide.with(context)
                .load(context.getResources().getIdentifier(list.get(position).getImg(), "drawable", context.getPackageName()))
                .into(holder.img);

        holder.name.setText(list.get(position).getName());
        holder.price.setText(String.valueOf(list.get(position).getPrice()));
        holder.orderno.setText(String.valueOf(list.get(position).getId()));
        holder.username.setText(list.get(position).getUsername());
        holder.phone.setText(list.get(position).getPhone());
        holder.quantity.setText(String.valueOf(list.get(position).getCount()));
        DBHelper db = DBHelper.getInstance(context);


        holder.itemView.setOnLongClickListener(new View.OnLongClickListener() {
            @Override
            public boolean onLongClick(View v) {

                AlertDialog.Builder builder = new AlertDialog.Builder(context);

                builder.setMessage("Are you sure you want to delete this order?");
                builder.setTitle("Delete Order");
                builder.setIcon(R.drawable.deleteicon);

                builder.setPositiveButton("Yes", new DialogInterface.OnClickListener() {
                    @Override
                    public void onClick(DialogInterface dialog, int which) {

                        int pos = holder.getBindingAdapterPosition();
                        if (pos == RecyclerView.NO_POSITION) return;


                        new Thread(new Runnable() {
                            @Override
                            public void run() {
                                try {

                                    db.orderDao().deleteOrderById(list.get(pos).getId());
                                    ((OrdersActivity) context).runOnUiThread(new Runnable() {
                                        @Override
                                        public void run() {
                                            list.remove(pos);
                                            notifyItemRemoved(pos);
                                            Toast.makeText(context, "Delete order successfully...", Toast.LENGTH_LONG).show();

                                            ((OrdersActivity) context).checkEmpty();
                                        }
                                    });

                                } catch (Exception e) {
                                    throw new RuntimeException(e);
                                }
                            }
                        }).start();


                    }
                });

                builder.setNegativeButton("No", new DialogInterface.OnClickListener() {
                    @Override
                    public void onClick(DialogInterface dialog, int which) {
                        dialog.dismiss();
                    }
                });

                AlertDialog dialog = builder.create();
                dialog.show();

                return true;
            }
        });

        holder.itemView.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Dialog dialog = new Dialog(context);
                dialog.setContentView(R.layout.editorder);

                // set width and height
                dialog.getWindow().setLayout(
                        (int) (context.getResources().getDisplayMetrics().widthPixels * 0.95),
                        (int) (context.getResources().getDisplayMetrics().heightPixels * 0.80)
                );
                dialog.show();

                ImageView dimg = dialog.findViewById(R.id.img);
                TextView dname = dialog.findViewById(R.id.name);
                TextView dprice = dialog.findViewById(R.id.price);
                TextView dcount = dialog.findViewById(R.id.count);
                TextView dusername = dialog.findViewById(R.id.username);
                TextView dphone = dialog.findViewById(R.id.phone);
                ImageView dminus = dialog.findViewById(R.id.minus);
                ImageView dplus = dialog.findViewById(R.id.plus);
                AppCompatButton cancel = dialog.findViewById(R.id.cancel);
                AppCompatButton edit = dialog.findViewById(R.id.edit);

                int pos = holder.getBindingAdapterPosition();
                if (pos == RecyclerView.NO_POSITION) return;

                Glide.with(context)
                        .load(context.getResources().getIdentifier(list.get(pos).getImg(), "drawable", context.getPackageName()))
                        .into(dimg);

                dname.setText(list.get(pos).getName());
                dprice.setText(String.valueOf(list.get(pos).getPrice()));
                quantity = list.get(pos).getCount();
                dcount.setText(String.valueOf(quantity));
                dusername.setText(list.get(pos).getUsername());
                dphone.setText(list.get(pos).getPhone());


                dminus.setOnClickListener(new View.OnClickListener() {
                    @Override
                    public void onClick(View v) {
                        if (quantity > 1) {
                            quantity--;
                            dcount.setText(String.valueOf(quantity));
                        }
                    }
                });

                dplus.setOnClickListener(new View.OnClickListener() {
                    @Override
                    public void onClick(View v) {
                        quantity++;
                        dcount.setText(String.valueOf(quantity));
                    }
                });

                cancel.setOnClickListener(new View.OnClickListener() {
                    @Override
                    public void onClick(View v) {
                        dialog.dismiss();
                    }
                });

                edit.setOnClickListener(new View.OnClickListener() {
                    @Override
                    public void onClick(View v) {

                        String du = dusername.getText().toString();
                        String dp = dphone.getText().toString();

                        if (du.isEmpty() || dp.isEmpty()) {

                            Toast.makeText(context, "Please fill all details", Toast.LENGTH_LONG).show();
                            return;
                        }
                        
                        if(!dp.matches("[6-9][0-9]{9}")){
                            Toast.makeText(context, "Enter a valid 10-digit phone number", Toast.LENGTH_LONG).show();
                            return;
                        }
                        int pos = holder.getBindingAdapterPosition();
                        if (pos == RecyclerView.NO_POSITION) return;


                        new Thread(new Runnable() {
                            @Override
                            public void run() {
                                DBHelper db = DBHelper.getInstance(context);
                                try {
                                    Orders o = new Orders(list.get(pos).getId(), list.get(pos).getImg(), list.get(pos).getName(), quantity, list.get(pos).getDescription(), du, dp, list.get(pos).getPrice());
                                    db.orderDao().UpdateOrder(o);

                                    ((OrdersActivity) context).runOnUiThread(new Runnable() {
                                        @Override
                                        public void run() {
                                            Toast.makeText(context, "Edit order successfully..", Toast.LENGTH_SHORT).show();
                                            list.set(pos, o);
                                            notifyItemChanged(pos);
                                            dialog.dismiss();
                                        }
                                    });


                                } catch (Exception e) {
                                    throw new RuntimeException(e);
                                }

                            }
                        }).start();
                    }
                });

            }
        });

    }

    @Override
    public int getItemCount() {
        return list.size();
    }

    public static class ViewHolder extends RecyclerView.ViewHolder {

        ImageView img;
        TextView name, price, orderno, username, phone, quantity;

        public ViewHolder(@NonNull View itemView) {
            super(itemView);


            img = itemView.findViewById(R.id.img);
            name = itemView.findViewById(R.id.name);
            price = itemView.findViewById(R.id.price);
            orderno = itemView.findViewById(R.id.orderno);
            username = itemView.findViewById(R.id.username);
            phone = itemView.findViewById(R.id.phone);
            quantity = itemView.findViewById(R.id.quantity);
        }
    }
}
