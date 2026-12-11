using EduReg.Core;

namespace EduReg.Tests;

/// <summary>
/// Thực hành 9.4 – Bộ kiểm thử NUnit 4 do AI sinh theo prompt mẫu từ đặc tả R06.
/// Đặc tả R06: 500.000 đ/tín chỉ; thực hành ×1,2; diện A miễn (0), B -50%, C -30%, còn lại giữ nguyên.
/// </summary>
[TestFixture]
public class HocPhiAiTests
{
    // Công thức chung:
    //   hpCoBan = soTinChi * 500_000
    //   hpSauTH = thucHanh ? hpCoBan * 1.2 : hpCoBan
    //   ketQua  = A -> 0; B -> hpSauTH * 0.5; C -> hpSauTH * 0.7; khac -> hpSauTH

    [TestCase(1,  false, 'N',   500_000, TestName = "AI01_BienDuoi_1TinChi_LyThuyet_DienN")]      // 1 * 500k = 500k
    [TestCase(3,  false, 'N', 1_500_000, TestName = "AI02_LyThuyet_DienN")]                       // 3 * 500k = 1.500k
    [TestCase(3,  true,  'N', 1_800_000, TestName = "AI03_ThucHanh_DienN")]                       // 3 * 500k * 1,2 = 1.800k
    [TestCase(3,  false, 'A',         0, TestName = "AI04_LyThuyet_DienA_Mien")]                  // miễn 100% = 0
    [TestCase(4,  true,  'A',         0, TestName = "AI05_ThucHanh_DienA_Mien")]                  // 4 * 500k * 1,2 * 0 = 0
    [TestCase(3,  false, 'B',   750_000, TestName = "AI06_LyThuyet_DienB_Giam50")]                // 3 * 500k * 0,5 = 750k
    [TestCase(3,  true,  'B',   900_000, TestName = "AI07_ThucHanh_DienB_Giam50")]                // 3 * 500k * 1,2 * 0,5 = 900k
    [TestCase(3,  false, 'C', 1_050_000, TestName = "AI08_LyThuyet_DienC_Giam30")]                // 3 * 500k * 0,7 = 1.050k
    [TestCase(3,  true,  'C', 1_260_000, TestName = "AI09_ThucHanh_DienC_Giam30")]                // 3 * 500k * 1,2 * 0,7 = 1.260k
    [TestCase(25, true,  'N', 15_000_000, TestName = "AI10_BienTren25TinChi_ThucHanh")]           // 25 * 500k * 1,2 = 15.000k
    [TestCase(3,  false, 'X', 1_500_000, TestName = "AI11_MaDienKhac_KhongGiam")]                 // diện không thuộc A/B/C -> giữ nguyên
    [TestCase(3,  false, 'a', 1_500_000, TestName = "AI12_MaDienChuThuong_KhongGiam")]            // 'a' != 'A' -> giữ nguyên (cần làm rõ đặc tả)
    public void Tinh_DuLieuHopLe_KhopDacTaR06(int soTinChi, bool thucHanh, char dien, decimal mongDoi)
    {
        // Arrange – dữ liệu từ [TestCase]
        // Act
        decimal thucTe = HocPhi.Tinh(soTinChi, thucHanh, dien);
        // Assert
        Assert.That(thucTe, Is.EqualTo(mongDoi));
    }

    [TestCase(0,    TestName = "AI13_BienKhongHopLe_0TinChi")]
    [TestCase(-1,   TestName = "AI14_BienKhongHopLe_Am1TinChi")]
    [TestCase(-10,  TestName = "AI15_KhongHopLe_TinChiAmLon")]
    public void Tinh_SoTinChiKhongDuong_NemArgumentOutOfRangeException(int soTinChi)
    {
        // Arrange & Act & Assert
        Assert.Throws<ArgumentOutOfRangeException>(() => HocPhi.Tinh(soTinChi, false, 'N'));
    }
}
