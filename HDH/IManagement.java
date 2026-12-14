public interface IManagement {
    void nhapDS();
    void them(HeDieuHanh hdh);
    boolean xoa(int viTri);
    void inDS();
    void ghiFileNhiPhan(String tenFile) throws Exception;
    void docFileNhiPhan(String tenFile) throws Exception;
    void ghiFileVanBan(String tenFile) throws Exception;
    void docFileVanBan(String tenFile) throws Exception;
    void taiFile() throws Exception;
}