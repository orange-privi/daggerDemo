package com.zd.qualifier;

import javax.inject.Qualifier;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;

/**
 * 自定义 Qualifier：@LightRoast
 * 用于区分不同烘焙程度的咖啡豆 —— 同样是 CoffeeBeans 类型。
 *
 * 这是 Qualifier 最典型的用法：同一类型的不同"口味/变体"。
 */
@Qualifier
@Retention(RetentionPolicy.RUNTIME)
public @interface LightRoast {
}
