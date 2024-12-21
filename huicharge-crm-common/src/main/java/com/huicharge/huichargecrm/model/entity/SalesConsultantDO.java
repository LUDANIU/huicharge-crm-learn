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
 * 销售顾问
 * </p>
 *
 * @author 小牛
 * @since 2024-12-17
 */
@Data
@EqualsAndHashCode(callSuper = false)
@Accessors(chain = true)
@TableName("sales_consultant")
public class SalesConsultantDO implements Serializable {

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
     * 合作状态
     */
    private String collaborationStatus;

    /**
     * 是否聘用
     */
    private Boolean isEmployment;

    /**
     * 电话号码
     */
    private String phoneNumber;

    /**
     * 企业微信昵称
     */
    private String enterpriseWechatNickname;

    /**
     * 在职岗位
     */
    private String appointmentPosition;

    /**
     * 4s店铺ID
     */
    private Long automobileSalesServiceShopId;

    /**
     * 所在4S店名称
     */
    private String automobileSalesServiceShopName;

    /**
     * 汽车品牌id
     */
    private Long carBrandId;

    /**
     * 汽车品牌名称
     */
    private String carBrandName;

    /**
     * 引荐人ID
     */
    private Long businessPromoterId;

    /**
     * 是否删除
     */
    private Boolean deleted;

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
