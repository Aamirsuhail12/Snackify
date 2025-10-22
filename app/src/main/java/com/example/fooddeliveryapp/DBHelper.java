package com.example.fooddeliveryapp;

import android.content.Context;

import androidx.annotation.NonNull;
import androidx.room.Database;
import androidx.room.Room;
import androidx.room.RoomDatabase;
import androidx.room.migration.Migration;
import androidx.sqlite.db.SupportSQLiteDatabase;

import com.example.fooddeliveryapp.model.OrderDao;
import com.example.fooddeliveryapp.model.Orders;

@Database(entities = {Orders.class}, version = 14, exportSchema = false)
public abstract class DBHelper extends RoomDatabase {

    private static final String DB_NAME = "FoodDeliveryDB";
    private static  DBHelper INSTANCE;

    public static  DBHelper getInstance(Context context) {
        if (INSTANCE == null) {
            INSTANCE = Room.databaseBuilder(context, DBHelper.class, DB_NAME)
                    .addMigrations(new Migration(13,14) {
                        @Override
                        public void migrate(@NonNull SupportSQLiteDatabase supportSQLiteDatabase) {

                        }
                    })
                    .build();
        }
        return INSTANCE;
    }
    public abstract OrderDao orderDao();

}
