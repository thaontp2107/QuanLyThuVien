package baitapcuoiki;

import java.util.Date;
import java.util.Scanner;
import java.text.ParseException;
import java.text.SimpleDateFormat;

public abstract class Sach implements ITinhTien {

    private String maSach;
    private Date ngayNhap;
    private int solg;
    private double dongia;
    private String nxb;
    private int namXuatBan;

    public Sach() {}

    public Sach(String maSach, Date ngayNhap, int solg,
                double dongia, String nxb, int namXuatBan) {

        this.maSach = maSach.trim();
        this.ngayNhap = ngayNhap;
        this.solg = solg;
        this.dongia = dongia;
        this.nxb = nxb.trim();
        this.namXuatBan = namXuatBan;
    }

    public String getMaSach() {
        return maSach;
    }

    public void setMaSach(String maSach) {
        if (maSach == null || maSach.trim().isEmpty())
            throw new IllegalArgumentException("Ma sach khong duoc rong");

        this.maSach = maSach.trim();
    }

    public Date getNgayNhap() {
        return ngayNhap;
    }

    public void setNgayNhap(Date ngayNhap) {
        if (ngayNhap == null || ngayNhap.after(new Date()))
            throw new IllegalArgumentException("Ngay nhap khong hop le");

        this.ngayNhap = ngayNhap;
    }

    public int getSoLuong() {
        return solg;
    }

    public void setSoLuong(int solg) {
        if (solg <= 0)
            throw new IllegalArgumentException("So luong phai lon hon 0");

        this.solg = solg;
    }

    public double getDonGia() {
        return dongia;
    }

    public void setDonGia(double dongia) {
        if (dongia < 0)
            throw new IllegalArgumentException("Don gia khong hop le");

        this.dongia = dongia;
    }

    public String getNXB() {
        return nxb;
    }

    public void setNXB(String nxb) {
        if (nxb == null || nxb.trim().isEmpty())
            throw new IllegalArgumentException("NXB khong duoc rong");

        this.nxb = nxb.trim();
    }

    public int getNamXuatBan() {
        return namXuatBan;
    }

    public void setNamXuatBan(int namXuatBan) {
        int namHienTai = java.time.Year.now().getValue();

        if (namXuatBan <= 0 || namXuatBan > namHienTai)
            throw new IllegalArgumentException("Nam xuat ban khong hop le");

        this.namXuatBan = namXuatBan;
    }

    public abstract String toFileString();
    
    @Override
    public abstract double tinhThanhTien();

    public void NhapSach(Scanner sc) {
        System.out.print("Nhap ma sach: ");
        setMaSach(sc.nextLine());
        System.out.print("Nhap ngay nhap (dd/MM/yyyy): ");
        try {
            SimpleDateFormat sdf = new SimpleDateFormat("dd/MM/yyyy");
            sdf.setLenient(false);
            setNgayNhap(sdf.parse(sc.nextLine()));
        } catch (ParseException e) {
            System.out.println("Ngay nhap khong hop le!");
        }
        System.out.print("Nhap so luong: ");
        setSoLuong(Integer.parseInt(sc.nextLine()));
        System.out.print("Nhap don gia: ");
        setDonGia(Double.parseDouble(sc.nextLine()));
        System.out.print("Nhap nha xuat ban: ");
        setNXB(sc.nextLine());
        System.out.print("Nhap nam xuat ban: ");
        setNamXuatBan(Integer.parseInt(sc.nextLine()));
    }

    public void InThongTinSach() {
        SimpleDateFormat sdf = new SimpleDateFormat("dd/MM/yyyy");
        System.out.println("\nMa sach: " + maSach);
        System.out.println("Ngay nhap: " + sdf.format(ngayNhap));
        System.out.println("So luong: " + solg);
        System.out.println("Don gia: " + dongia);
        System.out.println("Nha xuat ban: " + nxb);
        System.out.println("Nam xuat ban: " + namXuatBan);
        System.out.println("Thanh tien: " + tinhThanhTien());
    }

    @Override
    public String toString() {
        SimpleDateFormat sdf = new SimpleDateFormat("dd/MM/yyyy");

        return maSach + ", " + sdf.format(ngayNhap) + ", " + solg + ", " + dongia
                + ", " + nxb + ", " + namXuatBan;
    }
}
