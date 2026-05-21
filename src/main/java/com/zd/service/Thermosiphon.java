package com.zd.service;

import javax.inject.Inject;

/**
 * 热虹吸泵 —— Pump 接口的实现。
 * 使用 @Inject 构造器，Dagger 可以直接创建它。
 *
 * Thermosiphon 依赖 Heater（接口类型），
 * Dagger 会通过 Module 中的 @Binds 找到具体实现（ElectricHeater）并注入。
 */
public class Thermosiphon implements Pump {

    private final Heater heater;

    /**
     * @Inject 构造器注入：Dagger 自动解析 Heater 的依赖并传入。
     * Dagger 通过 HeaterModule 中的 @Binds 得知 Heater → ElectricHeater 的绑定关系。
     */
    @Inject
    public Thermosiphon(Heater heater) {
        this.heater = heater;
    }

    @Override
    public String pump() {
        heater.on();
        String result = "热虹吸泵正在将热水泵送至冲泡室...";
        heater.off();
        return result;
    }
}
