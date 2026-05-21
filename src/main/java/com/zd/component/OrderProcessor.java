package com.zd.component;

import com.zd.model.Order;
import com.zd.scope.OrderScope;
import dagger.BindsInstance;
import javax.inject.Inject;

/**
 * 订单处理器 —— 属于 @OrderScope 作用域，仅在子组件生命周期内存在。
 *
 * 每个订单有独立的处理流程，@OrderScope 保证同一订单内的依赖是共享的。
 */
@OrderScope
public class OrderProcessor {

    private final Order order; // 通过 @BindsInstance 传入的订单

    @Inject
    public OrderProcessor(Order order) {
        this.order = order;
    }

    public String process() {
        StringBuilder sb = new StringBuilder();
        sb.append("\n----- 📋 订单处理 -----\n");
        sb.append("订单号: ").append(order.getOrderId()).append("\n");
        sb.append("咖啡类型: ").append(order.getCoffeeType()).append("\n");
        sb.append("杯型: ").append(order.getSize()).append("\n");
        sb.append("额外配料: ").append(order.getExtras()).append("\n");
        sb.append("当前状态: ").append(order.getStatus()).append("\n");
        sb.append("------------------------\n");
        return sb.toString();
    }
}
