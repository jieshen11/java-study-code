class StudentThread extends Thread{
    @Override
    public void run() {
        for(int i = 0; i < 3; i ++){
            System.out.println("【学生信息】学号：" + i + "，姓名：张三，年龄：20");
            try{
                Thread.sleep(700);
            }catch(InterruptedException e){
                e.printStackTrace();
            }
        }
    }
}

class LogRunnable implements Runnable{
    @Override
    public void run() {
        for(int i = 0; i < 3; i ++){
            System.out.println("【系统日志】用户登录成功，操作时间：" + System.currentTimeMillis());
            try{
                Thread.sleep(1000);
            }catch(InterruptedException e){
                e.printStackTrace();
            }
        }
    }
}

public class Day12 {
    public static void main(String[] args) {
        // 启动学生线程
        new StudentThread().start();

        // 启动系统日志线程
        new Thread(new LogRunnable()).start();
    }
}

