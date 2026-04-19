package exception;

public class AgeOutOfRangeException extends RuntimeException {
    private int errorCode = 1001; // 自定义错误码，方便前端/日志识别

    public AgeOutOfRangeException(){
        super();
    }

    // 2. 带错误信息的构造方法（最常用）
    public AgeOutOfRangeException(String message){
        super(message);
    }

    // 3. 带异常原因的构造方法（用于异常包装，可选）
    public AgeOutOfRangeException(String message, Throwable cause){
        super(message, cause);
    }

    public int getErrorCode(){
        return errorCode;
    }
}
