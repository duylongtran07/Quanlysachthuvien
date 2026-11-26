package Baitaptuan9;

import java.util.Scanner;

public class Sachgiaokhoa extends Sach {
    public String tinhTrang;
    public double Thanhtien()
    {
        if(tinhTrang.equalsIgnoreCase("Mới"))
            return soLuong*donGia;
        else
            return soLuong*donGia*0.5;
    }
    public Sachgiaokhoa()
    {
        super();
    }
    public void In()
    {
        super.In();
        System.out.println("Tình trạng : " +tinhTrang);
        System.out.println("Thành tiền : " +Thanhtien());
    }
    public Sachgiaokhoa (String tinhTrang, String masach, String ngay , double dg, int sl, String nxb )
    {
        super(masach,ngay,dg,sl,nxb);
        this.tinhTrang=tinhTrang;
    }
    public void Nhap()
    {
        Scanner sc=new Scanner(System.in);
        super.Nhap();
        System.out.println("Nhập tình trạng sách: " );
        tinhTrang=sc.nextLine();
    }
}
