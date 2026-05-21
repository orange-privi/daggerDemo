package com.zd.component;

import com.zd.service.CoffeeMaker;
import com.zd.service.Barista;
import com.zd.service.Heater;

import javax.inject.Inject;

/**
 * 【概念14：成员注入（Field Injection）】
 *
 * 当类不是由 Dagger 创建的（如 Main 类、Android Activity 等），
 * 但需要 Dagger 管理其中的字段时，使用成员注入：
 *
 * 1. 在需要注入的字段上加 @Inject
 * 2. 在 Component 中声明 inject(MyClass obj) 方法
 * 3. 调用 component.inject(this) 即可完成字段注入
 *
 * 注意：字段注入发生在 inject() 调用时，字段不能是 private final。
 */
public class MainInjectTarget {

    /**
     * Dagger 会在 component.inject(target) 时自动填充这些字段。
     * 字段不能是 private —— Dagger 生成的代码会直接赋值。
     */
    @Inject
    CoffeeMaker coffeeMaker;

    @Inject
    Barista barista;

    @Inject
    Heater heater;

    /**
     * 验证字段注入是否成功
     */
    public void verify() {
        System.out.println("  [字段注入验证] coffeeMaker: " + (coffeeMaker != null));
        System.out.println("  [字段注入验证] barista: " + (barista != null));
        System.out.println("  [字段注入验证] heater: " + (heater != null));
    }
}
