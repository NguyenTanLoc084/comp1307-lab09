namespace EduReg.Core;

/// <summary>
/// Tính học phí theo đặc tả R06:
/// - Đơn giá: 500.000 đ/tín chỉ
/// - Học phần thực hành: nhân 1,2
/// - Diện chính sách: A miễn (0), B giảm 50% (×0,5), C giảm 30% (×0,7), còn lại giữ nguyên.
/// </summary>
public static class HocPhi
{
    public const decimal DonGia = 500_000m;

    public static decimal Tinh(int soTinChi, bool thucHanh, char dien)
    {
        if (soTinChi <= 0)
            throw new ArgumentOutOfRangeException(nameof(soTinChi), soTinChi, "Số tín chỉ phải lớn hơn 0.");

        decimal hp = soTinChi * DonGia;
        if (thucHanh) hp *= 1.2m;

        return dien switch
        {
            'A' => 0m,
            'B' => hp * 0.5m,
            'C' => hp * 0.3m,
            _ => hp
        };
    }
}
