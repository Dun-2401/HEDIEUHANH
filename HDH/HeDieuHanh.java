import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;

public abstract class HeDieuHanh implements IAction {
    private String tenHDH;
    private String phienBan;
    private String nhaPhatTrien;
    private String kienTruc;

    public HeDieuHanh() {
    }

    public HeDieuHanh(String tenHDH, String phienBan, String nhaPhatTrien, String kienTruc) {
        kiemTraChuoiHopLe(tenHDH, "Tên hệ điều hành");
        kiemTraChuoiHopLe(phienBan, "Phiên bản");
        kiemTraChuoiHopLe(nhaPhatTrien, "Nhà phát triển");
        kiemTraChuoiHopLe(kienTruc, "Kiến trúc");

        this.tenHDH = tenHDH;
        this.phienBan = phienBan;
        this.nhaPhatTrien = nhaPhatTrien;
        this.kienTruc = kienTruc;
    }

    // Hàm tiện ích kiểm tra chuỗi rỗng dùng chung cho lớp cha và lớp con
    protected final void kiemTraChuoiHopLe(String giaTri, String tenTruong) {
        if (giaTri == null || giaTri.trim().isEmpty()) {
            throw new IllegalArgumentException("Lỗi dữ liệu: " + tenTruong + " không được để trống!");
        }
    }

    public String gettenHDH() {
        return tenHDH;
    }

    public void settenHDH(String tenHDH) {
        kiemTraChuoiHopLe(tenHDH, "Tên hệ điều hành");
        this.tenHDH = tenHDH;
    }

    public String getphienBan() {
        return phienBan;
    }

    public void setphienBan(String phienBan) {
        kiemTraChuoiHopLe(phienBan, "Phiên bản");
        this.phienBan = phienBan;
    }

    public String getnhaPhatTrien() {
        return nhaPhatTrien;
    }

    public void setnhaPhatTrien(String nhaPhatTrien) {
        kiemTraChuoiHopLe(nhaPhatTrien, "Nhà phát triển");
        this.nhaPhatTrien = nhaPhatTrien;
    }

    public String getkienTruc() {
        return kienTruc;
    }

    public void setkienTruc(String kienTruc) {
        kiemTraChuoiHopLe(kienTruc, "Kiến trúc");
        this.kienTruc = kienTruc;
    }

    public void khoiDong() {
        if (tenHDH == null || phienBan == null) {
            throw new IllegalStateException("Lỗi khởi động: Chưa thiết lập đầy đủ tên HĐH hoặc phiên bản!");
        }
        System.out.println("Đang khởi động hệ điều hành " + tenHDH + " (phiên bản " + phienBan + ")...");
    }

    public void hienThiThongTin() {
        System.out.println("Tên HĐH: " + tenHDH);
        System.out.println("Phiên bản: " + phienBan);
        System.out.println("Nhà phát triển: " + nhaPhatTrien);
        System.out.println("Kiến trúc: " + kienTruc);
    }



    @Override
    public void save(String tenFile) throws Exception {
        kiemTraChuoiHopLe(tenFile, "Tên file lưu");
        try (ObjectOutputStream oos = new ObjectOutputStream(new FileOutputStream(tenFile))) {
            oos.writeObject(this);
            System.out.println("=> Đã lưu đối tượng " + tenHDH + " ra file '" + tenFile + "'!");
        }
    }

    @Override
    public void load(String tenFile) throws Exception {
        kiemTraChuoiHopLe(tenFile, "Tên file đọc");
        File file = new File(tenFile);
        if (!file.exists()) {
            throw new FileNotFoundException("Không tìm thấy file: " + tenFile);
        }
        try (ObjectInputStream ois = new ObjectInputStream(new FileInputStream(file))) {
            HeDieuHanh obj = (HeDieuHanh) ois.readObject();
            this.tenHDH = obj.tenHDH;
            this.phienBan = obj.phienBan;
            this.nhaPhatTrien = obj.nhaPhatTrien;
            this.kienTruc = obj.kienTruc;
        }
    }
    @Override
    public abstract void chayTienTrinh(String tenTienTrinh) throws Exception;

    @Override
    public abstract double capNhatBoNho(int dungLuong) throws Exception;
}