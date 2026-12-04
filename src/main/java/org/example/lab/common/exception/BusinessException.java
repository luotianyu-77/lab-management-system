package org.example.lab.common.exception;

/**
 * 业务异常：用于承载校验不通过、状态流转不合法等可预期的业务错误。
 * 由 service 层抛出，controller 层捕获后提示用户，不导致程序崩溃。
 *
 * @author 课设
 */
public class BusinessException extends RuntimeException {

    public BusinessException(String message) {
        super(message);
    }

    public BusinessException(String message, Throwable cause) {
        super(message, cause);
    }
}
