import java.util.ArrayList;
import java.util.LinkedList;
import java.util.TreeSet;

public class Day08 {
    public static void main(String[] args) {
        ArrayList<Student> students = new ArrayList<Student>();
        LinkedList<Student> students1 = new LinkedList<>();

        TreeSet<Student> student2 = new TreeSet<>();

        student2.add(new Student(1001,"张三", 20));
        student2.add(new Student(1002,"李四",19));
        student2.add(new Student(1003,"王五",24));

        for(Student student : student2) {
            System.out.println(student);
        }
    }

    static class Student implements Comparable<Student> {
        int id;
        String name;
        int age;

        public Student(int id, String name, int age) {
            this.id = id;
            this.name = name;
            this.age = age;
        }

        @Override
        public int compareTo(Student o) {
            // 按年龄升序（从小到大）
            return this.age - o.age;

            // 如果想按年龄降序（从大到小）
            // return o.age - this.age;
        }

        @Override
        public String toString() {
            return "学号:" + id + ", 姓名:" + name + ", 年龄:" + age;
        }

        public int getId() {
            return id;
        }

        public void setId(int id) {
            this.id = id;
        }

        public String getName() {
            return name;
        }

        public void setName(String name) {
            this.name = name;
        }

        public int getAge() {
            return age;
        }

        public void setAge(int age) {
            this.age = age;
        }
    }
}
