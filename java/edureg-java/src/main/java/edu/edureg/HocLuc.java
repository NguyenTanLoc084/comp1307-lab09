package edu.edureg;

/**
 * Xếp loại học lực theo điểm trung bình tích lũy (thang 4).
 *
 * Quy tắc:
 *   gpa < 0 hoặc gpa > 4 -> "Không hợp lệ"
 *   gpa >= 3,6        -> "Xuất sắc"
 *   gpa >= 3,2        -> "Giỏi"
 *   gpa >= 2,5        -> "Khá"
 *   gpa >= 2,0        -> "Trung bình"
 *   còn lại           -> "Yếu"
 */
public final class HocLuc {

    private HocLuc() {
    }

    public static String xepLoaiHocLuc(double gpa) {
        // NaN không so sánh được nên phải loại riêng, nếu không sẽ rơi xuống "Yếu".
        if (Double.isNaN(gpa) || gpa < 0 || gpa > 4) {
            return "Không hợp lệ";
        }
        if (gpa >= 3.6) {
            return "Xuất sắc";
        }
        if (gpa >= 3.2) {
            return "Giỏi";
        }
        if (gpa >= 2.5) {
            return "Khá";
        }
        if (gpa >= 2.0) {
            return "Trung bình";
        }
        return "Yếu";
    }
}
