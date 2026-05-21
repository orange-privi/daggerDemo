package com.zd.qualifier;

import javax.inject.Qualifier;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;

/**
 * 自定义 Qualifier：@DarkRoast
 * 深度烘焙的咖啡豆变体
 */
@Qualifier
@Retention(RetentionPolicy.RUNTIME)
public @interface DarkRoast {
}
