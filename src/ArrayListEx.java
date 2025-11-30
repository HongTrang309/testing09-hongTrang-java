import java.util.Collections;
import java.util.Scanner;
import java.util.ArrayList;

public class ArrayListEx {
/**
 * ArrayList<int> array = new ArrayList<>();
 * - add(E e): thêm phần tử cuối array
 * - add(int index, E e)
 * - get: lấy phần tử
 * - remove: xóa
 * - clear: xóa toàn bộ
 * - size: số lượng phần tử của mảng
 */
public static void main(String[] args) {
//    Scanner sc = new Scanner(System.in);
//    System.out.println("Nhập số lượng phần tử ");
//    int n = sc.nextInt();
//    ArrayList<Integer> numbers = new ArrayList<>();
//    for (int i = 1; i <= n; i++) {
//        numbers.add(sc.nextInt());
//    }
//    for (int number: numbers){
//        System.out.println(number);
//    }
    /**
     * Đếm số lần xuất hiện của 1 phần tử bất kì trong mảng
     * Input:
     * - mảng có n phần tử
     * - ArrayList
     * - number: tìm số lần xuất hiện number trong mảng
     * Output: số lần xuất hiện
     * process
     */
    Scanner sc = new Scanner(System.in);
    System.out.println("Nhập số phần tử của mảng");
    int n = sc. nextInt();
    ArrayList<Integer> list = new ArrayList<>();
    int count = 0;
    for (int i = 0; i < n; i++) {
        System.out.println("Nhập số " + (i+1));
        list.add(sc.nextInt());
    }
//    System.out.println("Nhập số bạn muốn đếm");
//    int m = sc.nextInt();
//    for (int i = 0; i < n; i++) {
//        if (m == list.get(i)){
//            count++;
//        }
//    }
//    if (count == 0){
//        System.out.println("Không có phần tử bạn nhập");
//    } else {
//        System.out.println("Số lần xuất hiện " + count);
//    }
    /**
     * Hàm max min của ArrayList
     */
//    int maximum = Collections.max(list);
//    int minimum = Collections.min(list);
//    System.out.println(maximum + " " + minimum);
    /**
     * Hàm sắp xếp array theo thứ tự tăng dần, giảm dần
     */
//    Collections.sort(list);//sắp xếp tang dần
//    System.out.println(list);
//
//    Collections.sort(list, Collections.reverseOrder());//sắp xếp giảm dần
//    System.out.println(list);
//
//    Collections.reverse(list);//đảo mảng
//    System.out.println(list);
    /**
     * remove phân tử trong mảng
     * - remove theo index
     * - remove theo value
     */
//        list.remove(1);
//        System.out.println(list);
        list.remove(Integer.valueOf(2));
        System.out.println(list);

}
}
