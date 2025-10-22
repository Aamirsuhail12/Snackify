package com.example.fooddeliveryapp.Adaptors;

import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import com.bumptech.glide.Glide;
import com.example.fooddeliveryapp.ProductDetailActivity;
import com.example.fooddeliveryapp.R;
import com.example.fooddeliveryapp.model.Products;

import java.util.ArrayList;

public class HomeRecyclerViewAdaptor extends RecyclerView.Adapter<HomeRecyclerViewAdaptor.ViewHolder> {

    static ArrayList<Products> list;
    static Context context;
    public HomeRecyclerViewAdaptor(ArrayList<Products> list, Context context){

        this.list=list;
        this.context=context;
    }
    @NonNull
    @Override
    public ViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {

        View view = LayoutInflater.from(context).inflate(R.layout.home_elements,parent,false);


        return new ViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull ViewHolder holder, int position) {


        int id = context.getResources().getIdentifier(list.get(position).getImg(), "drawable", context.getPackageName());
        Glide.with(context)
                .load(id)
//                .placeholder(R.drawable.loading) // placeholder while loading
                .error(R.drawable.ic_launcher_background) // fallback if image not found
                .into(holder.img);


//        String img = list.get(position).getImg();
//        int imgResult = context.getResources().getIdentifier(img,"drawable",context.getPackageName());
//
//        if(imgResult != 0){
//            holder.img.setImageResource(imgResult);
//        }

        String des = list.get(position).getDescription();
        String resultDes = des.length() >= 130 ? des.substring(0,129)+"..." : des;

        holder.name.setText(list.get(position).getName());
        holder.price.setText(String.valueOf(list.get(position).getPrice()));
        holder.description.setText(resultDes);

        if(position != RecyclerView.NO_POSITION){

            holder.itemView.setOnClickListener(new View.OnClickListener() {


                @Override
                public void onClick(View v) {
                    int pos = holder.getBindingAdapterPosition();
                    if (pos == RecyclerView.NO_POSITION) return;

                    Intent i = new Intent(context, ProductDetailActivity.class);
                    Bundle bundle = new Bundle();
                    bundle.putString("img",list.get(pos).getImg());
                    bundle.putString("name",list.get(pos).getName());
                    bundle.putDouble("price",list.get(pos).getPrice());
                    bundle.putString("description",list.get(pos).getDescription());
                    i.putExtras(bundle);
                    context.startActivity(i);
                }
            });
        }

    }

    @Override
    public int getItemCount() {
        return list.size();
    }

    public static class ViewHolder extends RecyclerView.ViewHolder{
        ImageView img;
        TextView name,price,description;
        public ViewHolder(@NonNull View itemView) {
            super(itemView);

            img = itemView.findViewById(R.id.img);
            name = itemView.findViewById(R.id.name);
            price = itemView.findViewById(R.id.price);
            description = itemView.findViewById(R.id.description);

        }
    }
}
