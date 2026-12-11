using EduReg.Core;

namespace EduReg.Tests;

/// <summary>
/// Bài 9.4 – Kiểm thử NUnit 4 cho DiemTrungBinh.TinhDiemTB.
/// Công thức: DiemTB = Σ(điểm × tín chỉ) / Σ(tín chỉ), làm tròn 2 chữ số; mảng rỗng trả 0.
/// Kết quả mong đợi được tính tay (ghi trong chú thích), không lấy từ kết quả chạy của hàm.
/// </summary>
[TestFixture]
public class DiemTrungBinhTests
{
    private const double DungSai = 1e-9;

    // ---------- Kiểm thử vòng lặp: 0 – 1 – 2 – nhiều phần tử ----------

    [Test]
    public void TinhDiemTB_MangRong_TraVeKhong()
    {
        // Arrange
        double[] diem = Array.Empty<double>();
        int[] tinChi = Array.Empty<int>();
        // Act
        double kq = DiemTrungBinh.TinhDiemTB(diem, tinChi);
        // Assert: vòng lặp chạy 0 lần
        Assert.That(kq, Is.EqualTo(0).Within(DungSai));
    }

    [Test]
    public void TinhDiemTB_MotPhanTu_BangChinDiemDo()
    {
        // 8,5 × 3 / 3 = 8,5
        double kq = DiemTrungBinh.TinhDiemTB(new[] { 8.5 }, new[] { 3 });
        Assert.That(kq, Is.EqualTo(8.5).Within(DungSai));
    }

    [Test]
    public void TinhDiemTB_HaiPhanTu_CoTrongSoTheoTinChi()
    {
        // (8×3 + 6×2) / (3+2) = 36 / 5 = 7,2
        double kq = DiemTrungBinh.TinhDiemTB(new[] { 8.0, 6.0 }, new[] { 3, 2 });
        Assert.That(kq, Is.EqualTo(7.2).Within(DungSai));
    }

    [Test]
    public void TinhDiemTB_NhieuPhanTu_CoTrongSoTheoTinChi()
    {
        // (7×3 + 8×2 + 9×4 + 6,5×3 + 10×2) / (3+2+4+3+2)
        // = (21 + 16 + 36 + 19,5 + 20) / 14 = 112,5 / 14 = 8,0357… → 8,04
        double[] diem = { 7, 8, 9, 6.5, 10 };
        int[] tinChi = { 3, 2, 4, 3, 2 };
        double kq = DiemTrungBinh.TinhDiemTB(diem, tinChi);
        Assert.That(kq, Is.EqualTo(8.04).Within(DungSai));
    }

    // ---------- Làm tròn 2 chữ số và so sánh double có dung sai ----------

    [TestCase(new[] { 7.0, 8.0, 8.0 }, new[] { 1, 1, 1 }, 7.67)]   // 23/3 = 7,6666… → 7,67 (làm tròn lên)
    [TestCase(new[] { 7.0, 7.0, 8.0 }, new[] { 1, 1, 1 }, 7.33)]   // 22/3 = 7,3333… → 7,33 (làm tròn xuống)
    [TestCase(new[] { 5.0, 5.0 }, new[] { 4, 4 }, 5.0)]            // mọi điểm bằng nhau → TB bằng điểm đó
    [TestCase(new[] { 10.0, 0.0 }, new[] { 1, 3 }, 2.5)]           // 10 / 4 = 2,5 (môn 0 điểm kéo trung bình xuống)
    [TestCase(new[] { 9.0, 4.0 }, new[] { 0, 3 }, 4.0)]            // môn 0 tín chỉ không ảnh hưởng: 12/3 = 4
    public void TinhDiemTB_LamTron2ChuSo(double[] diem, int[] tinChi, double mongDoi)
    {
        double kq = DiemTrungBinh.TinhDiemTB(diem, tinChi);
        Assert.That(kq, Is.EqualTo(mongDoi).Within(DungSai));
    }

    [Test]
    public void TinhDiemTB_KetQuaChiCoToiDa2ChuSoThapPhan()
    {
        double kq = DiemTrungBinh.TinhDiemTB(new[] { 7.0, 8.0, 8.0 }, new[] { 1, 1, 1 });
        // Làm tròn lại 2 chữ số không làm đổi giá trị ⇒ kết quả đã được làm tròn
        Assert.That(Math.Round(kq, 2), Is.EqualTo(kq).Within(DungSai));
    }

    [Test]
    public void TinhDiemTB_TongTinChiBangKhong_TraVeKhong()
    {
        // Không có tín chỉ nào để tính trọng số: quy ước trả 0 (tránh chia cho 0 → NaN)
        double kq = DiemTrungBinh.TinhDiemTB(new[] { 8.0, 9.0 }, new[] { 0, 0 });
        Assert.That(kq, Is.EqualTo(0).Within(DungSai));
    }

    // ---------- Dữ liệu không hợp lệ ----------

    [Test]
    public void TinhDiemTB_DiemDaiHonTinChi_NemArgumentException()
    {
        Assert.Throws<ArgumentException>(
            () => DiemTrungBinh.TinhDiemTB(new[] { 8.0, 7.0, 6.0 }, new[] { 3, 2 }));
    }

    [Test]
    public void TinhDiemTB_TinChiDaiHonDiem_NemArgumentException()
    {
        Assert.Throws<ArgumentException>(
            () => DiemTrungBinh.TinhDiemTB(new[] { 8.0 }, new[] { 3, 2 }));
    }

    [Test]
    public void TinhDiemTB_MotMangRongMotMangKhong_NemArgumentException()
    {
        Assert.Throws<ArgumentException>(
            () => DiemTrungBinh.TinhDiemTB(Array.Empty<double>(), new[] { 3 }));
    }

    [Test]
    public void TinhDiemTB_MangNull_NemArgumentNullException()
    {
        Assert.Throws<ArgumentNullException>(() => DiemTrungBinh.TinhDiemTB(null!, new[] { 3 }));
        Assert.Throws<ArgumentNullException>(() => DiemTrungBinh.TinhDiemTB(new[] { 8.0 }, null!));
    }

    [Test]
    public void TinhDiemTB_TinChiAm_NemArgumentOutOfRangeException()
    {
        Assert.Throws<ArgumentOutOfRangeException>(
            () => DiemTrungBinh.TinhDiemTB(new[] { 8.0, 7.0 }, new[] { 3, -1 }));
    }
}
