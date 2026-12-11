using System.Globalization;
using EduReg.Core;

namespace EduReg.Tests;

/// <summary>
/// Thực hành 9.2 – Bộ kiểm thử NUnit 4 cho HocPhi (HP01–HP10 và 20 dòng từ hoc-phi.csv).
/// </summary>
[TestFixture]
public class HocPhiTests
{
    [TestCase(3, false, 'N', 1_500_000, TestName = "HP01_LyThuyet_DienN")]
    [TestCase(3, true,  'N', 1_800_000, TestName = "HP02_ThucHanh_DienN")]
    [TestCase(3, false, 'A',         0, TestName = "HP03_LyThuyet_DienA_Mien")]
    [TestCase(3, false, 'B',   750_000, TestName = "HP04_LyThuyet_DienB_Giam50")]
    [TestCase(3, true,  'C', 1_260_000, TestName = "HP05_ThucHanh_DienC_Giam30")]
    [TestCase(1, false, 'N',   500_000, TestName = "HP06_BienDuoi_1TinChi")]
    [TestCase(4, true,  'A',         0, TestName = "HP07_ThucHanh_DienA_Mien")]
    public void Tinh_DuLieuHopLe(int tc, bool th, char dien, decimal mongDoi)
    {
        Assert.That(HocPhi.Tinh(tc, th, dien), Is.EqualTo(mongDoi));
    }

    [TestCase(0,  TestName = "HP08_BienKhongHopLe_0TinChi")]
    [TestCase(-2, TestName = "HP09_TinChiAm")]
    public void Tinh_TinChiKhongDuong_NemNgoaiLe(int tc)
    {
        Assert.Throws<ArgumentOutOfRangeException>(() => HocPhi.Tinh(tc, false, 'N'));
    }

    [Test]
    [Category("CanXacNhan")]
    public void HP10_MaDienChuThuong_KhongGiam()
    {
        // Đặc tả chỉ ghi 'A','B','C' viết hoa; 'b' rơi vào nhánh mặc định (cần xác nhận nghiệp vụ).
        Assert.That(HocPhi.Tinh(3, false, 'b'), Is.EqualTo(1_500_000m));
    }

    public static IEnumerable<TestCaseData> DuLieuCsv()
    {
        string path = Path.Combine(TestContext.CurrentContext.TestDirectory, "hoc-phi.csv");
        int idx = 0;
        foreach (string line in File.ReadLines(path).Skip(1))
        {
            if (string.IsNullOrWhiteSpace(line)) continue;
            idx++;
            string[] p = line.Split(',');
            int tc = int.Parse(p[0], CultureInfo.InvariantCulture);
            bool th = bool.Parse(p[1]);
            char dien = p[2].Trim()[0];
            decimal mongDoi = decimal.Parse(p[3], CultureInfo.InvariantCulture);
            yield return new TestCaseData(tc, th, dien, mongDoi)
                .SetName($"CSV_{idx:D2}_TC{tc}_TH{th}_Dien{dien}");
        }
    }

    [TestCaseSource(nameof(DuLieuCsv))]
    public void Tinh_TuTepCsv_KhopDacTaR06(int tc, bool th, char dien, decimal mongDoi)
    {
        Assert.That(HocPhi.Tinh(tc, th, dien), Is.EqualTo(mongDoi));
    }
}
