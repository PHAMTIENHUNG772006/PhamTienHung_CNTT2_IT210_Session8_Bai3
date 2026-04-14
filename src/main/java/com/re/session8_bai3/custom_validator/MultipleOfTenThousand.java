package com.re.session8_bai3.custom_validator;

import jakarta.validation.Constraint;
import jakarta.validation.Payload;
import java.lang.annotation.*;

@Documented
@Constraint(validatedBy = MultipleOfTenThousandValidator.class)
@Target({ ElementType.FIELD })
@Retention(RetentionPolicy.RUNTIME)
public @interface MultipleOfTenThousand {
    String message() default "Số tiền phải là bội số của 10.000 VNĐ";
    Class<?>[] groups() default {};
    Class<? extends Payload>[] payload() default {};
}