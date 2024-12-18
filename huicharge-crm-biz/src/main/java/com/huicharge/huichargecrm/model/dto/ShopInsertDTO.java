package com.huicharge.huichargecrm.model.dto;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

/**
 * @author 鲁昊天
 * @date 2024/12/18
 */
@Builder
@NoArgsConstructor
@AllArgsConstructor
@Data
public class ShopInsertDTO {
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
