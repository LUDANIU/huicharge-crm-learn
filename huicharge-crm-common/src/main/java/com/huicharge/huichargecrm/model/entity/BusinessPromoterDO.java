package com.huicharge.huichargecrm.model.entity;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.experimental.Accessors;

import java.io.Serializable;
import java.time.LocalDateTime;

/**
 * <p>
 * 推广业务员
 * </p>
 *
 * @author 小牛
 * @since 2024-12-17
 */
@Data
@EqualsAndHashCode(callSuper = false)
@Accessors(chain = true)
@TableName("business_promoter")
public class BusinessPromoterDO implements Serializable {

    private static final long serialVersionUID = 1L;

    /**
     * 主键
     */
    @TableId(value = "id", type = IdType.AUTO)
    private Long id;

    /**
     * 姓名
     */
    private String name;

    /**
     * 电话
     */
    private String phoneNumber;

    /**
     * 总应邀人数
     */
    private Integer successCount;

    /**
     * 企业微信昵称
     */
    private String enterpriseWechatNickname;

    /**
     * 密码
     */
    private String password;

    /**
     * 拜访次数
     */
    private Integer visitCount;

    /**
     * 是否删除
     */
    private Integer deleted;

    /**
     * 创建人
     */
    private String createBy;

    /**
     * 创建时间
     */
    private LocalDateTime gmtCreate;

    /**
     * 更新人
     */
    private String modifiedBy;

    /**
     * 更新时间
     */
    private LocalDateTime gmtModified;


}
