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
 * 汽车品牌
 * </p>
 *
 * @author 小牛
 * @since 2024-12-17
 */
@Data
@EqualsAndHashCode(callSuper = false)
@Accessors(chain = true)
@TableName("car_brand")
public class CarBrandDO implements Serializable {

    private static final long serialVersionUID = 1L;

    /**
     * 主键
     */
    @TableId(value = "id", type = IdType.AUTO)
    private Long id;

    /**
     * 首字母
     */
    private String firstLetter;

    /**
     * 名称
     */
    private String name;

    /**
     * 品牌url
     */
    private String logo;

    /**
     * 是否删除
     */
    private Integer isDeleted;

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
