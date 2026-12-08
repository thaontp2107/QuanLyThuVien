package baitapthuchanhtuan10;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Scanner;

public class test {

    public static void main(String[] args) throws Exception {
        SimpleDateFormat sdf = new SimpleDateFormat("dd/MM/yyyy");

        ArrayList<sachGiaoKhoa> dsSGK = new ArrayList<>();
        ArrayList<sachThamKhao> dsSTK = new ArrayList<>();

        
        System.out.print("nhập số sách giáo khoa: ");
        Scanner sc = new Scanner(System.in);
        int soSGK = sc.nextInt();
        sc.nextLine(); 

        for (int i = 0; i < soSGK; i++) {
            sachGiaoKhoa sgk = new sachGiaoKhoa();
            sgk.NhapThongTinSach();
            dsSGK.add(sgk);
        }

        System.out.print("nhập số sách tham khảo: ");
        int soSTK = sc.nextInt();
        sc.nextLine(); 

        for (int i = 0; i < soSTK; i++) {
            sachThamKhao stk = new sachThamKhao();
            stk.NhapThongTinSach();
            dsSTK.add(stk);
        }

        System.out.println("\nthông tin sách giáo khoa");
        for (sachGiaoKhoa sgk : dsSGK) {
            sgk.InThongTinSach();
        }
        
        System.out.println("\nthông tin sách tham khảo");
        for (sachThamKhao stk : dsSTK) {
            stk.InThongTinSach();
        }

        double tongSGK = 0;
        for (sachGiaoKhoa sgk : dsSGK) {
            tongSGK += sgk.ThanhTien();
        }

        double tongSTK = 0;
        for (sachThamKhao stk : dsSTK) {
            tongSTK += stk.ThanhTien();
        }

        double tongTien = tongSGK + tongSTK;
        System.out.println("\nTổng tiền tất cả sách là: " + tongTien);
    }
}
