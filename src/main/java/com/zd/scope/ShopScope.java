package com.zd.scope;

import javax.inject.Scope;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;

/**
 * 【概念7：自定义 @Scope 作用域】
 *
 * Dagger 自带 @Singleton，但你也可以定义自己的作用域。
 * 作用域决定了对象在 Component 生命周期内的实例化策略。
 *
 * @ShopScope —— 「店铺级别」的作用域。
 * 在 CoffeeShopComponent 生命周期内，
 * 所有标记 @ShopScope 的对象都是单例的（只会创建一次）。
 *
 * 层级关系：@ShopScope > @OrderScope
 * ShopScope 生命周期最长（和整个 Component 一样长），
 * OrderScope 生命周期较短（和子 Component 一样长）。
 */
@Scope
@Retention(RetentionPolicy.RUNTIME)
public @interface ShopScope {
}
