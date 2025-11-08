import java.util.Scanner;

public class HelloWorld {
    public static void main(String[] args) {
//      Mac: cmd +v?; win Ctrl + ?
//      println (print and line): in ra ngoài màn hình và xuống dòng
//        System.out.println("Trang heo");
//        System.out.println("Trang " + "Testing 09");
//      1. Khai báo biến
//      - Số (số nguyên, số thực)
//      - Chuỗi (String)
//      - Cách khai báo biến
//        <kiểu dữ liệu><tên biến> = <dữ liệu>;
//        int number1 = 10;//tạo 1 vùng nhớ kiểu số nguyên có tên number1 --> lưu ý: tốn bộ nhớ
//        int number2 = 20;
//        float number3 = 3.5f;//kiểu số thực (f là float)
//        double number4 = 7.0f;
//        String string1 = "trang";
//        String string2 = "thùy heo";
//        boolean bool1 = false;
//        boolean bool2 = true;
//        System.out.println(number1 + string2);//println sẽ tự động chuyển số thành chuỗi
//        Nhập giá trị từ bàn phím
//        ==> Scanner
//        Khai báo đối tượng scanner
//        Scanner scanner = new Scanner(System.in); //Scanner(object) scanner(tên đối tượng) = new Scanner(System.in) (tạo đối tượng)
//        System.out.println("Please enter a number");
//        int number6 = scanner.nextInt();
//        System.out.println("Số bạn nhập là " + number6);
//        System.out.println("Please enter a float");
//        float number7 = scanner.nextFloat();
//        System.out.println("Số thực bạn nhập là " + number7);
//        System.out.println("Nhập chuỗi");
//        String string3 = scanner.nextLine();
//        System.out.println("Chuoi ban nhap " + string3);
        //Phép tính + ,- ,* ,/ (chia lấy nguyên) ,% (chia lấy dư)
        //Di chung với biến (variable)
        //+
//        int number8 = 10;
//        int number9 = 20;
//        int result = number8 + number9;
////        System.out.println("Kết quả cộng 2 số là " + (number8 + number9));//cách 1
//        System.out.println("Kết quả cộng 2 số là " + result);//cách 2
//        int number10 = 10;
//        int number11 = 20;
//        int resultHieu = number10 - number11;
////        System.out.println("Kết quả hiệu 2 số là " + (number10 - number11));//cách 1
//        System.out.println("Kết quả hiệu 2 số là " + resultHieu);//cách 2
//        int number12 = 10;
//        int number13 = 20;
//        int result3 = number12 * number13;
////        System.out.println("Kết quả nhân 2 số là " + (number12 * number13));//cách 1
//        System.out.println("Kết quả hiệu 2 số là " + result3);//cách 2
//        int number14 = 10;
//        int number15 = 20;
//        int result4 = number15 / number14;
//        System.out.println("Kết quả chia lấy nguyên 2 số là " + result4);
//        int number16 = 10;
//        int number17 = 20;
//        int result5 = number17 % number16;
//        System.out.println("Kết quả chia lấy dư 2 số là " + result5);
//        result++ ==> result = result + 1
//        ++result ==> result = result + 1
//        int number16 = 10;
//        System.out.println("Before number 16: " + number16);
//        number16++; //number16 = number16 + 1;
//        System.out.println("After number 16: " + number16);
//        System.out.println("number17 = ++number16");
//        int number17 = ++number16;//Tăng giá trị number16 lên 1 đơn vị và gán giá trị mới cho number17
//        System.out.println("number 17: " + number17);
//        System.out.println("number 16: " + number17);
//        System.out.println("number18 = number16++");
//        int number18 = number16++;//Gán giá trị number16 cho number18, sau đó mới tăng 1 đơn vị
//        System.out.println("number 18: " + number18);
//        System.out.println("number 16: " + number16);
//        result += 2 ==> result = result + 2
//        result -=5 ==> result = result -5;

//        true - false
//        (>, >=, <, <=, == (bằng nhau), != (khác nhau))
//        Phải đi kèm với keyword if-else
//        Kết quả của phép so sánh là boolean
        int number19 = 30;
        int number20 = 20;
        boolean check1 = number19 > number20;
        boolean check2 = number19 < number20;
        boolean check3 = number19 == number20;
        boolean check4 = number19 != number20;
        System.out.println(check1);
        System.out.println(check2);
        System.out.println(check3);
        System.out.println(check4);

    }
}
