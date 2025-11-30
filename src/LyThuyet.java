public class LyThuyet {
//    LÝ THUYẾT
    /**
     * Function:
     * - không cần kết quả trả về
     * - cần kết quả trả về
     *
     * HÀM CÓ KẾT QUẢ TRẢ VE
     * public void main(){
     *     int a = 10;
     *     int b = 20;
     *     int sum = sum(a,b)//tương đương int sum = a + b
     * public <datatype><tên ham> (tham số 1, tham số 2,..){
     * //code logic ở đây
     * }
     *
     * Ví dụ:
     * public int sum(int a, int b){
     *     int sum = a + b;
     *     return sum;
     * }
     *
     * HÀM KHÔNG CẦN KẾT QUẢ TRẢ VỀ
     * - nhập và xuất
     * - set up môi trường
     * - test case trong automation test
     * public void print(){
     *     //code ở đây
     * }
     *
     * Viết hàm
     * B1: không nên để logic liên quan tới nhập, xuất vào hàm có kết quả trả về
     */

//----------------------------------------------------------------------------------
//    THỰC HÀNH
    /**
     * BÀI 1: VIẾT HÀM TÍNH TỔNG 2 SỐ NGUYÊN
     */
    public static int sum2number(int number1, int number2){
        int sum = 0;
        sum = number1 + number2;
        return sum;
    }

    /**
     * BÀI 2: VIẾT HÀM TÍNH TỔNG CÁC SỐ TRONG MẢNG SỐ NGUYÊN
     * Question:
     * - Hàm có bao nhiêu tham số?
     * --> Tham số: array các số nguyên
     * - Hàm có kiểu dữ liệu nào?
     * --> int
     */
    public static int sumArray(int[] array){
        int sum = 0;
        for(int number : array){
            sum += number;
        }
        return sum;
    }

    /**
     *BÀI 3: VIẾT HÀM TÌM SỐ LỚN THỨ 2 TRONG MẢNG
     * tham số: mảng số nguyên
     * kết quả datatype: mảng số nguyên
     * public static int[] <tên hàm> (int[] array)
     */


    /**
     * LẬP TRÌNH HƯỚNG ĐỐI TƯỢNG
     *public class Post{
     *     String title;
     *     Sring image;
     *
     *}
     */

    /**JAVA OPP BUỔI 2
     * - tính chất OOP:
     * Tính kế thừa
     * Tính đóng gói
     * Tính trừu tượng
     * Tính đa hình
     * QC chỉ cần học 2 cái đầu
     *
     *
     */














    public static void main(String[] args) {
//        GỌI HÀM SUM 2 SỐ NGUYÊN
//        int number1 = 10;
//        int number2 = 20;
//        int sum = sum2number(number1,number2);
//        System.out.println(sum);

//        GỌI HÀM SUM MẢNG: sumArray
//        int[] array = {2,6,7,1,10};
//        int sum = sumArray(array);
//        System.out.println(sum);

    }

}
