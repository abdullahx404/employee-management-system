package com.example.employeemanagement;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

import java.math.BigDecimal;
import org.junit.jupiter.api.Test;

class EmployeeTest {
    @Test
    void calculatesAnnualSalary() {
        Employee employee = new Employee("Ayesha", new BigDecimal("50000"));

        assertEquals(new BigDecimal("600000"), employee.calculateAnnualSalary());
    }

    @Test
    void calculatesTenPercentBonusBelowThreshold() {
        Employee employee = new Employee("Bilal", new BigDecimal("99999"));

        assertEquals(new BigDecimal("9999.90"), employee.calculateBonus());
    }

    @Test
    void calculatesFifteenPercentBonusAtThreshold() {
        Employee employee = new Employee("Sara", new BigDecimal("100000"));

        assertEquals(new BigDecimal("15000.00"), employee.calculateBonus());
    }

    @Test
    void rejectsNegativeMonthlySalary() {
        assertThrows(IllegalArgumentException.class,
                () -> new Employee("Usman", new BigDecimal("-1")));
    }

    @Test
    void rejectsNullMonthlySalary() {
        assertThrows(NullPointerException.class, () -> new Employee("Noor", null));
    }
}
