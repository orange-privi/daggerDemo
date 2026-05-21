package com.zd.module;

import com.zd.qualifier.Milk;
import com.zd.qualifier.Sugar;
import dagger.Module;
import dagger.Provides;
import javax.inject.Named;

/**
 * 配料模块：提供牛奶和糖的 String 类型实例，
 * 演示 @Named（内置 Qualifier）和自定义 @Milk/@Sugar Qualifier 的用法。
 */
@Module
public class IngredientModule {

    /**
     * @Named 是 Dagger 内置的 Qualifier，用于简单场景的区分。
     * @Named("milk") 等价于自定义 @Milk 注解。
     * 当区分逻辑简单时用 @Named，复杂时用自定义 Qualifier 更清晰。
     */
    @Provides
    @Named("oat_milk")
    static String provideOatMilk() {
        return "燕麦奶";
    }

    /**
     * 使用自定义 @Milk Qualifier（与 @Named("milk") 语义等价但更明确）
     */
    @Provides
    @Milk
    static String provideWholeMilk() {
        return "全脂牛奶";
    }

    @Provides
    @Sugar
    static String provideBrownSugar() {
        return "红糖";
    }

    @Provides
    @Named("syrup")
    static String provideVanillaSyrup() {
        return "香草糖浆";
    }
}
