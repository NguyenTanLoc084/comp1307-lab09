namespace EduReg.Core;

/// <summary>Tính điểm trung bình có trọng số theo tín chỉ.</summary>
public static class DiemTrungBinh
{
    /// <summary>
    /// DiemTB = Σ(điểm × tín chỉ) / Σ(tín chỉ), làm tròn 2 chữ số thập phân.
    /// Mảng rỗng (hoặc tổng tín chỉ bằng 0) trả 0.
    /// </summary>
    /// <exception cref="ArgumentNullException">Một trong hai mảng là null.</exception>
    /// <exception cref="ArgumentException">Hai mảng khác độ dài.</exception>
    /// <exception cref="ArgumentOutOfRangeException">Có số tín chỉ âm.</exception>
    public static double TinhDiemTB(double[] diem, int[] tinChi)
    {
        ArgumentNullException.ThrowIfNull(diem);
        ArgumentNullException.ThrowIfNull(tinChi);
        if (diem.Length != tinChi.Length)
            throw new ArgumentException(
                $"Số điểm ({diem.Length}) và số tín chỉ ({tinChi.Length}) phải bằng nhau.");

        if (diem.Length == 0) return 0;

        double tongDiem = 0;
        int tongTinChi = 0;
        for (int i = 0; i < diem.Length; i++)
        {
            if (tinChi[i] < 0)
                throw new ArgumentOutOfRangeException(nameof(tinChi), tinChi[i], "Số tín chỉ không được âm.");
            tongDiem += diem[i] * tinChi[i];
            tongTinChi += tinChi[i];
        }

        if (tongTinChi == 0) return 0;
        return Math.Round(tongDiem / tongTinChi, 2, MidpointRounding.AwayFromZero);
    }
}
