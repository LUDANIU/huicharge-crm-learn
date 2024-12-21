package com.huicharge.huichargecrm.model.dto;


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
public class ShopInsertDTO {
    private Long carBrandId;
    @NotNull(message = "公司名称不能为空")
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
