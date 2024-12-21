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
 * 拜访记录
 * </p>
 *
 * @author 小牛
 * @since 2024-12-17
 */
@Data
@EqualsAndHashCode(callSuper = false)
@Accessors(chain = true)
@TableName("visit_record")
public class VisitRecordDO implements Serializable {

    private static final long serialVersionUID = 1L;

    /**
     * 主键
     */
    @TableId(value = "id", type = IdType.AUTO)
    private Long id;

    /**
     * 预计时间
     */
    private String bookTime;

    /**
     * 是否完成
     */
    private Boolean isCompleted;

    /**
     * 拜访人员id
     */
    private Long businessPromoterId;

    /**
     * 同行人员id
     */
    private String colleaguesId;

    /**
     * 门店的id
     */
    private Long automobileSalesServiceShopId;

    /**
     * 拜访详情
     */
    private String visitDetails;

    /**
     * 是否删除
     */
    private Boolean isDeleted;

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
