package baitapthuchanhtuan10;
import java.util.Date;
import java.util.Scanner;

public class sachThamKhao extends sach {
    
    protected double thue;

    public sachThamKhao(){
        super();
    }

    public sachThamKhao(double thue){
        super();
        this.thue = thue;
    }

    public sachThamKhao(String maSach, Date ngayNhap, int solg, double dongia, String nxb, double thue){
        super(maSach, ngayNhap, solg, dongia, nxb);
        this.thue = thue;
    }

    public double getThue(){
        return thue;
    }

    public void setThue(double thue){
        this.thue = thue;
    }

    @Override
    public double ThanhTien(){
        return solg*dongia*(1+thue);
    }

    @Override
    public void NhapThongTinSach(){
        super.NhapThongTinSach();
        Scanner sc = new Scanner(System.in);
        System.out.print("nhap thue: ");
        this.thue = sc.nextDouble();
    }

    @Override
    public void InThongTinSach(){
        super.InThongTinSach();
        System.out.println("thue: "+thue);
        System.out.println("thanh tien: "+ThanhTien());
    }
    
}
