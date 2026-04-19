import java.io.FileOutputStream;
import java.io.ObjectOutputStream;
import java.util.HashMap;

public class Day11 {
    public static void main(String[] args) {
        User user = new User(1001,"张三",20);

        try(ObjectOutputStream oos = new ObjectOutputStream (new FileOutputStream("user.txt"))){
            oos.writeObject(user);
            System.out.println("序列化成功!");
        }catch (Exception e){
            e.printStackTrace();
        }
    }
}
