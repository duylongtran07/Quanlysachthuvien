package Baitaptuan9;

import java.util.Scanner;

public abstract class Sach implements IThanhTien{
    private String maSach;
    protected String ngay;
    protected double donGia;
    protected int soLuong;
    protected String nhaXuatBan;
    public Sach(String masach, String ngay , double dg, int sl, String nxb )
    {
        this.maSach=masach;
        this.ngay=ngay;
        this.donGia=dg;
        this.soLuong=sl;
        this.nhaXuatBan=nxb;
    }
    public Sach()
    {

    }
    public String getMaSach()
    {
        return maSach;
    }
    public void setMaSach(String ms)
    {
        this.maSach=ms;
    }
    // thành tiền
    public abstract double tinhThanhTien();
    public void Nhap()
    {
        Scanner sc=new Scanner (System.in);
        System.out.println("Mã sách : ");
        maSach=sc.nextLine();
        System.out.println("Nhập ngày: " );
        ngay=sc.nextLine();
        System.out.println("Nhập đơn giá : " );
        donGia=sc.nextDouble();
        System.out.println("Nhập số lương: " );
        soLuong=sc.nextInt();
        sc.nextLine();
        System.out.println("Nhập nhà xuất bản: ");
        nhaXuatBan=sc.nextLine();

    }
    public void In()
    {
        System.out.println("Mã sách : " +maSach);
        System.out.println("Ngày nhập: " +ngay);
        System.out.println("Đơn giá: " +donGia);
        System.out.println("Số lượng: " + soLuong);
        System.out.println("Nhà xuất bản: " +nhaXuatBan);
    }
    public String toString()
    {
        return "Mã sách : " +maSach+"\nNgày nhập: " +ngay +"\nĐơn giá: " +donGia +"\nSố lượng: " + soLuong +"\nNhà xuất bản: " +nhaXuatBan;
    }


}
