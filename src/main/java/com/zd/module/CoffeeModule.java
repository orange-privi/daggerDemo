package com.zd.module;

import com.zd.scope.ShopScope;
import com.zd.service.ElectricHeater;
import com.zd.service.Heater;
import com.zd.service.Pump;
import com.zd.service.Thermosiphon;
import dagger.Module;
import dagger.Provides;
import dagger.Binds;

/**
 * 【概念8：@Module — 依赖提供工厂】
 *
 * @Module 是 Dagger 中"对象工厂"的集合。
 * 当一个类无法用 @Inject 标注构造器时（比如第三方库、接口），
 * 就需要用 @Module 来告诉 Dagger "如何创建这个对象"。
 *
 * @Module 中有两种提供依赖的方式：
 * 1. @Provides —— 用于需要自定义创建逻辑的场景
 * 2. @Binds   —— 用于简单的接口 → 实现绑定（更简洁，推荐优先使用）
 */
@Module
public abstract class CoffeeModule {

    /**
     * @Provides 方式：提供 ElectricHeater 实例
     *
     * 适用场景：创建逻辑复杂、需要初始化配置、或者返回的是第三方类的实例。
     * 这里演示 @Provides 的基本用法 —— 提供 Heater 接口的实现。
     *
     * @ShopScope 保证 Component 生命周期内只有一个 Heater 实例。
     * 注意：Module 中的 @Provides 方法与 Component 必须在同一作用域，
     * 否则 Dagger 编译时会报错。
     */
    @Provides
    @ShopScope
    static Heater provideHeater() {
        System.out.println("  [Module] @Provides 创建 ElectricHeater 实例");
        ElectricHeater heater = new ElectricHeater();
        // 这里可以加入复杂的初始化逻辑
        return heater;
    }

    /**
     * @Binds 方式：将 Pump 接口绑定到 Thermosiphon 实现
     *
     * @Binds 比 @Provides 更简洁，用于"接口 = 实现"的绑定。
     * 规则：
     * - 方法必须是 abstract 的（Module 也必须声明为 abstract）
     * - 只有一个参数，即实现类
     * - 返回类型是接口类型
     *
     * Dagger 在编译时会生成类似这样的代码：
     *   if (requestedType == Pump.class) return new Thermosiphon(heater);
     */
    @Binds
    @ShopScope
    abstract Pump bindPump(Thermosiphon thermosiphon);
}
