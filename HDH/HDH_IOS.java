import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.ObjectInputStream;

public class HDH_IOS extends HeDieuHanh {
    private String thietbi;
    private String khoUngDung;

    public HDH_IOS() {
        super();
        settenHDH("iOS");
        setnhaPhatTrien("Apple");
        this.khoUngDung = "App Store";
    }

    public HDH_IOS(String phienBan, String kienTruc, String thietbi, String khoUngDung) {
        super("iOS", phienBan, "Apple", kienTruc);
        kiemTraChuoiHopLe(thietbi, "Thiết bị iOS");
        this.thietbi = thietbi;
        kiemTraChuoiHopLe(khoUngDung, "Kho ứng dụng");
        this.khoUngDung = khoUngDung;
    }

    public String getthietbi() {
        return thietbi;
    }

    public void setthietbi(String thietbi) {
        kiemTraChuoiHopLe(thietbi, "Thiết bị iOS");
        this.thietbi = thietbi;
    }

    public String getkhoUngDung() {
        return khoUngDung;
    }

    public void setkhoUngDung(String khoUngDung) {
        kiemTraChuoiHopLe(khoUngDung, "Kho ứng dụng");
        this.khoUngDung = khoUngDung;
    }

    public void taiUngDung(String tenUngDung) throws Exception {
        kiemTraChuoiHopLe(tenUngDung, "Tên ứng dụng");
        String tenVietThuong = tenUngDung.toLowerCase();
        if (tenVietThuong.endsWith(".apk") || tenVietThuong.endsWith(".exe")) {
            throw new Exception("Lỗi tương thích [iOS]: Không thể cài đặt gói tin '" + tenUngDung + "' trên hệ điều hành iOS!");
        }
        System.out.println("[iOS] Đang tải ứng dụng \"" + tenUngDung + "\" từ " + khoUngDung + " (xác thực FaceID)...");
    }

    @Override
    public void hienThiThongTin() {
        System.out.println("=== THÔNG TIN HỆ ĐIỀU HÀNH iOS ===");
        super.hienThiThongTin();
        System.out.println("Thiết bị hỗ trợ: " + thietbi);
        System.out.println("Kho ứng dụng: " + khoUngDung);
    }

    @Override
    public void chayTienTrinh(String tenTienTrinh) throws Exception {
        kiemTraChuoiHopLe(tenTienTrinh, "Tên tiến trình");
        if (tenTienTrinh.toLowerCase().contains("malware")) {
            throw new SecurityException("Cảnh báo bảo mật [iOS]: Sandbox đã chặn tiến trình độc hại '" + tenTienTrinh + "'!");
        }
        System.out.println("[iOS - " + thietbi + "] Đang chạy tiến trình: " + tenTienTrinh + " (cơ chế Sandbox)");
    }

    @Override
    public double capNhatBoNho(int dungLuong) throws Exception {
        if (dungLuong <= 0) {
            throw new IllegalArgumentException("Lỗi bộ nhớ [iOS]: Dung lượng cập nhật phải lớn hơn 0 MB!");
        }
        if (dungLuong > 512000) {
            throw new Exception("Lỗi bộ nhớ [iOS]: Dung lượng " + dungLuong + " MB vượt quá giới hạn lưu trữ thiết bị!");
        }
        double boNhoThucTe = dungLuong * 0.9;
        System.out.println("[iOS] Đã cập nhật bộ nhớ. Dung lượng chiếm dụng thực tế: " + boNhoThucTe + " MB");
        return boNhoThucTe;
    }



    @Override
    public void load(String tenFile) throws Exception {
        File file = new File(tenFile);
        if (!file.exists()) {
            throw new FileNotFoundException("Không tìm thấy file: " + tenFile);
        }
        try (ObjectInputStream ois = new ObjectInputStream(new FileInputStream(file))) {
            Object obj = ois.readObject();
            if (!(obj instanceof HDH_IOS)) {
                throw new ClassCastException("Dữ liệu trong file không phải đối tượng HDH_IOS!");
            }
            HDH_IOS ios = (HDH_IOS) obj;
            settenHDH(ios.gettenHDH());
            setphienBan(ios.getphienBan());
            setnhaPhatTrien(ios.getnhaPhatTrien());
            setkienTruc(ios.getkienTruc());
            setthietbi(ios.getthietbi());
            setkhoUngDung(ios.getkhoUngDung());
            System.out.println("=> Đã tải dữ liệu iOS từ file '" + tenFile + "'!");
        }
    }
}