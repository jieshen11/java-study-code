import java.io.BufferedWriter;
import java.io.FileWriter;
import java.util.HashMap;

public class Day10_3 {
    public static void main(String[] args) {
        HashMap<String,Student> students = new HashMap<String,Student>();

        students.put("1001",new Student("1001","张三",20,"男"));
        students.put("1002",new Student("1002","李四",22,"女"));
        students.put("1003",new Student("1003","王五",24,"男"));
        students.put("1004",new Student("1004","赵六",18,"男"));
        students.put("1005",new Student("1005","钱七",27,"女"));

        try(BufferedWriter bw = new BufferedWriter(new FileWriter("student_complex.txt"))){
            for (Student student : students.values()) {
                bw.write(student.getId() + "," + student.getName() + "," + student.getAge() + "," + student.getGender());
                bw.newLine();
            }
            System.out.println("复杂学生信息已写入!");
        }catch (Exception e){
            e.printStackTrace();
        }

    }
}
