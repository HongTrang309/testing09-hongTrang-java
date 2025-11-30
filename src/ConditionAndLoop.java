import java.util.Scanner;

public class ConditionAndLoop {
    /**
     * VIẾT HÀM TÍNH TỔNG 2 SỐ NGUYÊN
     */
    public static int sum2number(int number1, int number2){
        int sum = 0;
        sum = number1 + number2;
        return sum;
    }

    public static void main(String[] args) {
        int number1 = 10;
        int number2 = 20;
        int sum = sum2number(number1,number2);
        System.out.println(sum);

//        Scanner scanner = new Scanner(System.in);
//        System.out.println("Nhập số nguyên: ");
//        int number1 = scanner.nextInt();
//        if (number1 % 2 == 0) {
//            System.out.println("Đây là số chẵn");
//        } else {
//            System.out.println("Đây là số lẻ");
//        }
/**
 * BÀI 2: Nhập số nguyên từ bàn phím, kiểm tra số đó là nguyên dương, nguyên âm hay số 0
 * input: số nguyên nhập từ bàn phím
 * output: Đây là số ... (nguyên dương, nguyên am, 0)
 * process: dùng if-else
 */

//        Scanner scanner = new Scanner(System.in);
//        System.out.println("Nhập số nguyên ");
//        int number2 = scanner.nextInt();
//        if (number2 > 0){
//            System.out.println("Đây là số nguyên dương");
//        } else if (number2 < 0) {
//            System.out.println("Đây là số nguyên âm");
//        } else {
//            System.out.println("Đây là số 0");
//        }
/**
 * Tìm số lớn nhất trong 3 số
 * Input: nhập 3 số từ bàn phím
 * output: Số lớn nhất là
 * Process: If-else
 * - so sánh từng cặp và lưu lại số lớn nhất mỗi lần so sánh
 */

//        Scanner sc = new Scanner(System.in);
//        System.out.println("Nhập số nguyên thứ nhất");
//        int number1 = sc.nextInt();
//        System.out.println("Nhập số nguyên thứ hai");
//        int number2 = sc.nextInt();
//        System.out.println("Nhập số nguyên thứ ba");
//        int number3 = sc.nextInt();
//        int max;
//        if (number1 > number2){
//            max = number1;
//        } else {
//            max = number2;
//        }
//        if (number3 > max) {
//            max = number3;
//        }
//        System.out.println("Số lớn nhất là " + max);
        /**
         * Flag (Chọn 1 số làm số lớn nhất)
         */
//        int max = number1;
//        if (number2 > max){
//            max = number2;
//        }
//        if (number3 > max) {
//            max = number3;
//        }
//        System.out.println(max);
        /**
         * BÀI 4: Tính tiền taxi
         * 1km đầu tiên: 15k
         * từ km thứ 2 trở đi: 12k/1km
         * Tính tiền cước taxi với số km nhập từ bàn phím
         * VD: 3km ==> 15+ 2*12
         * VD2: 1.2 km ==> 15 + 1*12km (0.2km làm tròn lên thành 1)
         * Input: số km
         * Output: số tiền
         */
//        Scanner sc = new Scanner(System.in);
//        System.out.println("Nhập số km đi ");
//        float km = sc.nextFloat();
//        int fee = 0;
//        if (0.0f <= km && km < 1.0f) {
//            fee = fee + 15000;
//        } else {
////            B1: trừ 1 km đầu tiên, làm tròn lên (ceil) số km còn lại
//            int soKmConLai = (int)Math.ceil(km - 1);
//            fee = fee + 15000 + soKmConLai * 12000;
//        }
//        System.out.println("Giá tiền là " + fee);
        /**
         * VONG LAP
         * loop
         * những yêu cầu liên quan tới danh sách --> vòng lặp để xử lí
         * for, while, do... while
         * loop theo index: for (int i = 0;i< list.length; i=i+1) {
         * <code ở đây>
         *     }
         *
         *     BÀI 1: TÍNH TỔNG CÁC SỐ TỪ 1-->100
         *     INPUT: nhập số n để tính tổng từ 1 --> n
         *     OUTPUT: tổng các số 1--> n
         *     Process: for
         */
//-------------
//        Scanner sc = new Scanner(System.in);
//        System.out.println("Nhập n ");
//        int n = sc.nextInt();
// --> move qua hàm nhập
// ---------
//        int sum = 0;
//        for (int i = 1; i <= n ; i++){
//            sum = sum + i;
//        }
//--> move qua hàm tính tổng
/**
 * Xác định tham số truyền vào cho hàm tính tổng
 * Tham số: 2 số int
 * Data type hàm: int
 * process
 */




//-------------> move qua hàm xuất
//        System.out.println("Tổng n là " + sum);

        /**
         * Tổng các số chẵn từ 1 --> 100
         */

        /**
         *
         */
//        int sum = 0;
//        for (int i = 2; i <=100 ;i++){//i là viết tắt iterator
//            if (i % 2 == 0){
//                sum += i;
//            }
//        }
//        System.out.println("Tổng các số chẵn từ 1 đến 100 " + sum);
/**
 * In bảng cửu chương
 * input: nhập n, với n là bảng cửu chương, ví dụ n = 5 --> bảng cứu chưởng 5
 * Output: in ra bảng cửu chương thứ n
 * Process: for
 */
//        Scanner sc = new Scanner(System.in);
//        System.out.println(" Nhập bảng cửu chương muốn in ");
//        int n = sc.nextInt();
//        int result;
//        for (int i = 1; i <= 10; i++){
//            result = n * i;
//            System.out.println(n + " * " + i + " = " + result);
//        }
    }
}
