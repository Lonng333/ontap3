import java.util.ArrayList;
import java.util.List;

public class NhanVienService {
    private final List<NhanVien> nv = new ArrayList<>();


    public List<NhanVien> getNv() {
        return nv;
    }
    public NhanVien ttm(String maNV){
        for (NhanVien n: nv) {
            if (n.getMaNV().equals(maNV)){
                return n;
            }
        }
        return null;
    }

    public void them(NhanVien n){
        validate(n);
        nv.add(n);
    }

    public boolean sua(NhanVien nvnews){
        validate(nvnews);
        if (nvnews == null) throw new IllegalArgumentException("nvnews");
        NhanVien nvcu = ttm(nvnews.getMaNV());
        nvcu.setHoTen(nvnews.getHoTen());
        nvcu.setMaNV(nvnews.getMaNV());
        nvcu.setLuong(nvnews.getLuong());
        nvcu.setPhongBan(nvnews.getPhongBan());
        nvcu.setTuoi(nvnews.getTuoi());
        return  true;
    }

    public void  validate(NhanVien n){
        if (n == null)
            throw new IllegalArgumentException("Nhan vien 0 hop le");
        if (n.getMaNV() == null ||n.getMaNV().trim().isEmpty())
            throw new IllegalArgumentException("mã Nhan vien 0 hợp lệ");
        if (n.getHoTen() == null ||n.getHoTen().trim().isEmpty())
            throw new IllegalArgumentException("họ tên Nhan vien 0 hợp lệ");
        if (n.getPhongBan() == null ||n.getPhongBan().trim().isEmpty())
            throw new IllegalArgumentException("Nhan vien 0 hợp lệ");
        if (n.getLuong() < 0f)
            throw new IllegalArgumentException("lương Nhan vien phải hơn 0");
        if (n.getTuoi() < 18 || n.getTuoi() > 60)
            throw new IllegalArgumentException("tuoi nhan viên 0 đúng theo pháp luật");
    }
}
