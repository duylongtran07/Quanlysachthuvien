package Baitaptuan9;

import java.util.ArrayList;
import java.util.Scanner;

public class BT9 {
    public static void main(String[] args) {
//        ArrayList <Sachgiaokhoa> danhsachsgk= new ArrayList<>();
//        ArrayList <Sachthamkhao> danhsachstk= new ArrayList<>();
//        Scanner sc=new Scanner(System.in);
//        //	Nhập xuất danh sách các loại sách
//        // nhập sách giáo khoa
//        System.out.printf("Nhập số lượng sách giáo khoa :");
//        int n =sc.nextInt();
//        for(int i=0; i<n;i++)
//        {
//            System.out.println("Nhập sách thứ " +(i+1) + ":");
//            Sachgiaokhoa sgk = new Sachgiaokhoa();
//            sgk.Nhap();
//            danhsachsgk.add(sgk);
//        }
//        // In sách giáo khoa
//        System.out.println("\n===== DANH SÁCH SÁCH GIÁO KHOA =====");
//        double Tongtiensgk = 0 ;
//        for(int i=0;i<n;i++)
//        {
//            danhsachsgk.get(i).In();
//            //tổng tiền sách giáo khoa
//            Tongtiensgk += danhsachsgk.get(i).Thanhtien();
//        }
//        System.out.println("Tổng tiền sách giáo khoa là : " +Tongtiensgk);
//
//        // Nhập sách tham khảo
//        System.out.println("Nhập số lượng sách tham khảo: ");
//        int m =sc.nextInt();
//        for(int j=0; j<m;j++)
//        {
//            System.out.println("Nhập sách tham khảo thứ " +(j+1)+ ":" );
//            Sachthamkhao stk = new Sachthamkhao();
//            stk.Nhap();
//            danhsachstk.add(stk);
//        }
//        //Xuất sách tham khảo
//        System.out.println("\n===== DANH SÁCH SÁCH THAM KHẢO =====");
//        double Tongtienstk =0;
//        for(int j=0; j<m;j++)
//        {
//            danhsachstk.get(j).In();
//            //Tổng tiền sách tham khảo
//            Tongtienstk += danhsachstk.get(j).Thanhtien();
//        }
//        System.out.println("Tổng tiền sách tham khảo là : " +Tongtienstk);
//        //	Tính trung bình cộng đơn giá của các sách tham khảo.
//        double Tongtiendongia= 0;
//        for(int j=0;j<m;j++)
//        {
//            Tongtiendongia += danhsachstk.get(j).donGia;
//        }
//        double tbc=Tongtiendongia/m;
//        System.out.println("Trung bình cộng đơn giá của các sách tham khảo: " +tbc);
//        //	Xuất ra các sách giáo khoa của nhà xuất bản X.
//
//        System.out.println("\n===== SÁCH GIÁO KHOA CỦA NHÀ XUẤT BẢN X =====");
//        for(int i=0;i<n;i++)
//        {
//            if(danhsachsgk.get(i).nhaXuatBan.equalsIgnoreCase("X"))
//                danhsachsgk.get(i).In();
//        }
//        Sachgiaokhoa sgk=new Sachgiaokhoa();
//        sgk.Nhap();
//        System.out.println(sgk.toString());


        //Bài tập Tuần 10 và 11
        ArrayList<Sach> danhsachsach = new ArrayList<>();
        Sach sgk = new Sachgiaokhoa();
        sgk.Nhap();
        Sach stk = new Sachthamkhao();
        stk.Nhap();
        danhsachsach.add(sgk);
        danhsachsach.add(stk);
        //Hãy tính tổng tiền của tất cả các cuốn sách có trong thư viện.
        double tongtien=0;
        for(Sach s : danhsachsach)
        {
            double Thanhtien= s.tinhThanhTien();
            tongtien +=Thanhtien;

        }
        System.out.println("Tổng tiền tất cả các sách trong thư viện : "  +tongtien);

    }

}

