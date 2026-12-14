import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.ObjectInputStream;

public class HDH_ANDROID extends HeDieuHanh {
    private String hangSanXuat;
    private String khoUngDung;

    public HDH_ANDROID() {
        super();
        settenHDH("Android");
        setnhaPhatTrien("Google");
        this.khoUngDung = "Google Play";
    }

    public HDH_ANDROID(String phienBan, String kienTruc, String hangSanXuat, String khoUngDung) {
        super("Android", phienBan, "Google", kienTruc);
        kiemTraChuoiHopLe(hangSanXuat, "Hãng sản xuất");
        kiemTraChuoiHopLe(khoUngDung, "Kho ứng dụng");
        this.hangSanXuat = hangSanXuat;
        this.khoUngDung = khoUngDung;
    }

    public String gethangSanXuat() {
        return hangSanXuat;
    }

    public void sethangSanXuat(String hangSanXuat) {
        kiemTraChuoiHopLe(hangSanXuat, "Hãng sản xuất");
        this.hangSanXuat = hangSanXuat;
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
        if (tenVietThuong.endsWith(".ipa") || tenVietThuong.endsWith(".exe")) {
            throw new Exception("Lỗi tương thích [Android]: Không hỗ trợ cài đặt tệp '" + tenUngDung + "' trên Android!");
        }
        System.out.println("[Android - " + hangSanXuat + "] Đang tải và cài đặt ứng dụng \"" + tenUngDung + "\" từ " + khoUngDung + "...");
    }

    @Override
    public void hienThiThongTin() {
        System.out.println("=== THÔNG TIN HỆ ĐIỀU HÀNH ANDROID ===");
        super.hienThiThongTin();
        System.out.println("Hãng sản xuất: " + hangSanXuat);
        System.out.println("Kho ứng dụng: " + khoUngDung);
    }

    @Override
    public void chayTienTrinh(String tenTienTrinh) throws Exception {
        kiemTraChuoiHopLe(tenTienTrinh, "Tên tiến trình");
        if (tenTienTrinh.toLowerCase().contains("malware")) {
            throw new SecurityException("Cảnh báo bảo mật [Android]: Google Play Protect đã chặn tiến trình '" + tenTienTrinh + "'!");
        }
        System.out.println("[Android - " + hangSanXuat + "] Đang chạy tiến trình đa nhiệm: " + tenTienTrinh);
    }

    @Override
    public double capNhatBoNho(int dungLuong) throws Exception {
        if (dungLuong <= 0) {
            throw new IllegalArgumentException("Lỗi bộ nhớ [Android]: Dung lượng cấp phát phải lớn hơn 0 MB!");
        }
        if (dungLuong > 512000) {
            throw new Exception("Lỗi bộ nhớ [Android]: Dung lượng " + dungLuong + " MB vượt quá bộ nhớ khả dụng!");
        }
        double boNhoThucTe = dungLuong * 1.05;
        System.out.println("[Android] Đã cấp phát bộ nhớ. Tổng dung lượng sử dụng: " + boNhoThucTe + " MB");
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
            if (!(obj instanceof HDH_ANDROID)) {
                throw new ClassCastException("Dữ liệu trong file không phải đối tượng HDH_ANDROID!");
            }
            HDH_ANDROID android = (HDH_ANDROID) obj;
            settenHDH(android.gettenHDH());
            setphienBan(android.getphienBan());
            setnhaPhatTrien(android.getnhaPhatTrien());
            setkienTruc(android.getkienTruc());
            sethangSanXuat(android.gethangSanXuat());
            setkhoUngDung(android.getkhoUngDung());
            System.out.println("=> Đã tải dữ liệu Android từ file '" + tenFile + "'!");
        }
    }
}