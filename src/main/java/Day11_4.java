import java.io.EOFException;
import java.io.FileInputStream;
import java.io.ObjectInputStream;
import java.util.ArrayList;
import java.util.List;

public class Day11_4 {
    public static void main(String[] args) {
        List<Student> studentList = new ArrayList<>();

        try(ObjectInputStream ois = new ObjectInputStream(new FileInputStream("student1.txt"))){
            // 循环读，直到文件结束
            while (true) {
                try {
                    // 每次读一个对象，强转
                    Student s = (Student) ois.readObject();
                    studentList.add(s);
                } catch (EOFException e) {
                    // 读到文件末尾，正常退出循环
                    break;
                }
            }

            // 输出结果
            System.out.println("一共反序列化出：" + studentList.size() + " 个对象");
            for (Student s : studentList) {
                System.out.println(s);
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
