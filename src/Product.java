import java.util.Scanner;

public class Product {
    /** DEFINE SẢN PHẨM
     * maSP
     * tenSP
     * gia
     * soLuong
     * Đề bài: tính tổng tiền dựa vào giá tiền sản phẩm và số lượng
     */
    String maSP;
    String tenSP;
    int giaSP;
    int soLuong;
    public Product() {}
    public void nhapThongTinSP(){
        System.out.println("Nhập thông tin sản phẩm ");
        Scanner sc = new Scanner(System.in);
        System.out.print("Nhập mã sản phẩm ");
        maSP = sc.nextLine();
        System.out.print("Nhập tên sản phẩm ");
        tenSP = sc.nextLine();
        System.out.print("Nhập giá sản phẩm ");
        giaSP = Integer.parseInt(sc.nextLine());
        System.out.print("Nhập số lượng sản phẩm ");
        soLuong = Integer.parseInt(sc.nextLine());
    }
    public void xuatThongTinSP(){
        System.out.print("Mã sản phẩm " + maSP);
        System.out.print("Tên sản phẩm " + tenSP);
        System.out.print("Giá sản phẩm " + giaSP);
        System.out.print("Số lượng sản phẩm " + soLuong);
    }
    public int giaTien(){
        int giaTien = giaSP*soLuong;
        return giaTien;
    }
//    viết hàm giảm giá dựa vào phần % giảm giá
    public int giamGia(double voucher){
        int giaMoi = (int) (giaTien()-giaTien()*voucher);
        return giaMoi;
    }
}
