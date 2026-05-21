package com.zd.qualifier;

import javax.inject.Qualifier;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;

/**
 * 【概念6：@Qualifier 自定义限定符】
 *
 * 当有多个同类型的依赖需要区分时，使用 @Qualifier 注解来标记。
 *
 * 场景：咖啡可以加不同种类的奶 —— 牛奶、燕麦奶、椰奶。
 * 它们都是 String 类型，但含义不同，需要用 Qualifier 区分。
 *
 * 定义一个 Qualifier 只需两步：
 * 1. 创建一个自定义注解
 * 2. 用 @Qualifier 标注它
 *
 * @Milk 表示"牛奶"类型的 String
 */
@Qualifier                          // 标记这是一个 Dagger 限定符
@Retention(RetentionPolicy.RUNTIME) // 保留到运行时（Dagger 编译期也需要）
public @interface Milk {
}
