import java.util.ArrayList;
import java.util.List;
import java.util.Vector;

public class Day12_2 {
    private static final List<Student> studentList = new ArrayList<>();
    // 锁对象（可以用 studentList 本身）
    private static final Object lock = new Object();

    public static void main(String[] args) throws InterruptedException{
        // 线程不安全示例：多线程操作同一个 ArrayList
        // 线程1：添加100个学生
        Thread t1 = new Thread(() -> {
            for (int i = 1; i <= 100; i++) {
                String id = "S" + String.format("%03d", i); // S001, S002...
                synchronized(lock){
                    studentList.add(new Student(id, "学生" + i, 18 + (i % 5), "男"));
                }
            }
        });

        // 线程2：再添加100个学生
        Thread t2 = new Thread(() -> {
            for (int i = 101; i <= 200; i++) {
                String id = "S" + String.format("%03d", i); // S101, S102...
                synchronized(lock){
                    studentList.add(new Student(id, "学生" + i, 18 + (i % 5), "女"));
                }
            }
        });

        t1.start();
        t2.start();

        // 等待两个线程执行完毕
        t1.join();
        t2.join();

        // 预期大小：200
        System.out.println("集合最终大小：" + studentList.size());
        System.out.println("预期大小：200");
    }
}
