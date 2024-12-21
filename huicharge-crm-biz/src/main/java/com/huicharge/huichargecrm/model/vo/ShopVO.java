package com.huicharge.huichargecrm.model.vo;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import javax.validation.constraints.NotNull;

/**
 * @author 鲁昊天
 */
@Builder
@NoArgsConstructor
@AllArgsConstructor
@Data
public class ShopVO {
    private Long id;
    private Long carBrandId;
    private String companyName;
    private String provinceCode;
    private String cityCode;
    private String areaCode;
    private String provinceName;
    private String cityName;
    private String areaName;
    private String storeAddress;
    private String consultationHotline;
    private String operatingEntity;
}