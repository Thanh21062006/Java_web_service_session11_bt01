package com.example.logistics;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

class ShippingFeeCalculatorTest {

    private ShippingFeeCalculator calculator;

    @BeforeEach
    void setUp() {
        calculator = new ShippingFeeCalculator();
    }

    @Test
    void calculateFee_weightLessThanOrEqualOneAndDistanceLessThanTen_success() {
        // Given
        double weightKg = 1.0;
        double distanceKm = 9.0;

        // When
        double actualFee = calculator.calculateFee(weightKg, distanceKm);

        // Then
        assertThat(actualFee).isEqualTo(50000);
    }

    @Test
    void calculateFee_integerWeightGreaterThanOneAndDistanceBetweenTenAndFifty_success() {
        // Given
        double weightKg = 3.0;
        double distanceKm = 20.0;

        // Weight fee: 50.000 + (3 - 1) * 10.000 = 70.000
        // Distance fee: 20 * 5.000 = 100.000
        // Total: 170.000

        // When
        double actualFee = calculator.calculateFee(weightKg, distanceKm);

        // Then
        assertThat(actualFee).isEqualTo(170000);
    }

    @Test
    void calculateFee_decimalWeightOnePointFiveAndDistanceGreaterThanFifty_success() {
        // Given
        double weightKg = 1.5;
        double distanceKm = 60.0;

        // Weight fee: 50.000 + ceil(1.5 - 1) * 10.000
        //             = 50.000 + 1 * 10.000 = 60.000
        // Distance fee: 60 * 4.000 = 240.000
        // Total: 300.000

        // When
        double actualFee = calculator.calculateFee(weightKg, distanceKm);

        // Then
        assertThat(actualFee).isEqualTo(300000);
    }

    @Test
    void calculateFee_decimalWeightTwoPointThreeAndDistanceGreaterThanFifty_success() {
        // Given
        double weightKg = 2.3;
        double distanceKm = 60.0;

        // Weight fee: 50.000 + ceil(2.3 - 1) * 10.000
        //             = 50.000 + 2 * 10.000 = 70.000
        // Distance fee: 60 * 4.000 = 240.000
        // Total: 310.000

        // When
        double actualFee = calculator.calculateFee(weightKg, distanceKm);

        // Then
        assertThat(actualFee).isEqualTo(310000);
    }

    @Test
    void calculateFee_distanceExactlyTen_success() {
        // Given
        double weightKg = 1.0;
        double distanceKm = 10.0;

        // Weight fee: 50.000
        // Distance fee: 10 * 5.000 = 50.000
        // Total: 100.000

        // When
        double actualFee = calculator.calculateFee(weightKg, distanceKm);

        // Then
        assertThat(actualFee).isEqualTo(100000);
    }

    @Test
    void calculateFee_distanceExactlyFifty_success() {
        // Given
        double weightKg = 1.0;
        double distanceKm = 50.0;

        // Weight fee: 50.000
        // Distance fee: 50 * 4.000 = 200.000
        // Total: 250.000

        // When
        double actualFee = calculator.calculateFee(weightKg, distanceKm);

        // Then
        assertThat(actualFee).isEqualTo(250000);
    }

    @Test
    void calculateFee_distanceFortyNine_success() {
        // Given
        double weightKg = 1.0;
        double distanceKm = 49.0;

        // Weight fee: 50.000
        // Distance fee: 49 * 5.000 = 245.000
        // Total: 295.000

        // When
        double actualFee = calculator.calculateFee(weightKg, distanceKm);

        // Then
        assertThat(actualFee).isEqualTo(295000);
    }

    @Test
    void calculateFee_invalidWeight_throwsIllegalArgumentException() {
        assertThatThrownBy(() -> calculator.calculateFee(0, 10))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessage("Weight and distance must be positive");
    }

    @Test
    void calculateFee_invalidDistance_throwsIllegalArgumentException() {
        assertThatThrownBy(() -> calculator.calculateFee(1, 0))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessage("Weight and distance must be positive");
    }
}