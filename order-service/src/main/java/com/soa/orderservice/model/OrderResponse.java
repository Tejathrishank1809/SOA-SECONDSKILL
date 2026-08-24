package com.soa.orderservice.model;

import java.util.List;

public class OrderResponse {
    private int orderId;
    private int userId;
    private int restaurantId;
    private List<String> items;
    private String status;

    public OrderResponse(int orderId, int userId, int restaurantId, List<String> items, String status) {
        this.orderId = orderId; this.userId = userId; this.restaurantId = restaurantId;
        this.items = items; this.status = status;
    }
    public int getOrderId() { return orderId; }
    public int getUserId() { return userId; }
    public int getRestaurantId() { return restaurantId; }
    public List<String> getItems() { return items; }
    public String getStatus() { return status; }
}
