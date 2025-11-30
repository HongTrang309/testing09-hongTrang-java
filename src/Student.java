import java.sql.SQLOutput;
import java.util.Scanner;

public class Student {
//    Define thuộc tính
    String id;
    String name;
    int tuoi;
    double diemToan;
    double diemLy;
    double diemHoa;
//    hàm khởi tạo
    public Student(){}//nếu ko muốn truyền thẳng thì sẽ gọi tới hàm này
//    nếu muốn truyền thẳng thì gọi hàm dưới
    public Student(String id,
                   String name,
                   int tuoi,
                   double math,
                   double physic,
                   double chemistry){
        //dùng this nếu tên tham số trùng vs tên thuộc tính
        this.id = id;
        this.name = name;
        this.tuoi = tuoi;
        diemToan = math;
        diemLy = physic;
        diemHoa = chemistry;
    }
//    tạo các phương thức
    public void nhapThongTinHocSinh(){
        Scanner sc = new Scanner(System.in);
        System.out.println("Nhap thong tin hoc sinh:");
        System.out.println("Nhập ID ");
        id = sc.nextLine();
        System.out.println("Nhập tên học sinh ");
        name = sc.nextLine();
//        Lưu ý: do vừa nhập chuỗi, vừa nhập số
//        ==> nhập chuỗi cho value int, double --> sau đó convert từ chuỗi sang số sau
        System.out.println("Nhập tuổi học sinh ");
        tuoi = Integer.parseInt(sc.nextLine());
        System.out.println("Nhập điểm toán ");
        diemToan = Double.parseDouble(sc.nextLine());
        System.out.println("Nhập điểm Lý ");
        diemLy = Double.parseDouble(sc.nextLine());
        System.out.println("Nhập điểm Hóa ");
        diemHoa = Double.parseDouble(sc.nextLine());
    }
    public void xuatThongTinHocSinh(){
        System.out.println("Xuat tin hoc sinh:");
        System.out.println("Mã học sinh " + id);
        System.out.println("Tên học sinh " + name);
        System.out.println("Tuổi học sinh " + tuoi);
        System.out.println("Điểm toán học sinh " + diemToan);
        System.out.println("Điểm lý học sinh " + diemLy);
        System.out.println("Điểm hóa học sinh " + diemHoa);

    }
    public double diemTrungBinh(){
        double ave = (diemToan+diemLy+diemHoa)/3;
        return ave;
    }

    public String xepLoai(){
        double dtb =  diemTrungBinh();
        if (dtb >= 8){
            return "Gioi";
        } else if (dtb >=6.5) {
            return "Kha";
        } else if (dtb >=5) {
            return "Trung binh";
        } else {
            return "Yeu";
        }
    }
}
