import java.io.*;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class Management implements IManagement {
    private List<HeDieuHanh> danhSachHDH;
    private final Scanner scanner;

    public Management() {
        this.danhSachHDH = new ArrayList<>();
        this.scanner = new Scanner(System.in, StandardCharsets.UTF_8);
    }

    public HeDieuHanh nhapMotDoiTuong() throws Exception {
        System.out.print("Chọn loại hệ điều hành (1 - iOS | 2 - Android): ");
        int loai = Integer.parseInt(scanner.nextLine().trim());

        System.out.print("Nhập phiên bản: ");
        String phienBan = scanner.nextLine();

        System.out.print("Nhập kiến trúc (VD: ARM64): ");
        String kienTruc = scanner.nextLine();

        switch (loai) {
            case 1:
                System.out.print("Nhập thiết bị hỗ trợ (VD: iPhone 16 Pro): ");
                String thietBi = scanner.nextLine();
                System.out.print("Nhập kho ứng dụng (VD: App Store): ");
                String khoUngDungIOS = scanner.nextLine();
                return new HDH_IOS(phienBan, kienTruc, thietBi, khoUngDungIOS);
            case 2:
                System.out.print("Nhập hãng sản xuất (VD: Samsung): ");
                String hangSanXuat = scanner.nextLine();
                System.out.print("Nhập kho ứng dụng (VD: Google Play): ");
                String khoUngDungAndroid = scanner.nextLine();
                return new HDH_ANDROID(phienBan, kienTruc, hangSanXuat, khoUngDungAndroid);
            default:
                throw new IllegalArgumentException("Lựa chọn không hợp lệ (chỉ nhập 1 hoặc 2)!");
        }
    }

    @Override
    public void nhapDS() {
        try {
            System.out.print("Nhập số lượng hệ điều hành muốn tạo mới: ");
            int n = Integer.parseInt(scanner.nextLine().trim());
            if (n <= 0) {
                throw new IllegalArgumentException("Số lượng phần tử phải lớn hơn 0!");
            }

            danhSachHDH.clear();
            for (int i = 0; i < n; i++) {
                System.out.println("\n--- Nhập hệ điều hành thứ " + (i + 1) + " ---");
                danhSachHDH.add(nhapMotDoiTuong());
            }
            System.out.println("=> Đã nhập mới " + danhSachHDH.size() + " hệ điều hành!");
        } catch (NumberFormatException e) {
            System.out.println("Lỗi nhập liệu: Vui lòng nhập số nguyên!");
        } catch (Exception e) {
            System.out.println("Lỗi khi nhập danh sách: " + e.getMessage());
        }
    }

    @Override
    public void them(HeDieuHanh hdh) {
        if (hdh == null) {
            throw new IllegalArgumentException("Đối tượng thêm vào không được rỗng!");
        }
        danhSachHDH.add(hdh);
        System.out.println("=> Đã thêm " + hdh.gettenHDH() + " (" + hdh.getphienBan() + ") vào danh sách!");
    }

    @Override
    public boolean xoa(int viTri) {
        int index = viTri - 1;
        if (index < 0 || index >= danhSachHDH.size()) {
            System.out.println("Lỗi: Vị trí xóa không tồn tại!");
            return false;
        }
        HeDieuHanh daXoa = danhSachHDH.remove(index);
        System.out.println("=> Đã xóa: " + daXoa.gettenHDH() + " - Phiên bản: " + daXoa.getphienBan());
        return true;
    }

    @Override
    public void inDS() {
        if (danhSachHDH.isEmpty()) {
            System.out.println("Danh sách hệ điều hành hiện đang trống!");
            return;
        }
        System.out.println("\n================ DANH SÁCH HỆ ĐIỀU HÀNH (" + danhSachHDH.size() + ") ================");
        for (int i = 0; i < danhSachHDH.size(); i++) {
            System.out.println("STT #" + (i + 1));
            danhSachHDH.get(i).hienThiThongTin();
            System.out.println("----------------------------------------------------");
        }
    }

    @Override
    public void ghiFileNhiPhan(String tenFile) throws Exception {
        if (tenFile == null || tenFile.trim().isEmpty()) {
            throw new IllegalArgumentException("Tên file không được để trống!");
        }
        try (ObjectOutputStream oos = new ObjectOutputStream(new FileOutputStream(tenFile))) {
            oos.writeObject(danhSachHDH);
            System.out.println("=> Đã ghi danh sách ra file nhị phân '" + tenFile + "' thành công!");
        }
    }

    @SuppressWarnings("unchecked")
    @Override
    public void docFileNhiPhan(String tenFile) throws Exception {
        if (tenFile == null || tenFile.trim().isEmpty()) {
            throw new IllegalArgumentException("Tên file không được để trống!");
        }
        File file = new File(tenFile);
        if (!file.exists()) {
            throw new FileNotFoundException("Không tìm thấy file nhị phân: " + tenFile);
        }
        try (ObjectInputStream ois = new ObjectInputStream(new FileInputStream(file))) {
            this.danhSachHDH = (List<HeDieuHanh>) ois.readObject();
            System.out.println("=> Đã đọc " + danhSachHDH.size() + " đối tượng từ file nhị phân '" + tenFile + "'!");
        }
    }

    @Override
    public void ghiFileVanBan(String tenFile) throws Exception {
        if (tenFile == null || tenFile.trim().isEmpty()) {
            throw new IllegalArgumentException("Tên file không được để trống!");
        }
        try (BufferedWriter writer = new BufferedWriter(
                new OutputStreamWriter(new FileOutputStream(tenFile), StandardCharsets.UTF_8))) {
            for (HeDieuHanh hdh : danhSachHDH) {
                if (hdh instanceof HDH_IOS) {
                    HDH_IOS ios = (HDH_IOS) hdh;
                    writer.write(String.join("|",
                            "IOS",
                            ios.getphienBan(),
                            ios.getkienTruc(),
                            ios.getthietbi(),
                            ios.getkhoUngDung()));
                } else if (hdh instanceof HDH_ANDROID) {
                    HDH_ANDROID android = (HDH_ANDROID) hdh;
                    writer.write(String.join("|",
                            "ANDROID",
                            android.getphienBan(),
                            android.getkienTruc(),
                            android.gethangSanXuat(),
                            android.getkhoUngDung()));
                }
                writer.newLine();
            }
            System.out.println("=> Đã ghi danh sách ra file văn bản '" + tenFile + "' thành công!");
        }
    }

    @Override
    public void docFileVanBan(String tenFile) throws Exception {
        if (tenFile == null || tenFile.trim().isEmpty()) {
            throw new IllegalArgumentException("Tên file không được để trống!");
        }
        File file = new File(tenFile);
        if (!file.exists()) {
            throw new FileNotFoundException("Không tìm thấy file văn bản: " + tenFile);
        }

        List<HeDieuHanh> danhSachTam = new ArrayList<>();
        try (BufferedReader reader = new BufferedReader(
                new InputStreamReader(new FileInputStream(file), StandardCharsets.UTF_8))) {
            String line;
            int dong = 0;
            while ((line = reader.readLine()) != null) {
                dong++;
                if (line.trim().isEmpty()) continue;

                String[] parts = line.split("\\|");
                if (parts.length != 5) {
                    throw new IOException("Sai định dạng dữ liệu tại dòng " + dong + ": " + line);
                }

                String loai = parts[0].trim().toUpperCase();
                if ("IOS".equals(loai)) {
                    danhSachTam.add(new HDH_IOS(parts[1], parts[2], parts[3], parts[4]));
                } else if ("ANDROID".equals(loai)) {
                    danhSachTam.add(new HDH_ANDROID(parts[1], parts[2], parts[3], parts[4]));
                } else {
                    throw new IOException("Loại hệ điều hành không xác định tại dòng " + dong + ": " + loai);
                }
            }
        }
        this.danhSachHDH = danhSachTam;
        System.out.println("=> Đã đọc " + danhSachHDH.size() + " đối tượng từ file văn bản '" + tenFile + "'!");
    }

    @Override
    public void taiFile() throws Exception {
        System.out.print("Chọn định dạng file cần tải (1 - File nhị phân .dat | 2 - File văn bản .txt): ");
        int loaiFile = Integer.parseInt(scanner.nextLine().trim());

        switch (loaiFile) {
            case 1 -> {
                System.out.print("Nhập tên file nhị phân (nhấn Enter để dùng 'hedieuhanh.dat'): ");
                String tenFileNhiPhan = scanner.nextLine().trim();
                if (tenFileNhiPhan.isEmpty()) tenFileNhiPhan = "hedieuhanh.dat";
                docFileNhiPhan(tenFileNhiPhan);
            }
            case 2 -> {
                System.out.print("Nhập tên file văn bản (nhấn Enter để dùng 'hedieuhanh.txt'): ");
                String tenFileVanBan = scanner.nextLine().trim();
                if (tenFileVanBan.isEmpty()) tenFileVanBan = "hedieuhanh.txt";
                docFileVanBan(tenFileVanBan);
            }
            default -> throw new IllegalArgumentException("Lựa chọn định dạng file không hợp lệ!");
        }
    }
}