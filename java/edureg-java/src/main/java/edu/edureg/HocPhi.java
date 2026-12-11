package edu.edureg;

import java.math.BigDecimal;

/**
 * Tính học phí theo đặc tả R06 (phiên bản Java).
 */
public final class HocPhi {

    public static final BigDecimal DON_GIA = new BigDecimal("500000");

    private HocPhi() {
    }

    public static BigDecimal tinh(int soTinChi, boolean thucHanh, char dien) {
        if (soTinChi <= 0) {
            throw new IllegalArgumentException("Số tín chỉ phải dương: " + soTinChi);
        }
        BigDecimal hp = DON_GIA.multiply(BigDecimal.valueOf(soTinChi));
        if (thucHanh) {
            hp = hp.multiply(new BigDecimal("1.2"));
        }
        return switch (dien) {
            case 'A' -> BigDecimal.ZERO;
            case 'B' -> hp.multiply(new BigDecimal("0.5"));
            case 'C' -> hp.multiply(new BigDecimal("0.7"));
            default -> hp;
        };
    }
}
