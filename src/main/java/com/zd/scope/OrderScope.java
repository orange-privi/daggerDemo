package com.zd.scope;

import javax.inject.Scope;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;

/**
 * @OrderScope —— 「订单级别」的作用域。
 * 在 OrderComponent（子组件）生命周期内，所有标记 @OrderScope 的实例是单例的。
 *
 * Dagger 要求 Scope 与 Component 一一对应：
 * - CoffeeShopComponent(@ShopScope) 的实例可以被注入到它的子组件中
 * - OrderComponent(@OrderScope) 的实例只在当前订单范围内共享
 */
@Scope
@Retention(RetentionPolicy.RUNTIME)
public @interface OrderScope {
}
