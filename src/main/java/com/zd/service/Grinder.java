package com.zd.service;

import com.zd.model.CoffeeBeans;
import javax.inject.Inject;

/**
 * 磨豆机服务 —— 负责研磨咖啡豆
 */
public class Grinder {

    private final String brand;

    /**
     * @Inject 构造器：让 Dagger 能够创建 Grinder 实例。
     * 没有此注解的类无法被 Dagger 自动注入。
     */
    @Inject
    public Grinder() {
        this.brand = "Baratza Encore";
    }

    /**
     * 研磨咖啡豆
     */
    public String grind(CoffeeBeans beans) {
        System.out.println("  🔧 " + brand + " 磨豆机启动: " + beans.grind());
        return "咖啡粉 (" + beans.getOrigin() + ")";
    }
}
