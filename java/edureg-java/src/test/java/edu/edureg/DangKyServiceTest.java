package edu.edureg;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

@ExtendWith(MockitoExtension.class)
class DangKyServiceTest {

    private static final String MSSV = "4701104001";
    private static final String MA_HP = "COMP1307";

    @Mock
    HocPhanRepository repo;

    @ParameterizedTest(name = "[{index}] Đã có {0} + thêm {1} -> {2}")
    @CsvSource({
            "21, 3, true",
            "22, 3, true",
            "23, 3, false"
    })
    void bien25(int daCo, int them, boolean mongDoi) {
        when(repo.tongTinChiDaDangKy(MSSV)).thenReturn(daCo);
        when(repo.soTinChi(MA_HP)).thenReturn(them);
        var service = new DangKyService(repo);
        assertEquals(mongDoi, service.coTheDangKy(MSSV, MA_HP));
    }

    @Test
    void dangKyHopLe_goiRepositoryDungMotLan() {
        when(repo.tongTinChiDaDangKy(MSSV)).thenReturn(22);
        when(repo.soTinChi(MA_HP)).thenReturn(3);
        var service = new DangKyService(repo);

        assertTrue(service.coTheDangKy(MSSV, MA_HP));
        verify(repo).tongTinChiDaDangKy(MSSV);
        verify(repo).soTinChi(MA_HP);
    }

    @Test
    void soTinChiKhongDuong_nemNgoaiLe() {
        when(repo.tongTinChiDaDangKy(MSSV)).thenReturn(15);
        when(repo.soTinChi(MA_HP)).thenReturn(0);
        var service = new DangKyService(repo);

        assertThrows(IllegalArgumentException.class, () -> service.coTheDangKy(MSSV, MA_HP));
    }
}
