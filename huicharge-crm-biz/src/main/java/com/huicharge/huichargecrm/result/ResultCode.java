package com.huicharge.huichargecrm.result;

import lombok.Data;

/**
 * 返回结果编码
 */
@Data
public class ResultCode {
    private String resultCode;
    private String resultMsg;


    public ResultCode(String resultCode, String resultMsg) {
        this.resultCode = resultCode;
        this.resultMsg = resultMsg;
    }

    public ResultCode() {
    }
}
