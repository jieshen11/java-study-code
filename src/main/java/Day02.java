import java.util.Scanner;

public class Day02 {
    public static void main(String[] args) {
        int[] arr = {12,34,45,25,223};
        for(int i = 0; i < arr.length; i ++){
            System.out.println(arr[i]);
        }

        int sum = 0;
        for(int i = 0; i < arr.length; i ++){
            sum += arr[i];
        }
        System.out.println("数组总和：" + sum);
        System.out.println("数组平均数：" + String.format("%.2f",(double) sum / arr.length));

        Scanner sc = new Scanner(System.in);
        System.out.println("请输入第一个数: ");
        int x = sc.nextInt();
        System.out.println("请输入第二个数: ");
        int y = sc.nextInt();

        int result = Max(x, y);
        System.out.println("两数最大值: " + result);
    }

    public static int Max(int a, int b){
        return a > b ? a : b;
    }
}
