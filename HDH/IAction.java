public interface IAction {
    void chayTienTrinh(String tenTienTrinh) throws Exception;
    double capNhatBoNho(int dungLuong) throws Exception;
    void save(String tenFile) throws Exception;
    void load(String tenFile) throws Exception;
}