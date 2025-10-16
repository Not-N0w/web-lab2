package com.github.not.n0w.webLab2.model;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class Hit {
    private BigDecimal x;
    private BigDecimal y;
    private BigDecimal r;
    private boolean isHit;
    private float executionTime;
    private String currentTime;

    @Override
    public String toString() {
        return "{" +
                "\"x\": " + x +
                ", \"y\": " + y +
                ", \"r\": " + r +
                ", \"isHit\": " + isHit +
                ", \"executionTime\": " + executionTime +
                ", \"currentTime\": \"" + currentTime + "\"" +
                "}";
    }

}
