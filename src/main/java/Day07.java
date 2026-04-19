import exception.AgeOutOfRangeException;

import java.util.ArrayList;
import java.util.InputMismatchException;
import java.util.Iterator;
import java.util.Scanner;

public class Day07 {
    public static void main(String[] args) {
        System.out.println("学生信息管理:");
        System.out.println("1.添加学生");
        System.out.println("2.查询所有学生");
        System.out.println("3.根据学号查询");
        System.out.println("4.删除学生");

        ArrayList<Student> list = new ArrayList<>();
        Student stu1 = new Student(1001,"张三", 20);
        Student stu2 = new Student(1002,"李四", 22);
        Student stu3 = new Student(1003,"王五", 24);
        Student stu4 = new Student(1004,"赵六", 27);

        list.add(stu1);
        list.add(stu2);
        list.add(stu3);
        list.add(stu4);

        System.out.println("学生信息表:" + list);

        System.out.println("输入您的选择:");
        Scanner sc = new Scanner(System.in);
        while(true) {
            int choice = sc.nextInt();
            switch (choice) {
                case 1:
                    System.out.println("请输入您要添加的学生信息:");
                    try {
                        System.out.println("请输入学生学号:");
                        int id = sc.nextInt();
                        System.out.println("请输入学生姓名:");
                        String name = sc.next();
                        System.out.println("请输入学生年龄:");
                        int age = sc.nextInt();
                        sc.nextLine();
                        // 2. 主动校验业务逻辑异常（比如年龄非法），用throw抛出
                        if(id < 0){
                            throw new IllegalArgumentException("学号不合法，请输入正整数学号!");
                        }
                        if(age < 0 || age > 150){
                            throw new AgeOutOfRangeException("年龄超出合法范围！请输入0-150之间的年龄，当前输入：" + age);
                        }

                        Student stu = new Student(id, name, age);
                        list.add(stu);

                        System.out.println("添加成功！现在的列表序列为:");
                        for (Student s : list) {
                            System.out.println(s);
                        }
                    }catch (InputMismatchException e) {
                        // 捕获输入类型错误（比如学号输了字符串）
                        System.out.println("❌ 输入错误：请输入正确的数字类型（学号/年龄必须是整数）");
                        sc.nextLine();
                    }catch (AgeOutOfRangeException e) {
                        // 2. 捕获我们自定义的异常，专门处理年龄越界的情况
                        System.out.println("❌ 年龄校验失败：" + e.getMessage());
                    }catch(IllegalArgumentException e){
                        // 捕获我们主动throw的业务异常
                        System.out.println("❌ 业务错误：" + e.getMessage());
                    }catch (Exception e){
                        // 捕获其他所有未知异常，为兜底处理
                        System.out.println("❌ 学生信息输入有误" + e.getMessage());
                        e.printStackTrace();
                    } finally {
                        // finally：无论是否发生异常，都会执行的代码（比如资源清理）
                        System.out.println("--- 本次添加操作流程结束 ---");
                    }
                    break;
                case 2:
                    for(Object s : list) {
                        System.out.println(s);
                    }
                    break;
                case 3:
                    try {
                        System.out.println("请输入你想查询的学号:");
                        int check_id = sc.nextInt();
                        for (Student s : list) {
                            if (s.getId() == check_id) {
                                System.out.println("学号:" + s.getId() + "," + "姓名:" + s.getName() + "," + "年龄:" + s.getAge() + "岁");
                                return;
                            }
                        }
                        System.out.println("未找到该学号学生！");
                    }catch (InputMismatchException e) {
                        // 捕获输入类型错误（比如学号输了字符串）
                        System.out.println("❌ 输入错误：请输入正确的数字类型（学号/年龄必须是整数）");
                        sc.nextLine();
                    }catch (Exception e){
                        // 捕获其他所有未知异常，为兜底处理
                        System.out.println("❌ 学生信息输入有误" + e.getMessage());
                        e.printStackTrace();
                    } finally {
                        // finally：无论是否发生异常，都会执行的代码（比如资源清理）
                        System.out.println("--- 本次查询操作流程结束 ---");
                    }
                    break;
                case 4:
                    System.out.println("请输入您要删除的学生信息:");
                    System.out.println("请输入学生学号:");
                    int drop_id = sc.nextInt();
                    // 1. 获取迭代器
                    Iterator<Student> it = list.iterator();
                    boolean isRemoved = false;

                    // 2. 用迭代器遍历
                    while (it.hasNext()) {
                        Student s = it.next();
                        if (s.getId() == drop_id) {
                            it.remove(); // 用迭代器的remove()方法，安全无异常
                            isRemoved = true;
                            break;
                        }
                    }

                    // 3. 统一输出结果
                    if (isRemoved) {
                        System.out.println("删除成功！");
                    } else {
                        System.out.println("未找到该学号学生!");
                    }
                    System.out.println("删除更新后的列表序列为:");
                    for(Student s : list){
                        System.out.println(s);
                    }
                    break;
            }
        }
    }

    static class Student {
        int id;
        String name;
        int age;

        public Student(int id, String name, int age) {
            this.id = id;
            this.name = name;
            this.age = age;
        }
        public void showInfo(int id, String name, int age) {
            System.out.println("学号" + id + "的学生叫做:" + name + "," + "今年" + age + "岁");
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

        @Override
        public String toString() {
            return "学号:" + id + "," + "姓名:" + name + "," + "年龄:" + age + "岁";
        }
    }
}
