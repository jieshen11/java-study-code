import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.FileReader;
import java.io.FileWriter;

public class Day11_2 {
    public static void main(String[] args) {
        String sourcePath = "big_test_file.txt";
        String targetPath = "target.txt";

        try(BufferedReader br = new BufferedReader(new FileReader(sourcePath));
            BufferedWriter bw = new BufferedWriter(new FileWriter(targetPath))
            // 构造方法指定缓冲区大小（比如 16KB、32KB，单位：字节）,想处理中文，加入"UTF_8"
            //BufferedReader br = new BufferedReader(new FileReader(sourcePath), 16 * 1024);
            //BufferedWriter bw = new BufferedWriter(new FileWriter(targetPath), 16 * 1024)
            ) {
            String line;
            while((line = br.readLine()) != null){
                bw.write(line);
                bw.newLine();
            }

            System.out.println("大文本文件已复制完毕!");
        }catch (Exception e){
            e.printStackTrace();
        }
    }
}
