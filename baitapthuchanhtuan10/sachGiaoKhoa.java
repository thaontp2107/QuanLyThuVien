package baitapthuchanhtuan10;
import java.util.Date;
import java.util.Scanner;

public class sachGiaoKhoa extends sach{
    
    protected String tinhTrang;

    public sachGiaoKhoa(){
        super();
    }

    public sachGiaoKhoa(String tinhTrang){
        super();
        this.tinhTrang = tinhTrang;
    }

    public sachGiaoKhoa( String maSach, Date ngayNhap, int solg, double dongia, String nxb, String tinhTrang){
        super(maSach, ngayNhap, solg, dongia, nxb);
        this.tinhTrang = tinhTrang;
    }

    public String getTinhTrang(){
        return tinhTrang;
    }

    public void setTinhTrang(String tinhTrang){
        this.tinhTrang = tinhTrang;
    }

    @Override
    public double ThanhTien(){
        if (tinhTrang.equalsIgnoreCase("moi"))
            return solg*dongia;
        else
            return solg*dongia*0.5;
    }
    
    @Override
    public void NhapThongTinSach(){
        super.NhapThongTinSach();
        Scanner sc = new Scanner(System.in);
        System.out.print("nhap tinh trang: ");
        this.tinhTrang = sc.nextLine();
    }

    @Override
    public void InThongTinSach(){
        super.InThongTinSach();
        System.out.println("tinh trang: "+tinhTrang);
        System.out.println("thanh tien: "+ThanhTien());
    }
}
