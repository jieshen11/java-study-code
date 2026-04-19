import java.util.ArrayList;
public class Day05 {
    public static void main(String[] args) {
        ArrayList<User> lst = new ArrayList<User>();
        User user1 = new User(1001,"张三", 20);
        User user2 = new User(1002,"李四", 22);
        User user3 = new User(1003,"王五", 23);
        User user4 = new User(1004,"赵六", 24);
        User user5 = new User(1005,"钱七", 18);
        lst.add(user1);
        lst.add(user2);
        lst.add(user3);
        lst.add(user4);
        lst.add(user5);

        // 遍历
        for(User user : lst) {
            System.out.println(user);
        }

        // 查找
        System.out.println(lst.get(1));

        // 删除
        lst.remove(lst.size() - 1);
        System.out.println(lst);
    }

}
