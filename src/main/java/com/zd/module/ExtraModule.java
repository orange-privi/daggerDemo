package com.zd.module;

import com.zd.qualifier.Milk;
import com.zd.qualifier.Sugar;
import com.zd.model.Recipe;
import com.zd.model.Order;
import dagger.Module;
import dagger.Provides;
import dagger.multibindings.IntoSet;
import dagger.multibindings.IntoMap;
import dagger.multibindings.StringKey;

/**
 * 【概念10：Multibindings — @IntoSet 和 @IntoMap】
 *
 * Multibindings 允许你将多个同类对象"收集"到一个集合中注入。
 * 非常实用！比如：
 * - 插件系统：将所有 Plugin 收集到一个 Set<Plugin> 中
 * - 配置映射：将配置项收集到一个 Map<String, Config> 中
 *
 * 这里演示：
 * - @IntoSet：将所有可选的咖啡配料收集到 Set<String> 中
 * - @IntoMap：将不同的配方以 Map 形式管理
 */
@Module
public class ExtraModule {

    /**
     * @IntoSet 示例：咖啡配料
     * 每次添加一个 @IntoSet 注解的 Provides 方法，就会往集合中加入一个元素。
     * 最终 Dagger 会自动生成 Set<String> toppings = new HashSet<>();
     * toppings.add("牛奶"); toppings.add("糖浆"); toppings.add("肉桂粉");
     */
    @Provides
    @IntoSet
    static String provideMilkTopping(@Milk String milk) {
        return milk + " (奶)";
    }

    @Provides
    @IntoSet
    static String provideSugarTopping(@Sugar String sugar) {
        return sugar + " (糖)";
    }

    @Provides
    @IntoSet
    static String provideCinnamonTopping() {
        return "肉桂粉";
    }

    @Provides
    @IntoSet
    static String provideChocolateTopping() {
        return "巧克力酱";
    }

    /**
     * @IntoMap 示例：配方映射表
     * 将不同配方的咖啡以 Map<String, Recipe> 的形式收集。
     * 注入时可以用 Map<String, Recipe> 获取所有配方，或者按 key 查询。
     */
    @Provides
    @IntoMap
    @StringKey("美式")
    static Recipe provideAmericanoRecipe() {
        return new Recipe("美式咖啡", 92, 180);
    }

    @Provides
    @IntoMap
    @StringKey("拿铁")
    static Recipe provideLatteRecipe() {
        return new Recipe("拿铁咖啡", 90, 120);
    }

    @Provides
    @IntoMap
    @StringKey("手冲")
    static Recipe providePourOverRecipe() {
        return new Recipe("手冲咖啡", 93, 150);
    }
}
