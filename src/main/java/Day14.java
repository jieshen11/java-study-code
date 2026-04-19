import java.io.*;
import java.util.*;
import java.util.stream.Collectors;

public class Day14 {
    // 学生数据存储
    private static HashMap<String, Student> studentMap = new HashMap<>();
    private static final String FILE_NAME = "students.txt";
    private static final Logger logger = Logger.getInstance();

    public static void main(String[] args) {
        try {
            // 启动加载数据
            loadFromFile();
            logger.log("系统启动成功，数据加载完成");

            Scanner sc = new Scanner(System.in);

            while (true) {
                try {
                    showMenu();
                    int choice = Integer.parseInt(sc.nextLine().trim());

                    switch (choice) {
                        case 1: addStudent(sc); break;
                        case 2: deleteStudent(sc); break;
                        case 3: updateStudent(sc); break;
                        case 4: showAllStudents(); break;
                        case 5: findOneStudent(sc); break;
                        case 6: sortStudentsByAge(); break;
                        case 7: filterByGender(sc); break;
                        case 8: filterByAge(sc); break;
                        case 0: exitSystem(); return;
                        default: logger.log("用户输入无效菜单：" + choice);
                    }
                } catch (NumberFormatException e) {
                    System.out.println("❌ 请输入有效数字！");
                    logger.log("菜单输入非数字异常");
                } catch (Exception e) {
                    System.out.println("❌ 操作异常：" + e.getMessage());
                    logger.log("操作异常：" + e.getMessage());
                }
            }
        } catch (Exception e) {
            logger.log("系统启动失败：" + e.getMessage());
        }
    }

    // 显示菜单
    private static void showMenu() {
        System.out.println("\n===== 学生管理系统（升级版）=====");
        System.out.println("1. 添加学生");
        System.out.println("2. 删除学生");
        System.out.println("3. 修改学生");
        System.out.println("4. 查询所有学生");
        System.out.println("5. 查询单个学生");
        System.out.println("6. 按年龄排序学生");
        System.out.println("7. 按性别筛选学生");
        System.out.println("8. 按年龄区间筛选");
        System.out.println("0. 退出系统");
        System.out.print("请输入操作序号：");
    }

    // 1. 添加学生
    private static void addStudent(Scanner sc) {
        System.out.print("请输入学号：");
        String id = sc.nextLine().trim();
        if (studentMap.containsKey(id)) {
            System.out.println("❌ 学号已存在");
            logger.log("添加失败：学号" + id + "已存在");
            return;
        }
        System.out.print("请输入姓名：");
        String name = sc.nextLine().trim();
        System.out.print("请输入年龄：");
        int age = Integer.parseInt(sc.nextLine().trim());
        System.out.print("请输入性别：");
        String gender = sc.nextLine().trim();

        studentMap.put(id, new Student(id, name, age, gender));
        System.out.println("✅ 添加成功");
        logger.log("添加学生：" + id + " " + name);
    }

    // 2. 删除学生
    private static void deleteStudent(Scanner sc) {
        System.out.print("请输入要删除的学号：");
        String id = sc.nextLine().trim();
        if (studentMap.remove(id) != null) {
            System.out.println("✅ 删除成功");
            logger.log("删除学生：" + id);
        } else {
            System.out.println("❌ 学生不存在");
            logger.log("删除失败：学生" + id + "不存在");
        }
    }

    // 3. 修改学生
    private static void updateStudent(Scanner sc) {
        System.out.print("请输入要修改的学号：");
        String id = sc.nextLine().trim();
        Student stu = studentMap.get(id);
        if (stu == null) {
            System.out.println("❌ 学生不存在");
            logger.log("修改失败：学生" + id + "不存在");
            return;
        }
        System.out.print("新姓名：");
        stu.setName(sc.nextLine().trim());
        System.out.print("新年龄：");
        stu.setAge(Integer.parseInt(sc.nextLine().trim()));
        System.out.print("新性别：");
        stu.setGender(sc.nextLine().trim());

        System.out.println("✅ 修改成功");
        logger.log("修改学生：" + id);
    }

    // 4. 显示所有
    private static void showAllStudents() {
        System.out.println("\n===== 所有学生 =====");
        studentMap.values().forEach(System.out::println);
        logger.log("查看所有学生");
    }

    // 5. 查询单个
    private static void findOneStudent(Scanner sc) {
        System.out.print("请输入查询学号：");
        String id = sc.nextLine().trim();
        Student s = studentMap.get(id);
        if (s != null) {
            System.out.println(s);
            logger.log("查询学生：" + id);
        } else {
            System.out.println("❌ 未找到");
            logger.log("查询失败：学生" + id + "不存在");
        }
    }

    // --- Stream 功能 ---
    private static void sortStudentsByAge() {
        System.out.println("\n===== 按年龄升序 =====");
        studentMap.values().stream()
                .sorted(Comparator.comparingInt(Student::getAge))
                .forEach(System.out::println);
        logger.log("执行按年龄排序");
    }

    private static void filterByGender(Scanner sc) {
        System.out.print("请输入性别：");
        String gender = sc.nextLine().trim();
        System.out.println("\n===== 性别：" + gender + " =====");
        studentMap.values().stream()
                .filter(s -> gender.equals(s.getGender()))
                .forEach(System.out::println);
        logger.log("按性别筛选：" + gender);
    }

    private static void filterByAge(Scanner sc) {
        System.out.print("最小年龄：");
        int min = Integer.parseInt(sc.nextLine().trim());
        System.out.print("最大年龄：");
        int max = Integer.parseInt(sc.nextLine().trim());

        List<Student> list = studentMap.values().stream()
                .filter(s -> s.getAge() >= min && s.getAge() <= max)
                .collect(Collectors.toList());

        System.out.println("\n===== " + min + "-" + max + " 岁学生 =====");
        list.forEach(System.out::println);
        logger.log("按年龄筛选：" + min + "~" + max);
    }

    // 退出保存
    private static void exitSystem() {
        saveToFile();
        logger.log("系统正常退出，数据已保存");
        System.out.println("👋 退出成功，数据已保存");
        Logger.shutdown();
    }

    // 文件加载
    private static void loadFromFile() {
        File file = new File(FILE_NAME);
        if (!file.exists()) return;

        try (BufferedReader br = new BufferedReader(new FileReader(file))) {
            String line;
            while ((line = br.readLine()) != null) {
                String[] p = line.split(",");
                if (p.length == 4) {
                    Student s = new Student(p[0], p[1], Integer.parseInt(p[2]), p[3]);
                    studentMap.put(s.getId(), s);
                }
            }
        } catch (Exception e) {
            logger.log("加载数据失败：" + e.getMessage());
        }
    }

    // 文件保存
    private static void saveToFile() {
        try (BufferedWriter bw = new BufferedWriter(new FileWriter(FILE_NAME))) {
            for (Student s : studentMap.values()) {
                bw.write(s.getId() + "," + s.getName() + "," + s.getAge() + "," + s.getGender());
                bw.newLine();
            }
        } catch (Exception e) {
            logger.log("保存数据失败：" + e.getMessage());
        }
    }
}