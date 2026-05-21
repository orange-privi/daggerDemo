package com.zd.model;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/**
 * 订单模型：记录一次咖啡订单
 */
public class Order {

    private final String orderId;
    private final String coffeeType;
    private final String size;
    private final List<String> extras; // 额外配料
    private OrderStatus status;

    public enum OrderStatus {
        PENDING,     // 待制作
        BREWING,     // 制作中
        COMPLETED,    // 已完成
        CANCELLED    // 已取消
    }

    public Order(String orderId, String coffeeType, String size) {
        this.orderId = orderId;
        this.coffeeType = coffeeType;
        this.size = size;
        this.extras = new ArrayList<>();
        this.status = OrderStatus.PENDING;
    }

    public void addExtra(String extra) {
        extras.add(extra);
    }

    public void setStatus(OrderStatus status) {
        this.status = status;
    }

    public String getOrderId() { return orderId; }
    public String getCoffeeType() { return coffeeType; }
    public String getSize() { return size; }
    public List<String> getExtras() { return Collections.unmodifiableList(extras); }
    public OrderStatus getStatus() { return status; }

    @Override
    public String toString() {
        return "Order{订单号='" + orderId + "', 咖啡='" + coffeeType +
               "', 杯型='" + size + "', 加料=" + extras +
               ", 状态=" + status + "}";
    }
}
