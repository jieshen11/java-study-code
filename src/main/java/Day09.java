import java.util.Scanner;

public class Day09 {
    public static void main(String[] args) {
        System.out.println("请输入一个正整数：");
        try{
            Scanner sc = new Scanner(System.in);
            int a = sc.nextInt();

            if(a < 0){
                throw new IllegalArgumentException("请输入正整数!");
            }
        }catch (Exception e){
            System.out.println("❌ 输入有误："+ e.getMessage());
        }
    }
}
