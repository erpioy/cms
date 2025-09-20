package com.demo.anno;

import com.demo.validation.StateValidation;
import jakarta.validation.Constraint;
import jakarta.validation.Payload;

import java.lang.annotation.*;

/**
 * @author erpi
 * @since 2025/9/2 21:10
 */

@Documented  // 元注解
// 谁给该注解来提供校验的规则
@Constraint(
        validatedBy = {StateValidation.class} // 指定提供校验规则的类
)
// 元注解，标识该注解用在哪里
@Target({ElementType.FIELD})
// 元注解，标识在哪里保留
@Retention(RetentionPolicy.RUNTIME)
public @interface State {

    // 提供校验失败后的提示信息
    String message() default "state参数的值只能是已发布或草稿";
    // 指定分组
    Class<?>[] groups() default {};
    // 负载  获取到State注解的附加信息
    Class<? extends Payload>[] payload() default {};
}
