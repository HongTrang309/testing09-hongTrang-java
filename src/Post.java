import java.util.Scanner;

public class Post {
//    define biến - variable
    String title;
    String author;
    String content;
    String date;
//    phuong thuc, hành vi (method)--> function
    public void nhapBaiViet(){
        Scanner sc = new Scanner(System.in);
        System.out.println("Mời bạn nhập title ");
        title = sc.nextLine();
        System.out.println("Mời bạn nhập tác giả ");
        author = sc.nextLine();
        System.out.println("Mời bạn nhập content ");
        content = sc.nextLine();
        System.out.println("Mời bạn nhập ngày ");
        date = sc.nextLine();
    }
    public void xuatBaiViet(){
        System.out.println("Title: " + title);
        System.out.println("Content: " + content);
        System.out.println("Date " + date);
        System.out.println("Author " + author);
        System.out.println("---------------------");
    }

    /** hàm khởi tạo đối tượng
     * Tên hàm trùng vs tên class
     * Hàm khởi tạo không cần kết qua tra ve
     *    public Post(){}
     *     nếu mình ko tạo thì java tự tạo 1 class với default
     *     nếu có tạo thì sẽ theo cái mình mới tạo (override, viết lại logic hàm khơi tạo)
     *     hàm khởi tạo có 2 loại
     *     - ko tham số
     *     - có tham số
     */
//        public Post (String title,
//                     String author,
//                     String content,
//                     String date){
//            this.title = title;
//        }



}
