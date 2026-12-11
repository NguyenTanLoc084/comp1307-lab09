package edu.edureg;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;
import org.junit.jupiter.params.provider.ValueSource;

/**
 * Bài 9.3 – Kiểm thử đơn vị HocLuc.xepLoaiHocLuc bằng JUnit 5.
 * Dữ liệu EP/BVA tính từ quy tắc xếp loại (không lấy từ kết quả chạy của mã).
 */
class HocLucTest {

    /** Biên 0 và 4 (hợp lệ), các biên 2,0 / 2,5 / 3,2 / 3,6 (hai phía mỗi biên). */
    @ParameterizedTest(name = "[{index}] GPA {0} -> {1}")
    @DisplayName("Giá trị biên (BVA) của các mức học lực")
    @CsvSource({
            // --- biên dưới của thang điểm: 0 (hợp lệ) ---
            "0.0,  Yếu",
            "0.01, Yếu",
            // --- biên 2,0: Yếu | Trung bình ---
            "1.99, Yếu",
            "2.0,  Trung bình",
            "2.01, Trung bình",
            // --- biên 2,5: Trung bình | Khá ---
            "2.49, Trung bình",
            "2.5,  Khá",
            "2.51, Khá",
            // --- biên 3,2: Khá | Giỏi ---
            "3.19, Khá",
            "3.2,  Giỏi",
            "3.21, Giỏi",
            // --- biên 3,6: Giỏi | Xuất sắc ---
            "3.59, Giỏi",
            "3.6,  Xuất sắc",
            "3.61, Xuất sắc",
            // --- biên trên của thang điểm: 4 (hợp lệ) ---
            "3.99, Xuất sắc",
            "4.0,  Xuất sắc"
    })
    void xepLoai_taiCacBien(double gpa, String mongDoi) {
        // Act
        String thucTe = HocLuc.xepLoaiHocLuc(gpa);
        // Assert
        assertEquals(mongDoi, thucTe);
    }

    /** Một giá trị đại diện cho mỗi lớp tương đương hợp lệ. */
    @ParameterizedTest(name = "[{index}] GPA {0} -> {1}")
    @DisplayName("Lớp tương đương hợp lệ (EP)")
    @CsvSource({
            "1.0, Yếu",
            "2.2, Trung bình",
            "2.8, Khá",
            "3.4, Giỏi",
            "3.8, Xuất sắc"
    })
    void xepLoai_giaTriDaiDien(double gpa, String mongDoi) {
        assertEquals(mongDoi, HocLuc.xepLoaiHocLuc(gpa));
    }

    /** Giá trị ngoài đoạn [0; 4]: sát biên (-0,01; 4,01) và xa biên. */
    @ParameterizedTest(name = "[{index}] GPA {0} -> Không hợp lệ")
    @DisplayName("Giá trị không hợp lệ")
    @CsvSource({
            "-0.01, Không hợp lệ",
            "4.01,  Không hợp lệ",
            "-1.0,  Không hợp lệ",
            "5.0,   Không hợp lệ",
            "10.0,  Không hợp lệ",
            "-100,  Không hợp lệ"
    })
    void xepLoai_khongHopLe(double gpa, String mongDoi) {
        assertEquals(mongDoi, HocLuc.xepLoaiHocLuc(gpa));
    }

    /** NaN và vô cực cũng không phải điểm hợp lệ. */
    @ParameterizedTest(name = "[{index}] GPA {0} -> Không hợp lệ")
    @DisplayName("Giá trị đặc biệt: NaN, vô cực")
    @ValueSource(doubles = {Double.NaN, Double.POSITIVE_INFINITY, Double.NEGATIVE_INFINITY})
    void xepLoai_giaTriDacBiet(double gpa) {
        assertEquals("Không hợp lệ", HocLuc.xepLoaiHocLuc(gpa));
    }
}
