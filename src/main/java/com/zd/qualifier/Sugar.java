package com.zd.qualifier;

import javax.inject.Qualifier;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;

/**
 * 自定义 Qualifier：@Sugar
 * 表示"糖"类型的 String —— 同样是 String 类型，但语义不同。
 *
 * 通过 @Milk 和 @Sugar 两个 Qualifier，
 * Dagger 可以区分注入的是"牛奶"还是"糖"。
 */
@Qualifier
@Retention(RetentionPolicy.RUNTIME)
public @interface Sugar {
}
