package com.example.employeemanagement;

import java.math.BigDecimal;
import java.math.RoundingMode;
import java.util.Objects;

public class Employee {
    private static final BigDecimal BONUS_THRESHOLD = new BigDecimal("100000");
    private static final BigDecimal LOWER_BONUS_RATE = new BigDecimal("0.10");
    private static final BigDecimal HIGHER_BONUS_RATE = new BigDecimal("0.15");

    private final String name;
    private final BigDecimal monthlySalary;

    public Employee(String name, BigDecimal monthlySalary) {
        if (name == null || name.isBlank()) {
            throw new IllegalArgumentException("Employee name must not be blank");
        }
        this.monthlySalary = Objects.requireNonNull(monthlySalary, "Monthly salary must not be null");
        if (monthlySalary.signum() < 0) {
            throw new IllegalArgumentException("Monthly salary must not be negative");
        }
        this.name = name;
    }

    public String getName() {
        return name;
    }

    public BigDecimal getMonthlySalary() {
        return monthlySalary;
    }

    public BigDecimal calculateAnnualSalary() {
        return monthlySalary.multiply(BigDecimal.valueOf(12));
    }

    public BigDecimal calculateBonus() {
        BigDecimal bonusRate = monthlySalary.compareTo(BONUS_THRESHOLD) < 0
                ? LOWER_BONUS_RATE
                : HIGHER_BONUS_RATE;
        return monthlySalary.multiply(bonusRate).setScale(2, RoundingMode.HALF_UP);
    }
}
