import java.io.BufferedWriter;
import java.io.FileWriter;
import java.io.IOException;
import java.util.HashMap;
import java.util.Map;

public class Day10_1 {
    public static void main(String[] args) {
        HashMap<String,String> hashMap = new HashMap<String,String>();

        hashMap.put("1001","张三");
        hashMap.put("1002","李四");
        hashMap.put("1003","王五");

        // 写入txt文件
        try(BufferedWriter bw = new BufferedWriter(new FileWriter("student.txt"))){

            // 遍历hashmap
            for(Map.Entry<String,String> entry : hashMap.entrySet()){
                String id = entry.getKey();
                String name = entry.getValue();

                // 写入格式：学号:姓名
                bw.write(id + ":" + name);
                bw.newLine(); // 换行
            }

            System.out.println("学生信息已成功写入 student.txt");

        }catch(IOException e){
            e.printStackTrace();
        }
    }
}
