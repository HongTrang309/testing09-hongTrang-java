import com.sun.security.jgss.GSSUtil;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Scanner;

public class BTVN {

//    HÀM TẠO ARRAYLIST SỐ NGUYÊN
    public static ArrayList<Integer> inputInterger(Scanner sc) {
        ArrayList<Integer> list = new ArrayList<>();
        System.out.println("Nhập số lượng của mảng");
        int n = sc.nextInt();
        System.out.println("Nhập các số trong mảng ");
        for (int i = 0; i < n; i++) {
            list.add(sc.nextInt());
        }
        return list;
    }

//    HÀM INPUT STRING
    public static String inputString(Scanner sc) {
        System.out.println("Nhập chuỗi bạn muốn phân tích ");
        String str = sc.nextLine();
        return str;
    }


    /**
     * BÀI TẬP 1: Xóa các nguyên âm trong một chuối
     * Input: chuỗi nhập từ bàn phím
     * Output: chuỗi đã loại nguyên âm
     * Process: for và if-else
     * quét các kí tự của chuỗi
     * nếu có 1 kí tự là nguyên âm thì bỏ ra khỏi chuỗi
     * những hàm có thể dùng:
     */
//        Scanner sc = new Scanner(System.in);
//        System.out.print("Nhập một chuỗi ");
//        String input = sc.nextLine();
//        char[] breakInput = input.toCharArray();
//        char[] nguyenAm = new char[]{'a', 'e', 'i', 'o', 'u'};
//        ArrayList<Character>  result = new ArrayList<>();
//        for (int i = 0; i < input.length(); i++) {
//            int count = 0;
//            for (int j = 0; j < nguyenAm.length; j++) {
//                if (breakInput[i] == nguyenAm[j]) {
//                    count++;
//                }
//            }
//            if (count == 0){
//                result.add(breakInput[i]);
//            }
//        }
//        for (Character c : result) {
//            System.out.print(c);
//        }

    /**
     * BÀI TẬP 2:
     * Tìm giá trị lớn thứ 2 trong mảng
     * Viết 1 hàm tìm giá trị lớn thứ 2 trong một mảng số nguyên
     * Nếu chỉ có 1 giá trị thì trả về: Integer. MIN_VALUE
     */
public static int findSecond(ArrayList<Integer> listNumber){
//    edge case: với case array null hoặc array có 1 phần tư ==> Integer.Min_value
    int max;
    int second;
    int minVal = Integer.MIN_VALUE;
    if(listNumber == null||listNumber.size()<=1){
        return  minVal;
    }
    if (listNumber.get(0) < listNumber.get(1)) {
        max = listNumber.get(1);
        second = listNumber.get(0);
    } else {
        max = listNumber.get(0);
        second = listNumber.get(1);
    }
    for  (int i = 2; i < listNumber.size(); i++) {
        if(listNumber.get(i) > max) {
            second = max;
            max = listNumber.get(i);
        } else if(listNumber.get(i) < max && listNumber.get(i) > second) {
            second = listNumber.get(i);
        }
    }
    return second;
}

    /**
     * BÀI 3: TÍNH TỔNG CÁC SỐ CHAN
     */
//        Scanner sc = new Scanner(System.in);
//        System.out.print("Nhập số lượng phần tử của mảng ");
//        int n =  sc.nextInt();
//        ArrayList<Integer> list = new ArrayList<>();
//        System.out.println("Nhập các giá trị trong mảng ");
//        int sum = 0;
//        for (int i = 0; i < n; i++) {
//            list.add(sc.nextInt());
//            if (list.get(i) % 2 == 0){
//                sum += list.get(i);
//            }
//        }
//        System.out.println("Tổng các số chẵn trong mảng là " + sum);
    /**
     * BÀI 4: ĐẾM SỐ TỪ TRONG 1 CHUỖI
     */
//        Scanner sc = new Scanner(System.in);
//        System.out.print("Nhập chuỗi ");
//        String input = sc.nextLine();
//        int count = 0;
//        for (int i = 0; i < input.length(); i++) {
//            if (input.charAt(i) == ' ') {
//                count++;
//            }
//        }
//        System.out.println("Số từ trong chuỗi là " + (count + 1));
    /**
     * BÀI 5: Hàm in ra chữ cái đầu của mỗi từ
     */
    public static ArrayList<Character> printFirstCharacter(String input){
        ArrayList<Character> result = new ArrayList<>();
        result.add(input.charAt(0));
        for (int i = 1; i < input.length(); i++) {
            if(input.charAt(i) == ' ') {
                result.add(input.charAt(i+1));
            }
        }
        return result;
    }

    /**
     * BÀI 6
     */


    /**
     * BÀI 7
     */



    /**
     * BÀI 8: XÓA KÍ TỰ LẶP LẠI TRONG CHUỖI
     * tham số: chuỗi
     * datatype: String
     * input: programming
     * output: programing
     *
     */
    public static String removeDuplicate(String input){
        String uniqueChar = "";
        if(input == null || input.length() == 0){
            return input;
        }
        for(int i = 0; i < input.length(); i++){
            char character = input.charAt(i);
            if(!uniqueChar.contains(String.valueOf(character))){//tham số hàm contain có datatype là kiểu string, nên phải convert từ char qua string
                uniqueChar += character;
            }
        }
        return uniqueChar;
    }


    /**
     * BÀI 9: TWO SUM 2
     * input: mảng số nguyên
     * output: [index 1, index 2] --> int[]
     */
    public static int[] twoSum(int[] nums, int target) {
        for (int i = 0; i < nums.length-1; i++) {
            for (int j = i + 1; j < nums.length; j++) {
                if (target == nums[i] + nums[j]) {
                    return new int[]{i, j};
                }
            }
        }
        return new int[]{-1,-1};
    }

    /**
     * BÀI 10
     */



    /**
     * BÀI 11
     */
    public static void main(String[] args) {
//        BÀI 1
//
//        -----------------------------------------------------
//        BÀI 2
//        ArrayList<Integer> list = inputInterger(new Scanner(System.in));
//        System.out.println("Phần tử lớn thứ 2 của mảng là " + findSecond(list));
//        -----------------------------------------------------
//        BÀI 3

//        -----------------------------------------------------

//        BÀI 4

//        -----------------------------------------------------
//        BÀI 5
//        String input = inputString(new Scanner(System.in));
//        System.out.println(printFirstCharacter(input));
//        -----------------------------------------------------

//        BÀI 6

//        BÀI 7
//        ------------------------------------------------------
//        BÀI 8
//        String input = inputString(new  Scanner(System.in));
//        System.out.println(removeDuplicate(input));


//        BÀI 9
        int[] listNumber = {1,5,5,8,9,11};
        int target = 10;
        System.out.println(Arrays.toString(twoSum(listNumber,target)));

//        BÀI 10

//        BÀI 11


    }

}
