import java.util.Scanner;

public class Mainconsole {
    private static void kiemThuNgoaiLe() {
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


    public static void main(String[] args) {
        kiemThuNgoaiLe();
        try (Scanner scanner = new Scanner(System.in)) {
            mainConsole(scanner);
        }
    }
    public static void mainConsole(Scanner scanner) {
        Management quanLy = new Management();

        // Nạp sẵn 2 dữ liệu mẫu ban đầu
        quanLy.them(new HDH_IOS("18.2", "ARM64", "iPhone 16 Pro", "App Store"));
        quanLy.them(new HDH_ANDROID("15.0", "ARM64-v8a", "Samsung", "Google Play"));

        int chon = -1;
        do {
            System.out.println("\n================ MENU QUẢN LÝ HỆ ĐIỀU HÀNH ================");
            System.out.println("1. Nhập mới danh sách hệ điều hành (nhapDS)");
            System.out.println("2. Thêm một hệ điều hành vào danh sách (them)");
            System.out.println("3. Xóa một hệ điều hành theo STT (xoa)");
            System.out.println("4. In danh sách hệ điều hành (inDS)");
            System.out.println("5. Ghi danh sách ra file nhị phân (ghiFileNhiPhan)");
            System.out.println("6. Đọc danh sách từ file nhị phân (docFileNhiPhan)");
            System.out.println("7. Ghi danh sách ra file văn bản (ghiFileVanBan)");
            System.out.println("8. Đọc danh sách từ file văn bản (docFileVanBan)");
            System.out.println("9. Tải dữ liệu từ file tùy chọn (taiFile)");
            System.out.println("0. Quay lại menu chính");
            System.out.println("===========================================================");
            System.out.print("Chọn chức năng (0-9): ");

            try {
                chon = Integer.parseInt(scanner.nextLine().trim());
                switch (chon) {
                    case 1 -> {
                        quanLy.nhapDS();
                    }
                    case 2 -> {
                        quanLy.them(quanLy.nhapMotDoiTuong());
                    }
                    case 3 -> {
                        quanLy.inDS();
                        System.out.print("Nhập số thứ tự (STT) cần xóa: ");
                        int stt = Integer.parseInt(scanner.nextLine().trim());
                        quanLy.xoa(stt);
                    }
                    case 4 -> {
                        quanLy.inDS();
                    }
                    case 5 -> {
                        quanLy.ghiFileNhiPhan("hedieuhanh.dat");
                    }
                    case 6 -> {
                        quanLy.docFileNhiPhan("hedieuhanh.dat");
                    }
                    case 7 -> {
                        quanLy.ghiFileVanBan("hedieuhanh.txt");
                    }
                    case 8 -> {
                        quanLy.docFileVanBan("hedieuhanh.txt");
                    }
                    case 9 -> {
                        quanLy.taiFile();
                    }
                    case 0 -> {
                        System.out.println("Đang quay lại menu chính...");
                    }
                    default -> {
                        System.out.println("Vui lòng chọn số từ 0 đến 9!");
                    }
                }
            } catch (NumberFormatException e) {
                System.out.println("Lỗi: Vui lòng nhập một số nguyên!");
            } catch (Exception e) {
                System.out.println("Thông báo lỗi: " + e.getMessage());
            }
        } while (chon != 0);
    }
}