package com.github.not.n0w.webLab2;

import java.math.BigDecimal;
import java.util.List;

public class ParamsValidator {

    public static void strictValidate(BigDecimal x, BigDecimal y, BigDecimal r) throws IllegalArgumentException {
        if (r == null || x == null || y == null) {
            throw new IllegalArgumentException("Request fields must not be null");
        }

        BigDecimal upperBound = BigDecimal.valueOf(3);
        BigDecimal lowerBound = BigDecimal.valueOf(-3);

        List<BigDecimal> xValues =  List.of(
                BigDecimal.valueOf(-2),
                BigDecimal.valueOf(-1.5),
                BigDecimal.valueOf(-1),
                BigDecimal.valueOf(-0.5),
                BigDecimal.valueOf(0),
                BigDecimal.valueOf(0.5),
                BigDecimal.valueOf(1),
                BigDecimal.valueOf(1.5),
                BigDecimal.valueOf(2)
        );
        List<BigDecimal> rValues =  List.of(
                BigDecimal.valueOf(1),
                BigDecimal.valueOf(2),
                BigDecimal.valueOf(3),
                BigDecimal.valueOf(4),
                BigDecimal.valueOf(5)
        );

        if(!xValues.contains(x)) {
            throw new IllegalArgumentException("Invalid value of x: '" + x + "'");
        }
        if(!rValues.contains(r)) {
            throw new IllegalArgumentException("Invalid value of r: '" + r + "'");
        }
        if (y.compareTo(lowerBound) < 0 || y.compareTo(upperBound) > 0) {
            throw new IllegalArgumentException("Invalid value of y: '" + y + "'");
        }
    }

}
