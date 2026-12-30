package Baitaptuan9;

import java.io.*;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.Scanner;

public class QuanLyDanhSach implements IDocGhiFile {
    ArrayList<Sach> danhSachSach=new ArrayList<>();
    QuanLyDanhSach()
    {

    }
    // 1. Thêm sách
    public boolean ThemSach(Sach s)
    {
        if (s == null || s.maSach == null
                || s.maSach.trim().isEmpty()) {

            System.out.println("Sách hoặc mã sách không hợp lệ");
            return false;
        }
        if (s.donGia < 0 || s.soLuong < 0 || s.ngay == null) {
            System.out.println("Thông tin sách không hợp lệ");
            return false;
        }
        for(Sach S : danhSachSach)
        {
            if(S.maSach.equalsIgnoreCase(s.maSach))
            {
                System.out.println("Mã sách đã tồn tại");
                return false;
            }
        }
        danhSachSach.add(s);
        System.out.println("Thêm sách thành công");
        return true;
    }



    // 2.Tìm kiếm sách theo mã
    public Sach TimSach(String ms)
    {
        if (ms == null || ms.isEmpty()) {
            return null;
        }
        for(Sach S : danhSachSach)
        {
            if(S.maSach.equalsIgnoreCase(ms))
            {
                return S;
            }
        }
        return null;
    }


    // 3.Sủa thông tin sách
    public boolean SuaSach(String ms, Sach sachMoi)
    {
        if (ms == null || ms.isEmpty() || sachMoi == null) {
            System.out.println("Thông tin không được để trống!");
            return false;
        }
        for(int i=0;i<danhSachSach.size();i++)
        {
            Sach s=danhSachSach.get(i);
            if(s.maSach.equalsIgnoreCase(ms))
            {
                if(s instanceof Sachgiaokhoa && sachMoi instanceof Sachthamkhao)
                {
                    System.out.println("Không được thay đổi loại sách ");
                    return false;
                }
                else if (s instanceof Sachthamkhao && sachMoi instanceof Sachgiaokhoa)
                {
                    System.out.println("không được thay đổi loại sách ");
                    return false;
                }
                danhSachSach.set(i,sachMoi);
                return true;
            }
        }
        System.out.println("Không tìm thấy mã sách ");
        return false;
    }


    // 4.Xoá sách
    public boolean XoaSach(String ms)
    {
        if (ms == null || ms.isEmpty()) {

            System.out.println("Mã sách không được để trống");
            return false;
        }
        for(int i=0;i<danhSachSach.size();i++)
        {
            if(danhSachSach.get(i).maSach.equalsIgnoreCase(ms))
            {
                danhSachSach.remove(i);
                return true;
            }
        }
        System.out.println("Xoá không thành công");
        return false;
    }


    //5.Hiển thị danh sách
    public void HienThiDanhSach()
    {
        System.out.println("===== DANH SÁCH SÁCH =====");
        if (danhSachSach.isEmpty()) {

            System.out.println("Danh sách sách đang trống");

            return;
        }
        for(Sach S : danhSachSach)
        {
            if(S instanceof Sachgiaokhoa)
                System.out.println("Loại sách : Sách giáo khoa ");
            else if(S instanceof Sachthamkhao)
                System.out.println("Loại sách : Sách tham khảo");
            else
                System.out.println("Loại sách không hợp lệ");
            S.In();
            System.out.println("-------------------------");
        }

    }


    //6.Thống kê
    public void ThongKe()
    {
        int soSGK=0;
        int soSTK=0;
        double tongTien=0;
        double tongDonGiaSach=0;
        for(Sach S : danhSachSach)
        {
            tongTien +=S.tinhThanhTien();
            if(S instanceof Sachgiaokhoa)
            {
                soSGK++;
            }
            else if(S instanceof Sachthamkhao)
            {
                soSTK++;
                tongDonGiaSach +=S.donGia;
            }
        }
        System.out.println("===== THỐNG KÊ SÁCH =====");
        System.out.println("Số sách giáo khoa: " + soSGK);
        System.out.println("Số sách tham khảo: " + soSTK);
        System.out.println("Tổng số sách: " + danhSachSach.size());
        System.out.println("Tổng thành tiền: " + tongTien);

        if(soSTK>0)
        {
            System.out.println("Trung bình đơn giá sách tham khảo: " +tongDonGiaSach/ soSTK );
        }
        else
        {
            System.out.println("Chưa có sách tham khảo để tính trung bình ");
        }

        System.out.println("===== SÁCH GIÁO KHOA CỦA NXB X =====");
        for(Sach S : danhSachSach)
        {
            if(S instanceof Sachgiaokhoa && S.nhaXuatBan.equalsIgnoreCase("X"))
            {
                S.In();
                System.out.println("-------------------------");
            }
        }
    }


    //7.Đọc file
    public void DocFile(String tenFile)
    {
        try {
            BufferedReader br= new BufferedReader(new FileReader(tenFile));
            danhSachSach.clear();
            SimpleDateFormat sdf = new SimpleDateFormat("dd/MM/yyyy");
            String dong;
            while((dong=br.readLine())!=null)
            {
                try {
                    String[] a = dong.split(",");
                    if (a.length != 7) {
                        System.out.println("dữ liệu không hợp lệ ");
                        continue;
                    }
                    String loai=a[0];
                    String ms = a[1];
                    Date ngay = sdf.parse(a[2]);
                    double dg = Double.parseDouble(a[3]);
                    int sl = Integer.parseInt(a[4]);
                    String nxb = a[5];
                    Sach s;
                    if (loai.equalsIgnoreCase("Sách giáo khoa")) {
                        String tinhTrang=a[6];
                        s = new Sachgiaokhoa(tinhTrang,ms,ngay,dg,sl,nxb);

                    } else if (loai.equalsIgnoreCase("Sách tham khảo")) {
                        double thue=Double.parseDouble(a[6]);
                        s = new Sachthamkhao(thue,ms,ngay,dg,sl,nxb);
                    }
                    else
                    {
                        System.out.println("Loại sách không hợp lệ");
                        continue;
                    }
                    if (dg < 0 || sl < 0) {
                        System.out.println("giá hoặc số lượng không hợp lệ");
                        continue;
                    }
                    if (TimSach(ms) != null) {
                        System.out.println("Mã sách bị trùng");
                        continue;
                    }
                    danhSachSach.add(s);

                }catch (Exception e) {
                    System.out.println("dòng dữ liệu bị lỗi: " +dong);
                }
            }
            br.close();
            System.out.println("Đọc file thành công");
        }catch (Exception e)
        {
            System.out.println("Lỗi đọc file : " +e.getMessage());
        }
    }


    // 8.Ghi file
    public void GhiFile(String tenFile)
    {
        try {
            BufferedWriter bw= new BufferedWriter(new FileWriter(tenFile));
            SimpleDateFormat sdf=new SimpleDateFormat("dd/MM/yyyy");
            for(Sach S : danhSachSach)
            {
                if(S instanceof Sachgiaokhoa)
                {
                    Sachgiaokhoa sgk = (Sachgiaokhoa)S;
                    bw.write("Sách giáo khoa" + "," + S.maSach + "," +sdf.format(S.ngay) + "," +S.donGia + "," +S.soLuong+ "," +S.nhaXuatBan + "," +sgk.tinhTrang);
                } else if (S instanceof Sachthamkhao) {
                    Sachthamkhao stk = (Sachthamkhao)S;
                    bw.write("Sách tham khảo" + "," + S.maSach   + "," + sdf.format(S.ngay) + "," +
                            S.donGia + "," + S.soLuong + "," +
                            S.nhaXuatBan + "," + stk.thue);
                }
                bw.newLine();
            }
            System.out.println("Ghi file thành công");
            bw.close();
        }catch (Exception e)
        {
            System.out.println("lỗi ghi file: " +e.getMessage());
        }
    }



}
