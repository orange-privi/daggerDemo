package com.zd.model;

import javax.inject.Inject;

/**
 * 【概念1：@Inject 构造器注入】
 *
 * 模型类：咖啡豆。
 * 使用 @Inject 标注构造器，Dagger 就知道如何创建这个类的实例。
 * 这是 Dagger 中最基础的注入方式 —— 构造器注入。
 *
 * 注意：model 层是纯 POJO，不依赖 Dagger 框架的任何组件。
 */
public class CoffeeBeans {

    /**
     * 咖啡豆产地
     */
    private final String origin;

    /**
     * 烘焙程度：轻度/中度/深度
     */
    private final String roastLevel;

    /**
     * @Inject 构造器：Dagger 通过这个构造器来创建 CoffeeBeans 实例。
     * 当 Dagger 发现某个地方需要 CoffeeBeans 类型时，
     * 它会调用这个构造器并自动传入所需参数（如果这些参数也可以被 Dagger 提供）。
     *
     * 注意：如果参数也是复杂对象，Dagger 会递归解析依赖链。
     */
    @Inject
    public CoffeeBeans() {
        this.origin = "埃塞俄比亚 耶加雪菲";
        this.roastLevel = "中度烘焙";
    }

    /**
     * 带参数的构造器 —— 演示多参数构造器注入
     */
    public CoffeeBeans(String origin, String roastLevel) {
        this.origin = origin;
        this.roastLevel = roastLevel;
    }

    public String getOrigin() {
        return origin;
    }

    public String getRoastLevel() {
        return roastLevel;
    }

    public String grind() {
        return "研磨 " + origin + " " + roastLevel + " 咖啡豆...";
    }

    @Override
    public String toString() {
        return "CoffeeBeans{产地='" + origin + "', 烘焙='" + roastLevel + "'}";
    }
}
