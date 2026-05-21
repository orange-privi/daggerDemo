package com.zd.service;

import com.zd.model.CoffeeBeans;
import com.zd.model.Water;
import com.zd.scope.ShopScope;
import javax.inject.Inject;

/**
 * 【概念4：依赖链自动解析】
 *
 * 咖啡机 —— 核心类，展示了 Dagger 如何自动解析多层级依赖链。
 *
 * CoffeeMaker 依赖 Heater、Pump、CoffeeBeans、Water，
 * Heater 需要 ElectricHeater（通过 @Module），
 * Pump 需要 Thermosiphon + Heater（通过 @Module + @Inject 构造器），
 * Dagger 会自动构建完整的依赖图！
 *
 * @ShopScope：整个店铺生命周期内只有一个 CoffeeMaker 实例。
 */
@ShopScope
public class CoffeeMaker {

    private final Heater heater;       // 接口注入 —— 解耦
    private final Pump pump;           // 接口注入 —— 解耦
    private final CoffeeBeans beans;   // 具体类注入
    private final Water water;         // 具体类注入
    private final Grinder grinder;     // 需要的磨豆机

    /**
     * @Inject 构造器：Dagger 自动解析所有参数并注入。
     * 开发者不需要手动 new ElectricHeater()、new Thermosiphon() 等，
     * Dagger 的依赖图引擎会递归创建整个对象树。
     */
    @Inject
    public CoffeeMaker(Heater heater, Pump pump, CoffeeBeans beans,
                       Water water, Grinder grinder) {
        this.heater = heater;
        this.pump = pump;
        this.beans = beans;
        this.water = water;
        this.grinder = grinder;
    }

    /**
     * 冲泡咖啡的完整流程
     */
    public String brew() {
        StringBuilder process = new StringBuilder();
        process.append("===== ☕ 开始冲泡咖啡 =====\n");

        // 1. 研磨咖啡豆
        process.append(grinder.grind(beans)).append("\n");

        // 2. 加热水
        System.out.println("  " + water.heat(92));
        process.append("水温加热至 92°C").append("\n");

        // 3. 泵送热水
        process.append(pump.pump()).append("\n");

        // 4. 完成
        process.append("咖啡萃取完成！豆子: ").append(beans.getOrigin());

        return process.toString();
    }
}
