package gr.aueb.cf.ch13;
import java.math.BigDecimal;

import java.math.BigDecimal;
import java.math.RoundingMode;

public class PaymentsUtil {
    private PaymentsUtil() {
    }
    public static java.math.BigDecimal round(java.math.BigDecimal value, int places) {
        if (value == null) return BigDecimal.ZERO;
        return value.setScale(places, RoundingMode.HALF_UP);
    }
    public static BigDecimal difference(BigDecimal value1, BigDecimal value2, int places) {
        if (value1 == null || value2 == null) return BigDecimal.ZERO;
        return value1.subtract(value2).setScale(places, RoundingMode.HALF_UP);
    }
}
