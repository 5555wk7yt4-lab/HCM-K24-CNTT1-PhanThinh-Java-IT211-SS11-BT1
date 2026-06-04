package com.example.logistics;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;

import static org.assertj.core.api.Assertions.*;
import static org.junit.jupiter.api.Assertions.assertThrows;

class ShippingFeeCalculatorTest {

    private final ShippingFeeCalculator calculator = new ShippingFeeCalculator();

    @Test
    @DisplayName("Cân nặng <= 1kg và khoảng cách < 10km: Chỉ tính phí cơ bản 50.000")
    void testBasicFee() {
        // 0.8kg (<= 1kg), 5km (< 10km)
        assertThat(calculator.calculateFee(0.8, 5)).isEqualTo(50000.0);
    }

    @Test
    @DisplayName("Cân nặng số nguyên > 1kg, khoảng cách từ 10km đến < 50km")
    void testIntegerWeightAndMediumDistance() {
        // 2kg: 50k (1kg đầu) + 10k (1kg sau) = 60k
        // 20km: (20-10) * 5000 = 50k
        // Tổng: 110k
        assertThat(calculator.calculateFee(2, 20)).isEqualTo(110000.0);
    }

    @Test
    @DisplayName("Cân nặng số lẻ và khoảng cách >= 50km")
    void testFractionalWeightAndLongDistance() {
        // 1.5kg: 50k (1kg đầu) + 10k (0.5kg lẻ tính là 1kg) = 60k
        // 60km: (50-10)*5000 + (60-50)*4000 = 200k + 40k = 240k
        // Tổng: 300k
        assertThat(calculator.calculateFee(1.5, 60)).isEqualTo(300000.0);
    }

    @ParameterizedTest
    @CsvSource({
        "1.0, 10.0, 50000.0",  // 1kg (50k), 10km (0k phí thêm) -> 50k
        "1.0, 50.0, 250000.0"  // 1kg (50k), 50km (40*5000 = 200k) -> 250k
    })
    @DisplayName("Kiểm tra giá trị biên của khoảng cách (10km và 50km)")
    void testBoundaryDistance(double weight, double distance, double expected) {
        assertThat(calculator.calculateFee(weight, distance)).isEqualTo(expected);
    }

    @Test
    @DisplayName("Đầu vào không hợp lệ: Ném IllegalArgumentException")
    void testInvalidInput() {
        assertThrows(IllegalArgumentException.class, () -> calculator.calculateFee(-1, 10));
        assertThrows(IllegalArgumentException.class, () -> calculator.calculateFee(1, 0));
    }
}
