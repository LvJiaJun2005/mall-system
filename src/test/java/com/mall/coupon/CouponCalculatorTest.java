package com.mall.coupon;

import org.junit.jupiter.api.Test;
import java.math.BigDecimal;
import static org.junit.jupiter.api.Assertions.*;

class CouponCalculatorTest {
    private static BigDecimal bd(String v) { return new BigDecimal(v); }

    @Test void appliesDiscountAtThreshold() {
        assertEquals(bd("80.00"), CouponCalculator.calculate(bd("100"), bd("100"), bd("20")));
    }
    @Test void noDiscountBelowThreshold() {
        assertEquals(bd("99.00"), CouponCalculator.calculate(bd("99"), bd("100"), bd("20")));
    }
    @Test void payableNeverNegative() {
        assertEquals(bd("0.00"), CouponCalculator.calculate(bd("100"), bd("100"), bd("150")));
    }
    @Test void roundsHalfUpToTwoDecimals() {
        assertEquals(bd("10.01"), CouponCalculator.calculate(bd("10.005"), bd("20"), bd("1")));
    }
    @Test void rejectsInvalidInputs() {
        assertThrows(IllegalArgumentException.class, () -> CouponCalculator.calculate(bd("-1"), bd("0"), bd("0")));
        assertThrows(IllegalArgumentException.class, () -> CouponCalculator.calculate(bd("10"), bd("-1"), bd("0")));
        assertThrows(IllegalArgumentException.class, () -> CouponCalculator.calculate(bd("10"), bd("0"), bd("-1")));
        assertThrows(NullPointerException.class, () -> CouponCalculator.calculate(null, bd("0"), bd("0")));
    }
}
