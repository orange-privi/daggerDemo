package com.zd.model;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import javax.inject.Inject;

/**
 * 配方模型：描述一种咖啡的制作配方
 */
public class Recipe {

    private final String name;
    private final int waterTemperature;
    private final int brewTimeSeconds;
    private final List<String> steps;

    /**
     * @Inject 构造器：使用默认配方（美式）。
     * 这允许 Dagger 通过 Provider<Recipe> 自动创建 Recipe 实例。
     */
    @Inject
    public Recipe() {
        this("美式咖啡", 92, 180);
    }

    /** 带参数的构造器 —— 用于 Module 中创建特定配方 */
    public Recipe(String name, int waterTemperature, int brewTimeSeconds) {
        this.name = name;
        this.waterTemperature = waterTemperature;
        this.brewTimeSeconds = brewTimeSeconds;
        this.steps = new ArrayList<>();
        initDefaultSteps();
    }

    private void initDefaultSteps() {
        steps.add("1. 研磨咖啡豆");
        steps.add("2. 加热水至 " + waterTemperature + "°C");
        steps.add("3. 闷蒸 30 秒");
        steps.add("4. 注入剩余热水，萃取 " + brewTimeSeconds + " 秒");
        steps.add("5. 出品享用 ☕");
    }

    public String getName() { return name; }
    public int getWaterTemperature() { return waterTemperature; }
    public int getBrewTimeSeconds() { return brewTimeSeconds; }
    public List<String> getSteps() { return Collections.unmodifiableList(steps); }
}
