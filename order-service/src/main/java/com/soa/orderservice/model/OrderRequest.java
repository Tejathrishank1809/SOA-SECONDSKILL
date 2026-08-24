package com.soa.orderservice.model;

import java.util.List;

public class OrderRequest {
    private int userId;
    private int restaurantId;
    private List<String> items;

    public OrderRequest() {}
    public int getUserId() { return userId; }
    public void setUserId(int userId) { this.userId = userId; }
    public int getRestaurantId() { return restaurantId; }
    public void setRestaurantId(int restaurantId) { this.restaurantId = restaurantId; }
    public List<String> getItems() { return items; }
    public void setItems(List<String> items) { this.items = items; }
}
