package Baitaptuan9;

import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.Scanner;

public abstract class Sach implements IThanhTien{
    protected String maSach;
    protected Date ngay;
    protected double donGia;
    protected int soLuong;
    protected String nhaXuatBan;
    protected SimpleDateFormat sdf=new SimpleDateFormat("dd/MM/yyyy");
    public Sach(String masach, Date ngay , double dg, int sl, String nxb )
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

    // thành tiền
    public abstract double tinhThanhTien();
    public void Nhap()
    {
        sdf.setLenient(false);
        Scanner sc=new Scanner (System.in);
        System.out.println("Mã sách : ");
        maSach=sc.nextLine();
        while (true) {
            try {
                System.out.print("Nhập ngày (dd/MM/yyyy): ");
                ngay = sdf.parse(sc.nextLine());
                break;
            } catch (Exception e) {
                System.out.println("Ngày không hợp lệ! Vui lòng nhập lại.");
            }
        }
        while (true) {
            try {
                System.out.print("Nhập đơn giá: ");
                donGia = Double.parseDouble(sc.nextLine());

                if (donGia >= 0) {
                    break;
                }
                System.out.println("Đơn giá phải >= 0!");
            } catch (NumberFormatException e) {
                System.out.println("Vui lòng nhập số!");
            }
        }
        while (true) {
            try {
                System.out.print("Nhập số lượng: ");
                soLuong = Integer.parseInt(sc.nextLine());

                if (soLuong >= 0) {
                    break;
                }
                System.out.println("Số lượng phải >= 0!");
            } catch (NumberFormatException e) {
                System.out.println("Vui lòng nhập số nguyên!");
            }
        }
        while (true) {
            System.out.print("Nhập nhà xuất bản: ");
            nhaXuatBan = sc.nextLine().trim();

            if (!nhaXuatBan.isEmpty()) {
                break;
            }
            System.out.println("Nhà xuất bản không được để trống!");
        }

    }
    public void In()
    {
        System.out.println("Mã sách : " +maSach);
        System.out.println("Ngày nhập: " +sdf.format(ngay));
        System.out.println("Đơn giá: " +donGia);
        System.out.println("Số lượng: " + soLuong);
        System.out.println("Nhà xuất bản: " +nhaXuatBan);
    }

    public String toString()
    {
        return "Mã sách : " +maSach+"\nNgày nhập: " +sdf.format(ngay) +"\nĐơn giá: " +donGia +"\nSố lượng: " + soLuong +"\nNhà xuất bản: " +nhaXuatBan;
    }


}
