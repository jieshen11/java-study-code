import java.io.BufferedWriter;
import java.io.FileWriter;
import java.io.IOException;
import java.util.Random;

public class BigTextGenerator {
    public static void main(String[] args) {
        // 配置参数：文件名 + 目标文件大小（单位：MB）
        String filePath = "big_test_file.txt";
        int targetSizeMB = 100; // 这里可以改，比如 100、500、1000 都可以

        generateBigTextFile(filePath, targetSizeMB);
    }

    /**
     * 生成指定大小的大文本文件
     * @param filePath 生成的文件路径
     * @param targetSizeMB 目标文件大小（MB）
     */
    public static void generateBigTextFile(String filePath, int targetSizeMB) {
        // 1MB = 1024 * 1024 字节
        long targetSizeBytes = (long) targetSizeMB * 1024 * 1024;
        long currentSizeBytes = 0;
        Random random = new Random();

        try (BufferedWriter bw = new BufferedWriter(new FileWriter(filePath))) {
            System.out.println("开始生成文件，目标大小：" + targetSizeMB + "MB...");

            while (currentSizeBytes < targetSizeBytes) {
                // 生成一行随机文本
                StringBuilder line = new StringBuilder();
                // 随机长度（20~100字符）
                int lineLength = 20 + random.nextInt(80);
                for (int i = 0; i < lineLength; i++) {
                    // 随机生成大小写字母+数字
                    int type = random.nextInt(3);
                    if (type == 0) {
                        line.append((char) ('a' + random.nextInt(26)));
                    } else if (type == 1) {
                        line.append((char) ('A' + random.nextInt(26)));
                    } else {
                        line.append((char) ('0' + random.nextInt(10)));
                    }
                }
                // 加一个随机数字和换行
                line.append(" | 行号: ").append(currentSizeBytes / 1024).append("KB");
                line.append(System.lineSeparator());

                // 写入一行
                bw.write(line.toString());
                currentSizeBytes += line.length();

                // 每 10MB 打印一次进度
                if (currentSizeBytes % (10 * 1024 * 1024) == 0) {
                    System.out.println("已生成：" + (currentSizeBytes / (1024 * 1024)) + "MB");
                }
            }

            System.out.println("文件生成完成！最终大小：" + (currentSizeBytes / (1024 * 1024)) + "MB");
        } catch (IOException e) {
            e.printStackTrace();
        }
    }
}