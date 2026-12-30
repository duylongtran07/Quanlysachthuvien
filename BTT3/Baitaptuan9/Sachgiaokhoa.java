package Baitaptuan9;

import java.util.Date;
import java.util.Scanner;

public class Sachgiaokhoa extends Sach {
    public String tinhTrang;
    public double tinhThanhTien()
    {
        if(  tinhTrang!=null && tinhTrang.equalsIgnoreCase("Mới"))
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
        System.out.println("Thành tiền : " +tinhThanhTien());
    }
    public Sachgiaokhoa (String tinhTrang, String masach, Date ngay , double dg, int sl, String nxb )
    {
        super(masach,ngay,dg,sl,nxb);
        this.tinhTrang=tinhTrang;
    }
    public void Nhap()
    {
        Scanner sc=new Scanner(System.in);
        super.Nhap();
        while (true) {
            System.out.print("Nhập tình trạng sách (Mới/Cũ): ");
            tinhTrang = sc.nextLine().trim();

            if (tinhTrang.equalsIgnoreCase("Mới")
                    || tinhTrang.equalsIgnoreCase("Cũ")) {
                break;
            }

            System.out.println("Tình trạng chỉ được nhập Mới hoặc Cũ!");
        }
    }

    @Override
    public String toString() {
        return super.toString() + "\nTình trạng : " +tinhTrang +"\nThành tiền : " +tinhThanhTien();
    }
}
