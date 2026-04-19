import java.util.HashMap;

public class Day06 {
    public static void main(String[] args) {
        HashMap<String,User> users = new HashMap<String,User>();
        User user1 = new User(1001,"张三", 20);
        User user2 = new User(1002,"李四", 22);
        User user3 = new User(1003,"王五", 23);
        User user4 = new User(1004,"赵六", 24);
        User user5 = new User(1005,"钱七", 18);

        // 存放
        users.put("学生1",user1);
        users.put("学生2",user2);
        users.put("学生3",user3);
        users.put("学生4",user4);
        users.put("学生5",user5);

        // 取值
        System.out.println(users.get("学生1"));
        System.out.println(users.get("学生3"));

        System.out.println("************************");

        for(User u : users.values()){
            // 遍历的结果是无序的
            System.out.println(u);
        }
    }
}
