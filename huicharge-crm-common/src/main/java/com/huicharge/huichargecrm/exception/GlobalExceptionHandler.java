package com.huicharge.huichargecrm.exception;

import com.huicharge.huichargecrm.result.Result;
import com.huicharge.huichargecrm.result.ResultCode;
import com.huicharge.huichargecrm.result.ResultCodes;
import lombok.extern.slf4j.Slf4j;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.ResponseBody;
import org.springframework.web.bind.annotation.RestControllerAdvice;

/**
 * @author 鲁昊天
 * @date 2024/12/19
 */
@RestControllerAdvice
@Slf4j
public class GlobalExceptionHandler {
    /*
     *业务异常处理
     * */
    @ResponseBody
    @ExceptionHandler(BusinessException.class)
    public Result<?> businessExceptionHandler(BusinessException e) {
        log.error("业务异常捕获：{}", e.getMessage());
        return new Result(new ResultCode(e.getCode(), e.getMessage()));
    }

    /**
     * 全局未知异常
     */
    @ResponseBody
    @ExceptionHandler(Exception.class)
    public Result<String> exceptionHandler(Exception e) {
        log.error("全局未知异常捕获：{}", e.getMessage());
        return new Result<>(ResultCodes.SYSTEM_EXCEPTION);
    }
}

