import java.io.File;
import java.io.IOException;

public class Day10 {
    public static void main(String[] args) {
        File file = new File("test.txt");
        File dir = new File("testDir");

        checkFile(file);

        File new_file = new File("new_file.txt");
        renameFile(file,new_file);
    }

    // 创建文件
    public static void createFile(File file){
        try{
            if (file.createNewFile()) {
                System.out.println("文件创建成功：" + file.getName());
            } else {
                System.out.println("文件已存在：" + file.getName());
            }
        }catch (IOException e){
            System.out.println("文件创建失败!");
            e.printStackTrace();
        }
    }

    // 创建文件夹
    public static void createDirectory(File dir){
        if(dir.mkdir()){
            System.out.println("文件创建成功" + dir.getName());
        }
        else{
            System.out.println("文件已存在" + dir.getName());
        }
    }

    // 删除文件
    public static void deleteFile(File file) {
        if (file.delete()) {
            System.out.println("文件删除成功：" + file.getName());
        } else {
            System.out.println("文件删除失败");
        }
    }

    // 删除文件夹（必须是空文件夹）
    public static void deleteDirectory(File dir) {
        if (dir.delete()) {
            System.out.println("文件夹删除成功：" + dir.getName());
        } else {
            System.out.println("文件夹删除失败（非空文件夹无法直接删除）");
        }
    }

    // 更改文件名
    public static void renameFile(File oldFile,File newFile){
        if(oldFile.renameTo(newFile)){
            System.out.println("修改文件名称成功：" + oldFile.getName() + "->" + newFile.getName());
        }
    }

    // 查：文件信息（是否存在、路径、大小等）
    public static void checkFile(File file) {
        System.out.println("\n===== 文件信息查询 =====");
        System.out.println("是否存在：" + file.exists());
        System.out.println("文件名：" + file.getName());
        System.out.println("绝对路径：" + file.getAbsolutePath());
        System.out.println("是否是文件：" + file.isFile());
        System.out.println("是否是文件夹：" + file.isDirectory());
        System.out.println("文件大小(字节)：" + file.length());
    }


}
