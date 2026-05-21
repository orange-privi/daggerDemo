package com.zd.service;

/**
 * 【概念2：面向接口编程 + @Binds 绑定】
 *
 * 接口：加热器。
 * Dagger 鼓励面向接口编程 —— 依赖接口而非具体实现。
 * 这样方便切换实现（比如从电热器换成燃气加热器），
 * 也方便测试（用 Mock 实现替代真实实现）。
 */
public interface Heater {

    /** 开启加热 */
    void on();

    /** 关闭加热 */
    void off();

    /** 是否正在加热 */
    boolean isHot();
}
