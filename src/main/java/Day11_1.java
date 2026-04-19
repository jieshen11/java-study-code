import java.io.FileInputStream;
import java.io.ObjectInputStream;

public class Day11_1 {
    public static void main(String[] args) {
        // 反序列化：从文件读取对象
        try(ObjectInputStream ois = new ObjectInputStream(new FileInputStream("user.txt"))){
            User user = (User) ois.readObject();
            System.out.println("反序列化结果：" + user);
        }catch (Exception e){
            e.printStackTrace();
        }
    }
}
