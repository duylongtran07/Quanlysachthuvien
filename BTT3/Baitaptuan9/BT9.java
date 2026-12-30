package Baitaptuan9;

import java.util.ArrayList;
import java.util.Scanner;

public class BT9 {
    public static void main(String[] args) {
        Scanner sc= new Scanner(System.in);
        QuanLyDanhSach ql = new QuanLyDanhSach();

        int chon;

        do {
            System.out.println("\n========== QUẢN LÝ SÁCH ==========");
            System.out.println("1. Thêm sách");
            System.out.println("2. Sửa sách");
            System.out.println("3. Xóa sách");
            System.out.println("4. Tìm kiếm sách");
            System.out.println("5. Hiển thị danh sách");
            System.out.println("6. Thống kê");
            System.out.println("7. Ghi file");
            System.out.println("8. Đọc file");
            System.out.println("0. Thoát");
            System.out.print("Nhập lựa chọn: ");

            try {
                chon = Integer.parseInt(sc.nextLine());
            } catch (NumberFormatException e) {
                chon = -1;
            }

            switch (chon) {
                case 1: {
                    System.out.println("1. Sách giáo khoa");
                    System.out.println("2. Sách tham khảo");
                    System.out.print("Chọn loại sách: ");

                    int loai;

                    try {
                        loai = Integer.parseInt(sc.nextLine());
                    } catch (NumberFormatException e) {
                        System.out.println("Lựa chọn không hợp lệ");
                        break;
                    }

                    Sach s;

                    if (loai == 1) {
                        s = new Sachgiaokhoa();
                    } else if (loai == 2) {
                        s = new Sachthamkhao();
                    } else {
                        System.out.println("Loại sách không hợp lệ");
                        break;
                    }

                    s.Nhap();
                    ql.ThemSach(s);
                    break;
                }

                case 2: {
                    System.out.print("Nhập mã sách cần sửa: ");
                    String ma = sc.nextLine();

                    Sach s = ql.TimSach(ma);

                    if (s == null) {
                        System.out.println("Không tìm thấy sách");
                        break;
                    }

                    Sach sachMoi;

                    if (s instanceof Sachgiaokhoa) {
                        sachMoi = new Sachgiaokhoa();
                    } else {
                        sachMoi = new Sachthamkhao();
                    }

                    sachMoi.Nhap();

                    boolean kq = ql.SuaSach(ma, sachMoi);

                    if (kq) {
                        System.out.println("Sửa sách thành công");
                    } else {
                        System.out.println("Sửa sách thất bại");
                    }
                    break;
                }

                case 3: {
                    System.out.print("Nhập mã sách cần xóa: ");
                    String ma = sc.nextLine();

                    boolean kq = ql.XoaSach(ma);

                    if (kq) {
                        System.out.println("Xóa sách thành công");
                    } else {
                        System.out.println("Xóa sách thất bại");
                    }
                    break;
                }

                case 4: {
                    System.out.print("Nhập mã sách cần tìm: ");
                    String ma = sc.nextLine();
                    Sach s = ql.TimSach(ma);
                    if (s != null) {
                        s.In();
                    } else {
                        System.out.println("Không tìm thấy sách");
                    }
                    break;
                }

                case 5:
                    ql.HienThiDanhSach();
                    break;

                case 6:
                    ql.ThongKe();
                    break;

                case 7:
                    ql.GhiFile("SACH.TXT");
                    break;

                case 8:
                    ql.DocFile("SACH.TXT");
                    break;

                case 0:
                    System.out.println("Kết thúc chương trình");
                    break;

                default:
                    System.out.println("Lựa chọn không hợp lệ");
            }

        } while (chon != 0);
    }
}

