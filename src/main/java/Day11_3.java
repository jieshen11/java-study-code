import java.io.FileOutputStream;
import java.io.ObjectOutputStream;

public class Day11_3 {
    public static void main(String[] args) {
        Student student1 = new Student("1001","张三",20,"男");
        Student student2 = new Student("1002","李四",27,"男");
        Student student3 = new Student("1003","小红",25,"女");

        try(ObjectOutputStream oos = new ObjectOutputStream(new FileOutputStream("student1.txt"))){
            oos.writeObject(student1);
            oos.writeObject(student2);
            oos.writeObject(student3);

            System.out.println("student对象序列化成功");
        }catch (Exception e){
            e.printStackTrace();
        }
    }
}
