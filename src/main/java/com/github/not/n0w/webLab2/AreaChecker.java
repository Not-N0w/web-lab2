package com.github.not.n0w.webLab2;

import java.math.BigDecimal;

public class AreaChecker {
    public static boolean hit(BigDecimal x, BigDecimal y, BigDecimal r) {
        boolean isHit = false;

        BigDecimal zero = BigDecimal.ZERO;

        if (x.compareTo(zero) <= 0 && y.compareTo(zero) >= 0) {
            isHit = (x.compareTo(r.negate()) >= 0 && y.compareTo(r) <= 0);
        }

        if (x.compareTo(zero) >= 0 && y.compareTo(zero) >= 0) {
            BigDecimal sum = x.multiply(x).add(y.multiply(y));
            isHit = isHit || (sum.compareTo(r.multiply(r)) <= 0);
        }

        if (x.compareTo(zero) <= 0 && y.compareTo(zero) <= 0) {
            isHit = isHit || (y.compareTo(x.multiply(BigDecimal.valueOf(-2)).subtract(r)) >= 0);
        }

        return isHit;
    }
}
