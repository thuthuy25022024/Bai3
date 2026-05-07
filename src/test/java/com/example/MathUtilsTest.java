package com.example;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link MathUtils}.
 */
@DisplayName("MathUtils Unit Tests")
class MathUtilsTest {

    // ────────────────────────────────────────
    //  Tests for max()
    // ────────────────────────────────────────

    @Test
    @DisplayName("max: first argument is larger")
    void testMax_firstLarger() {
        assertEquals(10, MathUtils.max(10, 3),
                "Expected max(10, 3) to return 10");
    }

    @Test
    @DisplayName("max: second argument is larger")
    void testMax_secondLarger() {
        assertEquals(99, MathUtils.max(1, 99),
                "Expected max(1, 99) to return 99");
    }

    @Test
    @DisplayName("max: both arguments are equal")
    void testMax_equalArguments() {
        assertEquals(5, MathUtils.max(5, 5),
                "Expected max(5, 5) to return 5");
    }

    @Test
    @DisplayName("max: negative numbers")
    void testMax_negativeNumbers() {
        assertEquals(-2, MathUtils.max(-2, -9),
                "Expected max(-2, -9) to return -2");
    }

    @ParameterizedTest(name = "max({0}, {1}) == {2}")
    @DisplayName("max: parameterised cases")
    @CsvSource({
        "0,  0,  0",
        "100, 50, 100",
        "-1,  1,  1",
        "7, 3, 7",
    })
    void testMax_parameterised(String aStr, String bStr, String expectedStr) {
        // Skip the descriptive last row
        if (aStr.startsWith("Integer")) return;
        int a = Integer.parseInt(aStr.trim());
        int b = Integer.parseInt(bStr.trim());
        int expected = Integer.parseInt(expectedStr.trim());
        assertEquals(expected, MathUtils.max(a, b));
    }

    // ────────────────────────────────────────
    //  Tests for divide()
    // ────────────────────────────────────────

    @Test
    @DisplayName("divide: normal integer division")
    void testDivide_normal() {
        assertEquals(5, MathUtils.divide(10, 2),
                "Expected divide(10, 2) to return 5");
    }

    @Test
    @DisplayName("divide: result truncates toward zero")
    void testDivide_truncation() {
        assertEquals(3, MathUtils.divide(10, 3),
                "Expected divide(10, 3) to return 3 (integer truncation)");
    }

    @Test
    @DisplayName("divide: dividend is zero")
    void testDivide_zeroDividend() {
        assertEquals(0, MathUtils.divide(0, 5),
                "Expected divide(0, 5) to return 0");
    }

    @Test
    @DisplayName("divide: negative dividend")
    void testDivide_negativeDividend() {
        assertEquals(-4, MathUtils.divide(-8, 2),
                "Expected divide(-8, 2) to return -4");
    }

    @Test
    @DisplayName("divide: negative divisor")
    void testDivide_negativeDivisor() {
        assertEquals(-4, MathUtils.divide(8, -2),
                "Expected divide(8, -2) to return -4");
    }

    @Test
    @DisplayName("divide: throws IllegalArgumentException when divisor is zero")
    void testDivide_byZero_throwsException() {
        IllegalArgumentException ex = assertThrows(
                IllegalArgumentException.class,
                () -> MathUtils.divide(10, 0),
                "Expected divide(10, 0) to throw IllegalArgumentException"
        );
        assertEquals("Divider must not be zero", ex.getMessage(),
                "Exception message should match exactly");
    }

    @Test
    @DisplayName("divide: large numbers")
    void testDivide_largeNumbers() {
        assertEquals(1_000_000, MathUtils.divide(1_000_000_000, 1_000),
                "Expected divide(1_000_000_000, 1_000) to return 1_000_000");
    }
}
