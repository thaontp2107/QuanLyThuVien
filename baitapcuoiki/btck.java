package baitapcuoiki;
import java.util.Scanner;

public class btck {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        DSSach ds = new DSSach();

        System.out.println("Nhap sach.");
        System.out.println("1. Sach giao khoa");
        System.out.println("2. Sach tham khao");
        System.out.print("Nhap lua chon: ");

        int c = Integer.parseInt(sc.nextLine());

        switch (c) {
            case 1: {
                Sach s = new SachGiaoKhoa();
                s.NhapSach(sc);
                ds.ThemSach(s);
                break;
            }
            case 2: {
                Sach s = new SachThamKhao();
                s.NhapSach(sc);
                ds.ThemSach(s);
                break;
            }
            default:
                System.out.println("Lua chon khong hop le");
        }

        try {
            ds.GhiFile();
            ds.DocFile();
            ds.HienThi();
        } catch (Exception ex) {
            System.out.println("Loi: " + ex.getMessage());
        }

        int chon = -1;

        do {
            System.out.println("\nmenu sách: ");
            System.out.println("1. Them sach");
            System.out.println("2. Sua sach");
            System.out.println("3. Xoa sach");
            System.out.println("4. Tim kiem sach");
            System.out.println("5. Hien thi danh sach sach");
            System.out.println("6. Thong ke tong tien");
            System.out.println("7. Trung binh don gia sach tham khao");
            System.out.println("8. Xuat sach giao khoa theo NXB");
            System.out.println("9. Ghi file");
            System.out.println("10. Doc file");
            System.out.println("0. Thoat");

            try {

                System.out.print("\nNhap lua chon: ");
                chon = Integer.parseInt(sc.nextLine());

                switch (chon) {
                    case 1: {
                        System.out.println("1. Sach giao khoa");
                        System.out.println("2. Sach tham khao");
                        System.out.print("Chon loai sach: ");
                        int loai = Integer.parseInt(sc.nextLine());

                        Sach s;
                        if (loai == 1) {
                            s = new SachGiaoKhoa();
                        } else if (loai == 2) {
                            s = new SachThamKhao();
                        } else {
                            System.out.println("Lua chon khong hop le!");
                            break;
                        }
                        s.NhapSach(sc);
                        ds.ThemSach(s);
                        break;
                    }
                    case 2: {
                        System.out.print("Nhap ma sach can sua: ");
                        String ma = sc.nextLine();
                        ds.SuaSach(ma, sc);
                        break;
                    }
                    case 3: {
                        System.out.print("Nhap ma sach can xoa: ");
                        String ma = sc.nextLine();
                        ds.XoaSach(ma);
                        break;
                    }
                    case 4: {
                        System.out.print("Nhap ma sach can tim: ");
                        String ma = sc.nextLine();
                        ds.TimKiem(ma);
                        break;
                    }
                    case 5: {
                        ds.HienThi();
                        break;
                    }
                    case 6: {
                        ds.ThongKe();
                        break;
                    }
                    case 7: {
                        ds.TrungBinhDonGia();
                        break;
                    }
                    case 8: {
                        System.out.print("Nhap ten NXB: ");
                        String nxb = sc.nextLine();
                        ds.XuatSachTheoNXB(nxb);
                        break;
                    }
                    case 9: {
                        ds.GhiFile();
                        break;
                    }
                    case 10: {
                        ds.DocFile();
                        break;
                    }
                    case 0: {
                        System.out.println("Ket thuc chuong trinh.");
                        break;
                    }
                    default: {
                        System.out.println("Lua chon khong hop le");
                    }
                }
            }

            catch (Exception ex) {
                System.out.println("Loi: " + ex.getMessage());
            }

        } while (chon != 0);

        sc.close();
    }
}
