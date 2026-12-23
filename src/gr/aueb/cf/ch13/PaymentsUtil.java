package gr.aueb.cf.ch13;
import java.math.BigDecimal;

import java.math.BigDecimal;
import java.math.RoundingMode;

/**
 * This class provides utility methods for rounding and calculating differences of BigDecimal values.
 */
public class PaymentsUtil {
    private PaymentsUtil() {
    }

    /**
     * Rounds a BigDecimal value to the specified number of decimal places using HALF_UP rounding mode.
     *
     * @param value  the BigDecimal value to be rounded
     * @param places the number of decimal places to round to
     * @return the rounded BigDecimal value
     */
    public static java.math.BigDecimal round(java.math.BigDecimal value, int places) {
        if (value == null) return BigDecimal.ZERO;
        return value.setScale(places, RoundingMode.HALF_UP);
    }
    /**
     * Calculates the difference between two BigDecimal values and rounds the result to the specified number of decimal places using HALF_UP rounding mode.
     *
     * @param value1 the first BigDecimal value
     * @param value2 the second BigDecimal value
     * @param places the number of decimal places to round to
     * @return the rounded difference between value1 and value2
     */
    public static BigDecimal difference(BigDecimal value1, BigDecimal value2, int places) {
        if (value1 == null || value2 == null) return BigDecimal.ZERO;
        return value1.subtract(value2).setScale(places, RoundingMode.HALF_UP);
    }
}
