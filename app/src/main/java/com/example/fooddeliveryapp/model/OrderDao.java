package com.example.fooddeliveryapp.model;

import androidx.room.Dao;
import androidx.room.Delete;
import androidx.room.Insert;
import androidx.room.Query;
import androidx.room.Update;

import java.util.List;

@Dao
public interface OrderDao {

    @Query("SELECT * FROM ORDERS")
    List<Orders> getOrders();

    @Query("SELECT * FROM ORDERS WHERE id = :id")
    Orders getOrderByid(int id);

    @Insert
    void insertAll(List<Orders> list);
    @Insert
    void AddOrder(Orders orders);

    @Delete
    void deleteOrder(Orders orders);

    @Query("DELETE FROM ORDERS WHERE id = :id")
    void deleteOrderById(int id);

    @Query("DELETE FROM ORDERS")
    void clearOrders();

    @Update
    void UpdateOrder(Orders orders);

}
