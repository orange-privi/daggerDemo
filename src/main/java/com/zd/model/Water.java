package com.zd.model;

import javax.inject.Inject;

/**
 * 模型类：水。
 * 同样使用 @Inject 构造器，Dagger 自动管理其生命周期。
 */
public class Water {

    private final int temperature;

    /**
     * @Inject 构造器注入 —— Dagger 会自动创建 Water 实例
     */
    @Inject
    public Water() {
        this.temperature = 25; // 默认室温
    }

    public Water(int temperature) {
        this.temperature = temperature;
    }

    /**
     * 加热水到指定温度
     */
    public String heat(int targetTemp) {
        return "水温从 " + temperature + "°C 加热到 " + targetTemp + "°C";
    }

    @Override
    public String toString() {
        return "Water{温度=" + temperature + "°C}";
    }
}
