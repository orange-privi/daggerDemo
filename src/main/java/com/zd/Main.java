package com.zd;

import com.zd.component.CoffeeShopComponent;
import com.zd.component.DaggerCoffeeShopComponent;
import com.zd.component.MainInjectTarget;
import com.zd.component.OrderComponent;
import com.zd.model.CoffeeBeans;
import com.zd.model.Order;
import com.zd.service.Barista;
import com.zd.service.CoffeeMaker;
import com.zd.service.Heater;

import java.util.Map;
import java.util.Set;

/**
 * ============================================================
 *  Dagger 2 学习项目 —— 主入口
 * ============================================================
 *
 * 以「咖啡店」为场景，覆盖 Dagger 2 的以下核心概念：
 *
 *   概念1:  @Inject 构造器注入          →  model 层的 CoffeeBeans、Water
 *   概念2:  面向接口编程 + @Binds        →  service 层的 Heater/Pump 接口
 *   概念3:  @Module + @Provides         →  module 层的 CoffeeModule
 *   概念4:  依赖链自动解析              →  CoffeeMaker 自动获取所有依赖
 *   概念5:  Lazy<T> / Provider<T>      →  Barista 中的延迟注入
 *   概念6:  @Qualifier 自定义限定符      →  qualifier 层的 @Milk、@Sugar
 *   概念7:  自定义 @Scope               →  scope 层的 @ShopScope、@OrderScope
 *   概念8:  @Binds vs @Provides        →  CoffeeModule 中的两种方式
 *   概念9:  @Qualifier 在 Module 中使用  →  CoffeeBeansModule
 *   概念10: Multibindings (@IntoSet/@IntoMap) →  ExtraModule
 *   概念11: @Subcomponent               →  OrderComponent
 *   概念12: @BindsInstance 运行时参数    →  OrderComponent.Builder
 *   概念13: @Component 核心桥梁          →  CoffeeShopComponent
 *   概念14: 成员注入 (Field Injection)  →  MainInjectTarget
 *
 * ============================================================
 */
public class Main {

    public static void main(String[] args) {
        System.out.println("\n╔══════════════════════════════════════════════╗");
        System.out.println("║       ☕ Dagger 2 咖啡店学习项目 ☕           ║");
        System.out.println("╚══════════════════════════════════════════════╝\n");

        // ================================================================
        // 步骤0：创建 Dagger Component 实例
        // ================================================================
        // DaggerCoffeeShopComponent 是 Dagger 编译器自动生成的类，
        // 命名规则：Dagger + {Component接口名}
        // 你可以通过 Builder 传递运行时参数。
        //
        // 当你调用 builder()...build() 时：
        // 1. Dagger 验证所有依赖是否都能被满足
        // 2. 构建完整的依赖图（Dependency Graph）
        // 3. @Singleton/@ShopScope 的对象会被创建并缓存
        System.out.println(">>> 步骤0：创建 CoffeeShopComponent（依赖图构建）");
        CoffeeShopComponent component = DaggerCoffeeShopComponent.builder()
                .shopName("Zoe's Coffee Lab")
                .build();
        System.out.println("✅ Component 创建成功！依赖图已构建\n");

        // ================================================================
        // 概念1-4 演示：构造器注入 + 接口绑定 + 依赖链自动解析
        // ================================================================
        System.out.println("========================================");
        System.out.println(">>> 概念1-4：@Inject构造器 + @Module绑定 + 依赖链解析");
        System.out.println("========================================");

        // 通过 Component 获取 CoffeeMaker —— Dagger 自动创建并注入所有依赖：
        // CoffeeMaker → Heater(@Module @Provides) → ElectricHeater
        // CoffeeMaker → Pump(@Module @Binds)     → Thermosiphon(Heater)
        // CoffeeMaker → CoffeeBeans(@Inject构造器)
        // CoffeeMaker → Water(@Inject构造器)
        // CoffeeMaker → Grinder(普通构造器, Dagger自动创建)
        CoffeeMaker coffeeMaker = component.coffeeMaker();
        String brewResult = coffeeMaker.brew();
        System.out.println("结果: " + brewResult);
        System.out.println("✅ 依赖链解析成功！\n");

        // ================================================================
        // 概念5 演示：Lazy<T> 和 Provider<T>
        // ================================================================
        System.out.println("========================================");
        System.out.println(">>> 概念5：Lazy<T> vs Provider<T>");
        System.out.println("========================================");

        Barista barista = component.barista();
        System.out.println("咖啡师: " + barista.getName());

        // Lazy —— 延迟初始化
        String lazyResult = barista.verifyLazyBehaviour();
        System.out.println("  " + lazyResult + "  ← Lazy 单例行为");

        // Provider —— 每次新建
        String providerResult = barista.verifyProviderBehaviour();
        System.out.println("  " + providerResult + "  ← Provider 多例行为");
        System.out.println("✅ Lazy/Provider 验证完成！\n");

        // ================================================================
        // 概念6+9 演示：@Qualifier 区分同类型的多个实例
        // ================================================================
        System.out.println("========================================");
        System.out.println(">>> 概念6+9：@Qualifier 区分同类型多实例");
        System.out.println("========================================");

        // 同样都是 CoffeeBeans 类型，但通过 @LightRoast / @DarkRoast 区分
        CoffeeBeans light = component.lightRoastBeans();
        CoffeeBeans dark = component.darkRoastBeans();
        System.out.println("  @LightRoast → " + light);
        System.out.println("  @DarkRoast  → " + dark);

        // 同样都是 String 类型，但通过 @Milk / @Named 区分
        String milk = component.wholeMilk();        // 通过自定义 @Milk Qualifier
        String oatMilk = component.oatMilk();        // 通过 @Named("oat_milk")
        System.out.println("  @Milk          → " + milk);
        System.out.println("  @Named(oat_milk)→ " + oatMilk);
        System.out.println("✅ Qualifier 区分成功！\n");

        // ================================================================
        // 概念10 演示：Multibindings (@IntoSet + @IntoMap)
        // ================================================================
        System.out.println("========================================");
        System.out.println(">>> 概念10：Multibindings 多绑定");
        System.out.println("========================================");

        // Dagger 自动将 @IntoSet 标记的依赖收集到一个 Set 中
        Set<String> toppings = component.availableToppings();
        System.out.println("  可用配料 (" + toppings.size() + " 种):");
        toppings.forEach(t -> System.out.println("    - " + t));

        // Dagger 自动将 @IntoMap 标记的依赖收集到一个 Map 中
        Map<String, com.zd.model.Recipe> recipeMap = component.recipeMap();
        System.out.println("\n  可用配方 (" + recipeMap.size() + " 种):");
        recipeMap.forEach((name, recipe) -> {
            System.out.println("    [" + name + "] 水温: " + recipe.getWaterTemperature()
                    + "°C, 萃取: " + recipe.getBrewTimeSeconds() + "秒");
        });
        System.out.println("✅ Multibindings 验证完成！\n");

        // ================================================================
        // 概念11-12 演示：@Subcomponent + @BindsInstance
        // ================================================================
        System.out.println("========================================");
        System.out.println(">>> 概念11-12：@Subcomponent + @BindsInstance");
        System.out.println("========================================");

        // 创建订单（运行时数据）
        Order order1 = new Order("ORD-001", "拿铁", "大杯");
        order1.addExtra("燕麦奶");
        order1.addExtra("香草糖浆");

        // 通过子组件 Builder 创建 @OrderScope 的子组件
        // @BindsInstance 将 order1 绑定到子组件的依赖图中
        OrderComponent orderComponent = component.orderComponentBuilder()
                .order(order1)
                .build();

        // 子组件中获取订单处理器并处理订单
        String orderResult = orderComponent.processor().process();
        System.out.println(orderResult);

        // 第二个订单 —— 每个订单有独立的 OrderComponent 和 OrderProcessor
        Order order2 = new Order("ORD-002", "美式", "中杯");
        OrderComponent orderComponent2 = component.orderComponentBuilder()
                .order(order2)
                .build();
        System.out.println(orderComponent2.processor().process());

        // Barista 使用子组件的订单做咖啡
        String coffee1 = barista.makeCoffee(order1);
        System.out.println("  " + coffee1);
        System.out.println("✅ 子组件 + @BindsInstance 验证完成！\n");

        // ================================================================
        // 概念14 演示：成员注入 (Field Injection)
        // ================================================================
        System.out.println("========================================");
        System.out.println(">>> 概念14：成员注入 (Field Injection)");
        System.out.println("========================================");

        MainInjectTarget target = new MainInjectTarget();
        // 调用 inject 后，@Inject 标注的字段会被自动赋值
        component.inject(target);
        target.verify();
        System.out.println("✅ 成员注入验证完成！\n");

        // ================================================================
        // 总结
        // ================================================================
        System.out.println("╔══════════════════════════════════════════════╗");
        System.out.println("║  🎉 Dagger 2 核心概念全部演示完毕！          ║");
        System.out.println("║                                              ║");
        System.out.println("║  学习路径总结：                               ║");
        System.out.println("║  ① @Inject构造器 → Dagger自动创建对象        ║");
        System.out.println("║  ② @Module+@Provides → 创建第三方类实例      ║");
        System.out.println("║  ③ @Binds → 接口绑定实现类                   ║");
        System.out.println("║  ④ @Singleton/@Scope → 控制对象生命周期       ║");
        System.out.println("║  ⑤ Lazy<T>/Provider<T> → 延迟/多例注入       ║");
        System.out.println("║  ⑥ @Qualifier/@Named → 区分同类型多实例      ║");
        System.out.println("║  ⑦ @Subcomponent → 层级依赖管理              ║");
        System.out.println("║  ⑧ @BindsInstance → 运行时参数绑定           ║");
        System.out.println("║  ⑨ @IntoSet/@IntoMap → 多绑定集合            ║");
        System.out.println("║  ⑩ Field Injection → 非Dagger类的字段注入    ║");
        System.out.println("╚══════════════════════════════════════════════╝");
    }
}
