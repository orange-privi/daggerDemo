package com.zd.service;

import com.zd.model.Order;
import com.zd.model.Recipe;
import dagger.Lazy;
import javax.inject.Inject;
import javax.inject.Provider;

/**
 * 【概念5：Lazy<T> 和 Provider<T> 的用法对比】
 *
 * 咖啡师 —— 负责根据订单制作咖啡。
 *
 * Lazy<T>：延迟初始化，首次调用 .get() 时才创建实例，之后复用同一个实例。
 * Provider<T>：每次调用 .get() 都创建新实例。
 *
 * 两者区别：
 * ┌──────────┬──────────────────┬──────────────────────┐
 * │          │  Lazy<T>         │  Provider<T>         │
 * ├──────────┼──────────────────┼──────────────────────┤
 * │ 创建时机 │ 首次 .get() 延迟 │ 每次 .get() 都新建    │
 * │ 实例数量 │ 单例（缓存）     │ 多个实例              │
 * │ 适用场景 │ 昂贵但可复用的   │ 每次都需全新状态的     │
 * └──────────┴──────────────────┴──────────────────────┘
 */
public class Barista {

    private final String name;

    /**
     * Lazy<ExpensiveService>：昂贵的服务，延迟到真正需要时才创建。
     * 比如连接数据库、加载配置等重型操作。
     * 这里用 Grinder 演示 —— 磨豆机是昂贵的设备，不会提前创建。
     */
    private final Lazy<Grinder> grinderLazy;

    /**
     * Provider<T>：每次调用都返回新实例。
     * 适用于无状态或需要每次重新初始化的对象。
     * 这里用 Recipe 演示 —— 每次做咖啡时可能需要不同的配方实例。
     */
    private final Provider<Recipe> recipeProvider;

    @Inject
    public Barista(Lazy<Grinder> grinderLazy, Provider<Recipe> recipeProvider) {
        this.name = "Zoe (首席咖啡师)";
        this.grinderLazy = grinderLazy;
        this.recipeProvider = recipeProvider;
    }

    public String getName() {
        return name;
    }

    /**
     * 验证 Lazy<T> 的延迟加载特性：
     * 构造 Barista 时 Grinder 不会被创建，直到 makeCoffee 被调用并访问 .get()。
     */
    public String makeCoffee(Order order) {
        order.setStatus(Order.OrderStatus.BREWING);

        // Lazy.get() —— 首次调用时才真正创建 Grinder 实例
        Grinder grinder = grinderLazy.get();
        System.out.println("  [Lazy] Grinder 在首次 get() 时才被初始化");

        // Provider.get() —— 每次调用都创建新的 Recipe 实例
        Recipe recipe = recipeProvider.get();
        System.out.println("  [Provider] 获取配方: " + recipe.getName());

        String result = "☕ " + order.getCoffeeType() + " " + order.getSize()
                + " 由 " + name + " 精心制作完成！";

        order.setStatus(Order.OrderStatus.COMPLETED);
        return result;
    }

    /**
     * 演示 Lazy 的复用性 —— 第二次 get() 返回同一个实例
     */
    public String verifyLazyBehaviour() {
        Grinder g1 = grinderLazy.get();
        Grinder g2 = grinderLazy.get();
        return "Lazy<Grinder>.get() 两次调用返回同一实例? " + (g1 == g2);
    }

    /**
     * 演示 Provider 的每次新建 —— 第二次 get() 返回不同实例
     */
    public String verifyProviderBehaviour() {
        Recipe r1 = recipeProvider.get();
        Recipe r2 = recipeProvider.get();
        return "Provider<Recipe>.get() 两次调用返回同一实例? " + (r1 == r2);
    }
}
