import java.io.Serializable;

public class Student implements Serializable {
    private static final long serialVersionUID = 1L;

    String id;
    String name;
    int age;
    String gender;

    public Student(String id, String name, int age, String gender) {
        this.id = id;
        this.name = name;
        this.age = age;
        this.gender = gender;
    }

    public String getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public int getAge() {
        return age;
    }

    public String getGender() {
        return gender;
    }

    @Override
    public String toString() {
        return "Student{" +
                "学号='" + id + '\'' +
                ", 姓名='" + name + '\'' +
                ", 年龄=" + age +
                ", 性别='" + gender + '\'' +
                '}';
    }

    public void setId(String id) {
        this.id = id;
    }

    public void setName(String newName) {
        this.name = newName;

    }

    public void setAge(int newAge) {
        this.age = newAge;
    }

    public void setGender(String Gender) {
        this.gender = Gender;
    }
}
