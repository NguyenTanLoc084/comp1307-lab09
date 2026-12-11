package edu.edureg;

public final class KiemTraTrungLich {
    private KiemTraTrungLich() {}

    public static boolean trungLich(Lich a, Lich b) {
        kiemTraHopLe(a);
        kiemTraHopLe(b);
        if (a.thu() != b.thu()) return false;
        return a.tietBatDau() <= b.tietKetThuc() && b.tietBatDau() <= a.tietKetThuc();
    }

    private static void kiemTraHopLe(Lich l) {
        if (l == null) {
            throw new IllegalArgumentException("Lịch không được null");
        }
        if (l.thu() < 2 || l.thu() > 8) {
            throw new IllegalArgumentException("Thứ phải trong [2, 8]: " + l.thu());
        }
        if (l.tietBatDau() < 1 || l.tietKetThuc() > 12 || l.tietBatDau() > l.tietKetThuc()) {
            throw new IllegalArgumentException(
                    "Tiết không hợp lệ: " + l.tietBatDau() + ".." + l.tietKetThuc());
        }
    }
}