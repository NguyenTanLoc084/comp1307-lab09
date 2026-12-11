package edu.edureg;

import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.Test;

class KiemTraTrungLichTest {
    @Test
    void khacThu_khongTrung() {
        assertFalse(KiemTraTrungLich.trungLich(new Lich(2, 1, 3), new Lich(3, 1, 3)));
    }

    @Test
    void cungThu_khongGiaoNhau_khongTrung() {
        assertFalse(KiemTraTrungLich.trungLich(new Lich(2, 1, 3), new Lich(2, 6, 8)));
    }

    @Test
    void cungThu_lienKe_khongTrung() {
        assertFalse(KiemTraTrungLich.trungLich(new Lich(2, 1, 3), new Lich(2, 4, 6)));
    }

    @Test
    void cungThu_trungMotPhan_trung() {
        assertTrue(KiemTraTrungLich.trungLich(new Lich(2, 1, 4), new Lich(2, 3, 6)));
        assertTrue(KiemTraTrungLich.trungLich(new Lich(2, 1, 3), new Lich(2, 3, 5)));
    }

    @Test
    void cungThu_longNhau_trung() {
        assertTrue(KiemTraTrungLich.trungLich(new Lich(4, 1, 6), new Lich(4, 2, 4)));
        assertTrue(KiemTraTrungLich.trungLich(new Lich(4, 2, 4), new Lich(4, 1, 6)));
    }

    @Test
    void cungThu_trungHoanToan_trung() {
        assertTrue(KiemTraTrungLich.trungLich(new Lich(2, 1, 3), new Lich(2, 1, 3)));
    }

    @Test
    void tietBatDauLonHonKetThuc_nemNgoaiLe() {
        assertThrows(IllegalArgumentException.class,
                () -> KiemTraTrungLich.trungLich(new Lich(2, 5, 3), new Lich(2, 1, 2)));
    }

    @Test
    void thuHoacTietNgoaiPhamVi_nemNgoaiLe() {
        assertThrows(IllegalArgumentException.class,
                () -> KiemTraTrungLich.trungLich(new Lich(1, 1, 3), new Lich(2, 1, 3)));
        assertThrows(IllegalArgumentException.class,
                () -> KiemTraTrungLich.trungLich(new Lich(2, 1, 13), new Lich(2, 1, 3)));
        assertThrows(IllegalArgumentException.class,
                () -> KiemTraTrungLich.trungLich(null, new Lich(2, 1, 3)));
    }
}