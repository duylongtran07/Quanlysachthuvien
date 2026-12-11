package Baitaptuan9;

import java.util.Scanner;

public class Sachthamkhao extends Sach{
    public double thue;
    public Sachthamkhao(double thue,String masach, String ngay , double dg, int sl, String nxb)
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
        System.out.println("Nhập thuế : ");
        thue=sc.nextDouble();
    }

    @Override
    public String toString() {
        return super.toString() +"Thuế: " +thue +"Thành tiền: " +tinhThanhTien();
    }
}
