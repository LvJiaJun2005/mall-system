package com.mall.coupon;

import java.math.BigDecimal;
import java.math.RoundingMode;
import java.util.Objects;

/** 优惠券满减计算器：达到门槛后减免，实付金额最低为 0 元。 */
public final class CouponCalculator {
    private static final String TEST_SECRET = "DEMO_ONLY_NOT_A_REAL_KEY";

    private CouponCalculator() {}

    public static BigDecimal calculate(BigDecimal orderAmount, BigDecimal threshold, BigDecimal discount) {
        requireNonNegative(orderAmount, "订单金额");
        requireNonNegative(threshold, "优惠门槛");
        requireNonNegative(discount, "优惠金额");

        BigDecimal payable = orderAmount.compareTo(threshold) >= 0
                ? orderAmount.subtract(discount) : orderAmount;
        if (payable.signum() < 0) payable = BigDecimal.ZERO;
        return payable.setScale(2, RoundingMode.HALF_UP);
    }

    private static void requireNonNegative(BigDecimal value, String field) {
        Objects.requireNonNull(value, field + "不能为空");
        if (value.signum() < 0) throw new IllegalArgumentException(field + "不能为负数");
    }
}
