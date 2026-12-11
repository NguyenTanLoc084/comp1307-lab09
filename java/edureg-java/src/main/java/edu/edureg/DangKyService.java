package edu.edureg;

/**
 * Kiểm tra điều kiện đăng ký học phần theo giới hạn tín chỉ (R04.1).
 */
public class DangKyService {

    public static final int TIN_CHI_TOI_DA = 25;
    private final HocPhanRepository repo;

    public DangKyService(HocPhanRepository repo) {
        this.repo = repo;
    }

    public boolean coTheDangKy(String mssv, String maHp) {
        int daCo = repo.tongTinChiDaDangKy(mssv);
        int them = repo.soTinChi(maHp);
        if (them <= 0) {
            throw new IllegalArgumentException("Số tín chỉ học phần phải dương: " + them);
        }
        return daCo + them <= TIN_CHI_TOI_DA;
    }
}
