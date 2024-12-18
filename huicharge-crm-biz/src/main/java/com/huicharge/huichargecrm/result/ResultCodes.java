package com.huicharge.huichargecrm.result;


/**
 * 相应集合码
 */
public class ResultCodes {

    public final static ResultCode OK = new ResultCode("200", "操作成功");

    public final static ResultCode SYSTEM_EXCEPTION = new ResultCode("500", "系统异常");

    public final static ResultCode PARAMETER_EXCEPTION = new ResultCode("501", "参数异常");

    public final static ResultCode OPERATION_EXCEPTION = new ResultCode("502", "操作失败");


    /*
    登陆相关
     */

    public final static ResultCode USER_LOGIN_EXPIRED = new ResultCode("2000", "用户登陆态失效，请重新登陆");

    public final static ResultCode PHONE_OR_PW_EXCEPTION = new ResultCode("2001", "电话号或密码错误");

    public final static ResultCode PHONE_PW_NULL_EXCEPTION = new ResultCode("2002", "电话号和密码不能为空");

    public final static ResultCode PW_NOT_SAME_EXCEPTION = new ResultCode("2003", "两次录入的密码必须相同");

    public final static ResultCode USER_EXIST_EXCEPTION = new ResultCode("2004", "此电话已经被注册");

    public final static ResultCode USER_NOT_EXIST_EXCEPTION = new ResultCode("2005", "用户不存在");
    public final static ResultCode USER_INACTIVE = new ResultCode("2006", "用户已被禁用");


    /**
     * 公司配置相关
     */
    public final static ResultCode COMPANY_CODE_REPEAT = new ResultCode("3001", "公司代码重复");
    public final static ResultCode COMPANY_NOT_EXIST = new ResultCode("3002", "公司不存在");
    public final static ResultCode COMPANY_IN_USE_BY_ACCOUNT = new ResultCode("3002", "公司已被用户引用");
    public final static ResultCode COMPANY_IN_USE_BY_ROLE = new ResultCode("3002", "公司已被角色引用");


    /**
     * 角色相关
     */
    public final static ResultCode ROLE_CODE_EXIST = new ResultCode("4001", "角色编码已存在");
    public final static ResultCode ROLE_NOT_EXIST = new ResultCode("4002", "角色信息不存在");
    public final static ResultCode ROLE_NOT_IN_COMPANY = new ResultCode("4003", "所选的角色与公司不匹配");
    public final static ResultCode ROLE_USED_BY_USER = new ResultCode("4004", "所选的角色已被用户引用");


    /**
     * 账户相关
     */
    public final static ResultCode ACCOUNT_PHONE_EXIST = new ResultCode("5001", "手机号已注册");
    public final static ResultCode ACCOUNT_NOT_EXIST = new ResultCode("5002", "账户信息不存在");
    public final static ResultCode ACCOUNT_SAVE_ERROR = new ResultCode("5003", "账号保存失败");
    public final static ResultCode ACCOUNT_ALREADY_DELETED = new ResultCode("5004", "账户已经是删除状态，无法再次删除");
    public final static ResultCode ACCOUNT_RESET_PWD_ERROR = new ResultCode("5005", "账户重置密码失败，请联稍后重试");
    public final static ResultCode ACCOUNT_OLD_PWD_ERROR = new ResultCode("5006", "原密码不正确，请重新输入");
    public final static ResultCode ACCOUNT_CHANGE_PWD_ERROR = new ResultCode("5007", "密码修改失败，请联稍后重试");
    public final static ResultCode NEW_PASSWORD_EQUALS_OLD_PASSWORD = new ResultCode("5008", "新密码与旧密码相同");

    /**
     * app客户相关 customer
     */
    public final static ResultCode PHONE_EXIST_EXCEPTION = new ResultCode("6001", "手机号已经存在，无法创建用户");

    /**
     * 权限相关 customer
     */
    public final static ResultCode PERMISSION_NOT_EXISTS = new ResultCode("7001", "权限不存在");


    /**
     * 远程勘测单相关
     */
    public final static ResultCode REMOTE_SURVEY_INFO_NOT_EXISTS = new ResultCode("8001", "勘测结果信息不存在");

    public final static ResultCode REMOTE_SURVEY_NOT_EXISTS = new ResultCode("8002", "远程勘测单不存在");
    public final static ResultCode REMOTE_SURVEY_SAVE_EXCEPTION = new ResultCode("8003", "远程勘测单创建失败");
    public final static ResultCode REMOTE_SURVEY_MODIFY_EXCEPTION = new ResultCode("8004", "远程勘测单更新失败");





}
