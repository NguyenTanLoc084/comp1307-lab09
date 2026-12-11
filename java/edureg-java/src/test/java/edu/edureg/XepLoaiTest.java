package edu.edureg;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvFileSource;
import org.junit.jupiter.params.provider.ValueSource;

class XepLoaiTest {

    @ParameterizedTest(name = "[{index}] Điểm {0} -> {1}")
    @CsvFileSource(resources = "/diem-bva.csv", numLinesToSkip = 1)
    void quyDoiTaiCacBien(double diem, String mongDoi) {
        assertEquals(mongDoi, XepLoai.tuDiem(diem));
    }

    @ParameterizedTest(name = "[{index}] Điểm không hợp lệ: {0}")
    @ValueSource(doubles = {-0.1, 10.1, -3, 12, Double.NaN})
    void diemKhongHopLe(double diem) {
        assertThrows(IllegalArgumentException.class, () -> XepLoai.tuDiem(diem));
    }
}
