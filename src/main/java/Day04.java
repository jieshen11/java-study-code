public class Day04 {
    public static void main(String[] args) {
        Person p = new Student();
        p.sayHello();
        p.showInfo();
        System.out.println("----------------------------");
        Student stu = new Student("张三", 20, 100);
        stu.sayHello();
        stu.showInfo();
        stu.study();
    }

    static class Person {
        String name;
        int age;
        public Person() {
            this.name = "默认姓名";
            this.age = 0;
        }
        public Person(String name, int age) {
            this.name = name;
            this.age = age;
        }

        public void sayHello(){
            System.out.println("我叫" + name + "," + "我今年" + age + "岁");
        }

        public void showInfo(){
            System.out.println("姓名：" + name + "," + "年龄：" + age + "岁");
        }
    }

    static class Student extends Person {
        int score;

        public Student() {
            super();
            this.score = 0;
        }
        public Student(String name, int age, int score){
            super(name, age);
            this.score = score;
        }

        @Override
        public void sayHello(){
            System.out.println("我叫" + name + "," + "我今年" + age + "岁" + "我的分数为" + score);
        }

        @Override
        public void showInfo(){
            System.out.println("姓名：" + name + "," + "年龄：" + age + "岁" + "," + "学科分数" + score);
        }
        public void study(){
            System.out.println(name + "学科分数得了" + score + "分");
        }
    }
}

