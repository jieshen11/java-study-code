import java.util.*;
import java.util.stream.Collectors;

public class Day13_1 {
    public static void main(String[] args) {
        List<Integer> list = Arrays.asList(1, 2, 3, 4, 5, 6, 7, 8, 9, 10);

        List<Student> studentList = Arrays.asList(
                new Student("1001","张三",20,"男"),
                new Student("1002","李四",18,"女"),
                new Student("1003","王五",24,"男"),
                new Student("1004","赵六",22,"女")
        );
        // **********************
        List<Integer> evenlist = list.stream()
                .filter(num -> num % 2 == 0)
                .toList();

        System.out.println(evenlist);

        // *********************
        List<Integer> tenpluslist = list.stream()
                .map(num -> num * 2)
                .filter(num -> num > 10)
                .toList();
        System.out.println(tenpluslist);

        // *********************
        List<Integer> list1 = list.stream()
                .filter(s -> s > 3)
                .map(s -> s -= 1)
                .sorted(Collections.reverseOrder())
                .toList();
        System.out.println(list1);


        List<String> names = studentList.stream()
                .filter(s -> s.getAge() >= 20)
                .sorted(Comparator.comparing(Student::getAge).reversed())
                .map(Student::getName)
                .collect(Collectors.toList());

        System.out.println(names);
    }
}
