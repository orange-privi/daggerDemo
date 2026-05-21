package com.zd.service;

import com.zd.scope.ShopScope;
import javax.inject.Inject;

/**
 * 【概念3：@Module + @Provides 提供实例】
 *
 * 电加热器 —— Heater 接口的具体实现。
 *
 * 注意：这里没有用 @Inject 构造器（假设这是第三方库的类，我们无法修改源码），
 * 而是通过 Dagger 的 @Module + @Provides 方式来提供实例。
 * 这是处理无法修改源码的类时的标准做法。
 *
 * @ShopScope 表示在同一个 Component 生命周期内，这个实例是单例的。
 * 你每次注入 Heater 时，拿到的都是同一个 ElectricHeater 实例。
 */
@ShopScope
public class ElectricHeater implements Heater {

    private boolean heating;

    /**
     * 注意：构造器没有 @Inject —— 因为我们在 Module 中用 @Provides 来提供它。
     * 这模拟了「第三方库的类，不能加 @Inject」的场景。
     */
    public ElectricHeater() {
        this.heating = false;
    }

    @Override
    public void on() {
        this.heating = true;
        System.out.println("  ⚡ 电加热器已开启...");
    }

    @Override
    public void off() {
        this.heating = false;
        System.out.println("  ⚡ 电加热器已关闭");
    }

    @Override
    public boolean isHot() {
        return heating;
    }
}
