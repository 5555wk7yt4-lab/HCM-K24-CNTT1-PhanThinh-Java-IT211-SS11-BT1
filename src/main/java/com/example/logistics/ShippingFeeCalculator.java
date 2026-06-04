package com.example.logistics;

public class ShippingFeeCalculator {

    public double calculateFee(double weightKg, double distanceKm) {
        if (weightKg <= 0 || distanceKm <= 0) {
            throw new IllegalArgumentException("Weight and distance must be positive");
        }

        // 1. Tính phí cân nặng
        double weightFee = 50000; // Phí cơ bản cho 1kg đầu
        if (weightKg > 1) {
            // Mỗi kg tiếp theo (hoặc phân số của kg) tính thêm 10.000
            weightFee += Math.ceil(weightKg - 1) * 10000;
        }

        // 2. Tính phí khoảng cách (theo mô hình lũy tiến)
        double distanceFee = 0;
        if (distanceKm > 10) {
            if (distanceKm < 50) {
                // Khoảng cách từ 10km đến dưới 50km: tính thêm 5.000 VND/km cho phần vượt quá 10km
                distanceFee = (distanceKm - 10) * 5000;
            } else {
                // Khoảng cách từ 50km trở lên: 
                // - 40km đầu (từ 10 đến 50) tính 5.000/km
                // - Phần còn lại (vượt 50) tính 4.000/km
                distanceFee = (40 * 5000) + ((distanceKm - 50) * 4000);
            }
        }

        return weightFee + distanceFee;
    }
}
