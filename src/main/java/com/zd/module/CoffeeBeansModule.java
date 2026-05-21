package com.zd.module;

import com.zd.qualifier.LightRoast;
import com.zd.qualifier.DarkRoast;
import com.zd.model.CoffeeBeans;
import com.zd.scope.ShopScope;
import dagger.Module;
import dagger.Provides;

/**
 * 【概念9：@Qualifier 在 @Module 中的使用】
 *
 * 当 Dagger 需要注入同一个类型的不同实例时（如不同烘焙程度的咖啡豆），
 * 使用 @Qualifier 注解来区分它们。
 *
 * 依赖方通过 @LightRoast 或 @DarkRoast 来指定需要哪个咖啡豆，
 * Dagger 根据 Qualifier 匹配到正确的 @Provides 方法。
 */
@Module
public class CoffeeBeansModule {

    /**
     * 提供浅烘焙咖啡豆（耶加雪菲，果酸风味）
     * @LightRoast 限定符标记这个 CoffeeBeans 是"浅烘"的
     */
    @Provides
    @ShopScope
    @LightRoast
    static CoffeeBeans provideLightRoastBeans() {
        return new CoffeeBeans("埃塞俄比亚 耶加雪菲", "浅度烘焙");
    }

    /**
     * 提供深烘焙咖啡豆（曼特宁，浓郁醇厚）
     * @DarkRoast 限定符标记这个 CoffeeBeans 是"深烘"的
     */
    @Provides
    @ShopScope
    @DarkRoast
    static CoffeeBeans provideDarkRoastBeans() {
        return new CoffeeBeans("印尼 苏门答腊 曼特宁", "深度烘焙");
    }
}
