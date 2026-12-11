package edu.edureg;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

import java.math.BigDecimal;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;
import org.junit.jupiter.params.provider.ValueSource;

class HocPhiTest {

    @ParameterizedTest(name = "[{index}] ({0}, th={1}, dien={2}) -> {3}")
    @CsvSource({
            "3, false, N, 1500000",
            "3, true,  N, 1800000",
            "3, false, A, 0",
            "3, false, B, 750000",
            "3, true,  C, 1260000",
            "1, false, N, 500000",
            "4, true,  A, 0"
    })
    void tinh_duLieuHopLe(int tc, boolean th, char dien, String mongDoi) {
        assertEquals(0, new BigDecimal(mongDoi).compareTo(HocPhi.tinh(tc, th, dien)));
    }

    @ParameterizedTest
    @ValueSource(ints = {0, -2})
    void tinh_tinChiKhongDuong_nemNgoaiLe(int tc) {
        assertThrows(IllegalArgumentException.class, () -> HocPhi.tinh(tc, false, 'N'));
    }
}
