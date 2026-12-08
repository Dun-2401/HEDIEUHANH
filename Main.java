public class Main {
    public static void main(String[] args) {
        System.out.println("--- 1. KIỂM THỬ LUỒNG DỮ LIỆU HỢP LỆ ---");
        try {
            HDH_IOS ios = new HDH_IOS("18.2", "ARM64", "iPhone 16 Pro", "App Store");
            ios.khoiDong();
            ios.hienThiThongTin();
            ios.taiUngDung("Safari");
            ios.chayTienTrinh("FaceTime");
            ios.capNhatBoNho(500);

            System.out.println();

            HDH_ANDROID android = new HDH_ANDROID("15.0", "ARM64-v8a", "Samsung", "Google Play");
            android.khoiDong();
            android.hienThiThongTin();
            android.taiUngDung("Zalo.apk");
            android.chayTienTrinh("Chrome");
            android.capNhatBoNho(500);
        } catch (Exception e) {
            System.err.println("Ngoại lệ bất ngờ: " + e.getMessage());
        }

        System.out.println("\n--- 2. KIỂM THỬ BẮT NGOẠI LỆ (EXCEPTION HANDLING) ---");

        // Tình huống 1: Khởi động khi thiếu thông tin phiên bản (IllegalStateException)
        try {
            HDH_ANDROID androidChuaCauHinh = new HDH_ANDROID();
            androidChuaCauHinh.khoiDong();
        } catch (IllegalStateException e) {
            System.out.println("Đã bắt lỗi khởi động: " + e.getMessage());
        }

        // Tình huống 2: Cập nhật bộ nhớ với dung lượng âm (IllegalArgumentException)
        try {
            HDH_IOS iosTest = new HDH_IOS("18.2", "ARM64", "iPad Pro", "App Store");
            iosTest.capNhatBoNho(-100);
        } catch (IllegalArgumentException e) {
            System.out.println("Đã bắt lỗi tham số: " + e.getMessage());
        } catch (Exception e) {
            System.out.println("Đã bắt lỗi hệ thống: " + e.getMessage());
        }

        // Tình huống 3: Cài sai định dạng ứng dụng lên iOS (Checked Exception)
        try {
            HDH_IOS iosTest = new HDH_IOS("18.2", "ARM64", "iPhone 15", "App Store");
            iosTest.taiUngDung("GameHack.apk");
        } catch (Exception e) {
            System.out.println("Đã bắt lỗi cài đặt: " + e.getMessage());
        }

        // Tình huống 4: Chạy tiến trình độc hại trên Android (SecurityException)
        try {
            HeDieuHanh hdh = new HDH_ANDROID("14.0", "ARM64", "Xiaomi", "Google Play");
            hdh.chayTienTrinh("Trojan_Malware_Service");
        } catch (SecurityException e) {
            System.out.println("Đã bắt lỗi bảo mật: " + e.getMessage());
        } catch (Exception e) {
            System.out.println("Lỗi khác: " + e.getMessage());
        } finally {
            System.out.println("\n=> Hoàn tất kiểm thử ngoại lệ. Chương trình kết thúc an toàn!");
        }
    }
}