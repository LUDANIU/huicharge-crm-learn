package com.huicharge.huichargecrm.result;


/**
 * 相应集合码
 */
public class ResultCodes {

    public final static ResultCode OK = new ResultCode(200, "操作成功");

    public final static ResultCode SYSTEM_EXCEPTION = new ResultCode(500, "系统异常");

    public final static ResultCode PARAMETER_EXCEPTION = new ResultCode(501, "参数异常");

    public final static ResultCode OPERATION_EXCEPTION = new ResultCode(502, "操作失败");


    /*
    登陆相关
     */

    public final static ResultCode USER_LOGIN_EXPIRED = new ResultCode(2000, "用户登陆态失效，请重新登陆");

    public final static ResultCode PHONE_OR_PW_EXCEPTION = new ResultCode(2001, "电话号或密码错误");

    public final static ResultCode PHONE_PW_NULL_EXCEPTION = new ResultCode(2002, "电话号和密码不能为空");

    public final static ResultCode PW_NOT_SAME_EXCEPTION = new ResultCode(2003, "两次录入的密码必须相同");

    public final static ResultCode USER_EXIST_EXCEPTION = new ResultCode(2004, "此电话已经被注册");

    public final static ResultCode USER_NOT_EXIST_EXCEPTION = new ResultCode(2005, "用户不存在");
    public final static ResultCode USER_INACTIVE = new ResultCode(2006, "用户已被禁用");


    /**
     * 公司配置相关
     */
    public final static ResultCode COMPANY_CODE_REPEAT = new ResultCode(3001, "公司代码重复");
    public final static ResultCode COMPANY_NOT_EXIST = new ResultCode(3002, "公司不存在");
    public final static ResultCode COMPANY_IN_USE_BY_ACCOUNT = new ResultCode(3002, "公司已被用户引用");
    public final static ResultCode COMPANY_IN_USE_BY_ROLE = new ResultCode(3002, "公司已被角色引用");








}
