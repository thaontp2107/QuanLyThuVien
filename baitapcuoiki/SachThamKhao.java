package baitapcuoiki;
import java.util.Date;
import java.util.Scanner;
import java.text.SimpleDateFormat;
import java.util.ArrayList;

public class SachThamKhao extends Sach {

    private double thue;

    public SachThamKhao() {
        super();
    }

    public SachThamKhao(double thue) {
        super();
        setThue(thue);
    }

    public SachThamKhao(  String maSach, Date ngayNhap, int solg,
                        double dongia, String nxb, int namXuatBan, double thue) {
        super(maSach, ngayNhap, solg, dongia, nxb, namXuatBan);
        setThue(thue);
    }

    public double getThue() {
        return thue;
    }

    public void setThue(double thue) {
        if (thue < 0)
            throw new IllegalArgumentException("Thue khong hop le");

        this.thue = thue;
    }

    @Override
    public double tinhThanhTien() {
        return getSoLuong() * getDonGia() + thue;
    }

    public static double TrungBinhDonGia(ArrayList<Sach> ds) {
        double tong = 0;
        int dem = 0;

        for (Sach s : ds) {
            if (s instanceof SachThamKhao) {
                tong += s.getDonGia();
                dem++;
            }
        }
        if (dem == 0)
            return 0;

        return tong / dem;
    }

    @Override
    public void NhapSach(Scanner sc) {
        super.NhapSach(sc);
        System.out.print("Nhap thue: ");
       setThue(Double.parseDouble(sc.nextLine()));
    }

    @Override
    public void InThongTinSach() {
        super.InThongTinSach();
        System.out.println("Thue: " + thue);
    }

    @Override
    public String toString() {
        return super.toString() + ", thue: " + thue;
    }
    
    @Override
    public String toFileString() {

        SimpleDateFormat sdf = new SimpleDateFormat("dd/MM/yyyy");

        return "STK|" + getMaSach() + "|" + sdf.format(getNgayNhap()) + "|" + getSoLuong()
                + "|" + getDonGia() + "|" + getNXB() + "|" + getNamXuatBan() + "|" + getThue();
    }

}
