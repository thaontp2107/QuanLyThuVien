package baitapcuoiki;
import java.util.ArrayList;
import java.util.Scanner;
import java.io.*;
import java.util.Date;
import java.text.SimpleDateFormat;

public class DSSach {

    private ArrayList<Sach> ds = new ArrayList<>();
    private final String tenFile = "D:/bai-tap-LTHDT/lthdt/QuanLyThuVien/SACH.txt";

    public ArrayList<Sach> getDS() {
        return ds;
    }

    public Sach TimSach(String maSach) {
        for (Sach s : ds) {
            if (s.getMaSach().equalsIgnoreCase(maSach))
                return s;
        }
        return null;
    }

    public void ThemSach(Sach s) {
        if (TimSach(s.getMaSach()) != null)
            throw new IllegalArgumentException("Ma sach da ton tai");
        ds.add(s);
        System.out.println("Them sach thanh cong. \n");
    }

    public void SuaSach(String maSach, Scanner sc) {

        Sach s = TimSach(maSach);

        if (s == null)
            throw new IllegalArgumentException("Khong tim thay sach");

        System.out.print("Nhap so luong moi: ");
        s.setSoLuong(Integer.parseInt(sc.nextLine()));
        System.out.print("Nhap don gia moi: ");
        s.setDonGia(Double.parseDouble(sc.nextLine()));
        System.out.print("Nhap NXB moi: ");
        s.setNXB(sc.nextLine());
        System.out.print("Nhap nam xuat ban moi: ");
        s.setNamXuatBan(Integer.parseInt(sc.nextLine()));

        if (s instanceof SachGiaoKhoa) {
            System.out.print("Nhap tinh trang moi (moi/cu): ");
            ((SachGiaoKhoa) s).setTinhTrang(sc.nextLine());
        } else 
            if (s instanceof SachThamKhao) {
                System.out.print("Nhap thue moi: ");
                ((SachThamKhao) s).setThue(Double.parseDouble(sc.nextLine()));
        }

        System.out.println("Sua sach thanh cong!");
    }


    public void XoaSach(String maSach) {

        Sach s = TimSach(maSach);

        if (s == null)
            throw new IllegalArgumentException("Khong tim thay sach");
        ds.remove(s);
        System.out.println("Xoa sach thanh cong!");
    }


    public void TimKiem(String maSach) {

        Sach s = TimSach(maSach);

        if (s == null)
            throw new IllegalArgumentException("Khong tim thay sach");
        s.InThongTinSach();
    }

    public void HienThi() {

        if (ds.isEmpty()) {
            System.out.println("Danh sach sach rong \n");
            return;
        }
        for (Sach s : ds) {
            s.InThongTinSach();
        }
    }

    public void ThongKe() {

        double tongSGK = 0;
        double tongSTK = 0;

        for (Sach s : ds) {

            if (s instanceof SachGiaoKhoa)
                tongSGK += s.tinhThanhTien();
            else 
                if (s instanceof SachThamKhao)
                    tongSTK += s.tinhThanhTien();
        }

        System.out.println("Tong tien sach giao khoa: " + tongSGK);
        System.out.println("Tong tien sach tham khao: " + tongSTK);
        System.out.println("Tong tien tat ca sach: " + (tongSGK + tongSTK));
    }

    public void TrungBinhDonGia() {

        double kq = SachThamKhao.TrungBinhDonGia(ds);

        System.out.println("Trung binh don gia sach tham khao: " + kq);
    }

    public void XuatSachTheoNXB(String nxb) {

        boolean timThay = false;

        for (Sach s : ds) {
            if (s instanceof SachGiaoKhoa
                && s.getNXB().equalsIgnoreCase(nxb)) {

                s.InThongTinSach();
                timThay = true;
                System.out.println("\n");
            }
        }
        if (!timThay)
            System.out.println("Khong co sach giao khoa cua NXB nay!");
    }

    
    public void GhiFile() throws IOException {

        try (BufferedWriter bw = new BufferedWriter(
                new FileWriter(tenFile))) {

            for (Sach s : ds) {
                bw.write(s.toFileString());
                bw.newLine();
            }
        }
        System.out.println("Ghi file thanh cong");
    }
    
    public void DocFile() throws IOException {

        ArrayList<Sach> dsMoi = new ArrayList<>();

        try (BufferedReader br = new BufferedReader(
                new FileReader(tenFile))) {

            String line;
            while ((line = br.readLine()) != null) {
                try {
                    String[] a = line.split("\\|", -1);

                    if (a.length != 8)
                        throw new IllegalArgumentException("Sai dinh dang file");

                    SimpleDateFormat sdf = new SimpleDateFormat("dd/MM/yyyy");
                    sdf.setLenient(false);

                    String maSach = a[1];
                    Date ngayNhap = sdf.parse(a[2]);
                    int solg = Integer.parseInt(a[3]);
                    double dongia = Double.parseDouble(a[4]);
                    String nxb = a[5];
                    int namXuatBan = Integer.parseInt(a[6]);

                    Sach s;

                    if (a[0].equals("SGK")) {
                        s = new SachGiaoKhoa(maSach, ngayNhap,
                                solg, dongia, nxb, namXuatBan, a[7]);

                    } else if (a[0].equals("STK")) {
                        double thue = Double.parseDouble(a[7]);

                        s = new SachThamKhao(maSach, ngayNhap,
                                solg, dongia, nxb, namXuatBan, thue);

                    } else {
                        throw new IllegalArgumentException("Loai sach khong hop le");
                    }

                    boolean trung = false;

                    for (Sach sach : dsMoi) {
                        if (sach.getMaSach().equalsIgnoreCase(s.getMaSach())) {
                            trung = true;
                            break;
                        }
                    }
                    if (trung)
                        throw new IllegalArgumentException("Ma sach bi trung");
                    dsMoi.add(s);

                } catch (Exception ex) {
                    System.out.println("Bo qua dong loi: " + line);
                    System.out.println("Ly do: " + ex.getMessage());
                }
            }
        }

        ds.clear();
        ds.addAll(dsMoi);

        if (dsMoi.isEmpty())
            System.out.println("File khong co sach hop le");
        else
            System.out.println("Doc file thanh cong");
    }
}

