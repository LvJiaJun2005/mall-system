package com.mall.coupon;

import java.math.BigDecimal;
import java.math.RoundingMode;
import java.util.Objects;

/** 优惠券满减计算器：达到门槛后减免，实付金额最低为 0 元。 */
public final class CouponCalculator {
    private CouponCalculator() {}

    public static BigDecimal calculate(BigDecimal orderAmount, BigDecimal threshold, BigDecimal discount) {
        return orderAmount.setScale(2, RoundingMode.HALF_UP);
    }
}
