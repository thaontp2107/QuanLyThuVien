package baitapcuoiki;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.Scanner;

public class SachGiaoKhoa extends Sach {

    private String tinhTrang;

    public SachGiaoKhoa() {
        super();
    }

    public SachGiaoKhoa(String tinhTrang) {
        super();
        setTinhTrang(tinhTrang);
    }

    public SachGiaoKhoa( 
                        String maSach, Date ngayNhap, int solg, double dongia,
                        String nxb, int namXuatBan,String tinhTrang) {

        super(maSach, ngayNhap, solg, dongia, nxb, namXuatBan);
        setTinhTrang(tinhTrang);
    }

    public String getTinhTrang() {
        return tinhTrang;
    }

    public void setTinhTrang(String tinhTrang) {
        if (tinhTrang == null) {
            throw new IllegalArgumentException(
                "Tinh trang chi duoc la moi hoac cu"
            );
        }
        tinhTrang = tinhTrang.trim();
        if (tinhTrang.equalsIgnoreCase("mới"))
            tinhTrang = "moi";
        else if (tinhTrang.equalsIgnoreCase("cũ"))
            tinhTrang = "cu";

        if (!tinhTrang.equalsIgnoreCase("moi")
                && !tinhTrang.equalsIgnoreCase("cu")) {
            throw new IllegalArgumentException(
                "Tinh trang chi duoc la moi hoac cu"
            );
        }

        this.tinhTrang = tinhTrang.toLowerCase();
    }

    @Override
    public double tinhThanhTien() {
        if (tinhTrang.equalsIgnoreCase("moi"))
            return getSoLuong() * getDonGia();

        else
            return getSoLuong() * getDonGia() * 0.5;
    }

    @Override
    public void NhapSach(Scanner sc) {
        super.NhapSach(sc);

        System.out.print("Nhap tinh trang (moi/cu): ");
        setTinhTrang(sc.nextLine());
    }

    @Override
    public void InThongTinSach() {
        super.InThongTinSach();
        System.out.println("Tinh trang: " + tinhTrang);
    }

    @Override
    public String toString() {
        return super.toString() + ", tinh trang: " + tinhTrang;
    }
    
    @Override
    public String toFileString() {

        SimpleDateFormat sdf = new SimpleDateFormat("dd/MM/yyyy");

        return "SGK|" + getMaSach() + "|" + sdf.format(getNgayNhap()) + "|" + getSoLuong()
                + "|" + getDonGia() + "|" + getNXB() + "|" + getNamXuatBan() + "|" + getTinhTrang();
    }

}

