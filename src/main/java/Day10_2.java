import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;
import java.util.HashMap;
import java.util.Map;

public class Day10_2 {
    public static void main(String[] args) {
        HashMap<String,String> stuMap = new HashMap<>();

        try(BufferedReader br = new BufferedReader(new FileReader("student.txt"))){
            String line;

            while((line = br.readLine()) != null){
                String[] arr = line.split(":");

                if(arr.length == 2){
                    String id = arr[0];
                    String name = arr[1];
                    stuMap.put(id,name);
                }
            }

            System.out.println("读取并还原成功!");
            for(Map.Entry<String,String> entry : stuMap.entrySet()){
                System.out.println("学号：" + entry.getKey() + "," + "姓名：" + entry.getValue());
            }
        }catch (Exception e){
            e.printStackTrace();
        }
    }
}
