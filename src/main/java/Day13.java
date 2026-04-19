import java.util.function.BiFunction;
import java.util.function.Consumer;

public class Day13 {
    public static void main(String[] args) {
        // 1.无参数无返回值
        Runnable runnable = () -> System.out.println("线程已执行!");
        new Thread(runnable).start();

        // 2.单个参数无返回值
        Consumer<String> consumer = s -> System.out.println("接收：" + s);
        consumer.accept("Hello Lambda!");
        // 3.两个参数有返回值
        BiFunction<Integer, Integer, Integer> add = (a, b) -> a + b;
        System.out.println("求和：" + add.apply(10, 20));
    }
}
