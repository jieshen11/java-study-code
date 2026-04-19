import java.util.Scanner;

public class Day01 {
    public static void main(String[] args) {
        System.out.println("请输入一个数字：");
        Scanner sc = new Scanner(System.in);
        int a = sc.nextInt();
        if(a % 2 == 1){
            System.out.println("a是一个奇数");
        }
        else{
            System.out.println("a是一个偶数");
        }

        int sum = 0;
        for(int i = 1; i <= 100; i++){
            sum += i;
        }
        System.out.println("1~100的和："+ sum);

        int sum1 = 0;
        for(int i = 1; i <= 100; i++){
            if(i % 2 == 0){
                sum1 += i;
            }
        }
        System.out.println("1~100之间的偶数和"+ sum1);
    }
}
