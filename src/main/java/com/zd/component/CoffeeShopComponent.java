package com.zd.component;

import com.zd.module.CoffeeBeansModule;
import com.zd.module.CoffeeModule;
import com.zd.module.ExtraModule;
import com.zd.module.IngredientModule;
import com.zd.model.CoffeeBeans;
import com.zd.scope.ShopScope;
import com.zd.service.Barista;
import com.zd.service.CoffeeMaker;
import com.zd.service.Heater;
import com.zd.qualifier.DarkRoast;
import com.zd.qualifier.LightRoast;
import dagger.BindsInstance;
import dagger.Component;

import javax.inject.Named;
import java.util.Map;
import java.util.Set;

/**
 * 【概念13：@Component — Dagger 的核心接头人】
 *
 * @Component 是 Dagger 依赖注入的入口和出口。
 *
 * 它是连接「依赖提供方（Module）」和「依赖消费方（需要注入的类）」的桥梁。
 *
 * 职责：
 * 1. 关联 Modules —— @Component(modules = {...}) 指定哪些 Module 提供依赖
 * 2. 提供入口方法 —— 暴露给外部调用的获取对象的方法
 * 3. 管理作用域 —— @ShopScope 定义了本组件的作用域范围
 *
 * Dagger 在编译时会生成 DaggerCoffeeShopComponent 类（实现本接口），
 * 你可以通过 DaggerCoffeeShopComponent.builder()...build() 来创建实例。
 *
 * ========== 依赖关系一览 ==========
 *
 * CoffeeShopComponent (@ShopScope)
 * ├── CoffeeModule: Heater → ElectricHeater (@Singleton @Provides)
 * │                  Pump   → Thermosiphon  (@Singleton @Binds)
 * ├── CoffeeBeansModule: CoffeeBeans (@LightRoast / @DarkRoast)
 * ├── IngredientModule:   String (@Milk / @Sugar / @Named)
 * ├── ExtraModule:        Set<String> (@IntoSet 多绑定)
 * │                       Map<String, Recipe> (@IntoMap 多绑定)
 * │
 * ├── CoffeeMaker (依赖 Heater + Pump + CoffeeBeans + Water + Grinder)
 * ├── Barista      (演示 Lazy<T> + Provider<T>)
 * │
 * └── OrderComponent (@Subcomponent, @OrderScope)  ← 子组件
 *     └── OrderProcessor (依赖 Order @BindsInstance)
 */
@ShopScope
@Component(modules = {
        CoffeeModule.class,         // Heater + Pump 的提供
        CoffeeBeansModule.class,    // 不同烘焙度咖啡豆
        IngredientModule.class,     // 配料（牛奶、糖）
        ExtraModule.class           // Multibindings（配料Set + 配方Map）
})
public interface CoffeeShopComponent {

    // ==================== 1. 直接暴露对象 ====================
    // 外部可以直接从 Component 获取这些对象，Dagger 自动解析依赖。

    /** 获取咖啡机 —— Dagger 自动注入所有依赖 */
    CoffeeMaker coffeeMaker();

    /** 获取咖啡师 */
    Barista barista();

    /** 获取电加热器（通过接口暴露，符合依赖倒置原则） */
    Heater heater();

    // ==================== 2. Qualifier 区分注入 ====================
    // 同一个类型但不同的"口味"，通过 Qualifier 区分。

    /** 获取浅烘焙咖啡豆 */
    @LightRoast
    CoffeeBeans lightRoastBeans();

    /** 获取深烘焙咖啡豆 */
    @DarkRoast
    CoffeeBeans darkRoastBeans();

    /** 获取全脂牛奶（通过 @Milk Qualifier） */
    @com.zd.qualifier.Milk
    String wholeMilk();

    /** 获取燕麦奶（通过 @Named("oat_milk")） */
    @Named("oat_milk")
    String oatMilk();

    // ==================== 3. Multibindings ====================
    // Dagger 自动收集所有 @IntoSet / @IntoMap 标记的依赖。

    /** 所有可选配料集合（自动聚合 FourModule 中 @IntoSet 的提供） */
    Set<String> availableToppings();

    /** 配方映射表（自动聚合 ExtraModule 中 @IntoMap 的提供） */
    Map<String, com.zd.model.Recipe> recipeMap();

    // ==================== 4. 子组件工厂 ====================
    // 暴露子组件的 Builder，允许按需创建子作用域的组件。

    /** 订单组件的 Builder —— 用于创建订单级别的子组件 */
    OrderComponent.Builder orderComponentBuilder();

    // ==================== 5. 成员注入（Members Injection） ====================
    // 对非 Dagger 管理的对象进行字段注入（如 Main 类中 field injection）。

    void inject(MainInjectTarget target);

    // ==================== Builder ====================

    /**
     * Component 的 Builder —— 支持 @BindsInstance 传递运行时参数。
     * 可以通过 DaggerCoffeeShopComponent.builder()...build() 创建实例。
     */
    @Component.Builder
    interface Builder {
        /**
         * @BindsInstance：绑定商店名称到依赖图。
         * 运行时通过 builder 传入，编译时不需要知道值。
         */
        @BindsInstance
        Builder shopName(String shopName);

        CoffeeShopComponent build();
    }
}
