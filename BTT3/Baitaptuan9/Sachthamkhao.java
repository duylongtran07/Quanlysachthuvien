package Baitaptuan9;

import java.util.Date;
import java.util.Scanner;

public class Sachthamkhao extends Sach{
    public double thue;
    public Sachthamkhao(double thue, String masach, Date ngay , double dg, int sl, String nxb)
    {
        super(masach,ngay ,dg, sl,nxb);
        this.thue=thue;
    }
    public Sachthamkhao()
    {

        super();
    }

    public double tinhThanhTien()
    {
        return soLuong*donGia+thue;
    }
    public void In()
    {
        super.In();
        System.out.println("Thuế: " +thue);
        System.out.println("Thành tiền: " +tinhThanhTien());
    }
    public void Nhap()
    {

        super.Nhap();
        Scanner sc=new Scanner(System.in);
        while (true) {
            System.out.print("Thuế: ");
            try {
                thue = Double.parseDouble(sc.nextLine().trim());
                if (thue >= 0) break;
                System.out.println("Phải >= 0!");
            } catch (NumberFormatException e) {
                System.out.println("Nhập số!");
            }
        }
    }

    @Override
    public String toString() {
        return super.toString() +"Thuế: " +thue +"Thành tiền: " +tinhThanhTien();
    }
}
