import java.io.BufferedWriter;
import java.io.FileWriter;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.TimeUnit;

// 多线程异步日志（单例）
public class Logger {
    private static Logger instance;
    private final ExecutorService executor;
    private static final String LOG_FILE = "system.log";
    private final DateTimeFormatter dtf = DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss");

    private Logger() {
        executor = Executors.newSingleThreadExecutor(); // 单线程写日志，避免混乱
    }

    // 单例模式
    public static Logger getInstance() {
        if (instance == null) instance = new Logger();
        return instance;
    }

    // 异步写日志
    public void log(String msg) {
        executor.submit(() -> {
            try (BufferedWriter bw = new BufferedWriter(new FileWriter(LOG_FILE, true))) {
                String time = dtf.format(LocalDateTime.now());
                bw.write("[" + time + "] " + msg);
                bw.newLine();
            } catch (Exception e) {
                System.out.println("日志写入失败");
            }
        });
    }

    // 关闭线程池
    public static void shutdown() {
        if (instance != null) {
            instance.executor.shutdown();
            try {
                instance.executor.awaitTermination(2, TimeUnit.SECONDS);
            } catch (Exception ignored) {}
        }
    }
}