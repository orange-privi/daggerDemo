package com.zd.component;

import com.zd.model.Order;
import com.zd.scope.OrderScope;
import dagger.BindsInstance;
import dagger.Subcomponent;

/**
 * 【概念11：@Subcomponent — 子组件】
 *
 * @Subcomponent 是 Dagger 中实现"层级依赖"的核心机制。
 *
 * 关键特性：
 * 1. 子组件可以访问父组件的所有依赖（继承依赖图）
 * 2. 子组件有独立的作用域（@OrderScope），父组件不能访问子组件的依赖
 * 3. 子组件的生命周期比父组件短（订单完成 → 子组件销毁 → 实例释放）
 *
 * 典型场景：
 * - 父组件 = 应用级别（AppComponent @Singleton）
 * - 子组件 = 请求/会话级别（RequestComponent @RequestScope）
 *
 * 这里：CoffeeShopComponent（店铺级别）→ OrderComponent（订单级别）
 *
 * 【关键：@Subcomponent.Builder】
 * 子组件的 Builder 用于传递运行时参数（如订单ID），这些参数在编译时未知。
 * @BindsInstance 将运行时参数绑定到依赖图中，
 * 使得子组件内的类可以通过 @Inject 获取这些参数。
 */
@Subcomponent
@OrderScope
public interface OrderComponent {

    /**
     * 子组件也可以提供注入方法（虽然通常由父组件代理）
     */
    // void inject(SomeClass obj);

    /**
     * 【概念12：@Subcomponent.Builder + @BindsInstance】
     *
     * Builder 模式允许向子组件传递运行时参数。
     * @BindsInstance 告诉 Dagger："把这个参数加入依赖图，让子组件内的类可以注入它"。
     *
     * 使用流程：
     * 1. 父组件暴露一个返回 OrderComponent.Builder 的方法
     * 2. 调用 builder.order(...).build() 创建子组件实例
     * 3. 根据此订单创建的所有对象都在 @OrderScope 内共享
     */
    @Subcomponent.Builder
    interface Builder {
        /**
         * @BindsInstance：将运行时创建的 Order 对象绑定到子组件的依赖图中。
         * 之后所有 @OrderScope 的类都可以注入这个 Order。
         */
        @BindsInstance
        Builder order(Order order);

        OrderComponent build();
    }

    /**
     * 订单处理器 —— 子组件可以提供子作用域内的专用服务
     */
    OrderProcessor processor();
}
