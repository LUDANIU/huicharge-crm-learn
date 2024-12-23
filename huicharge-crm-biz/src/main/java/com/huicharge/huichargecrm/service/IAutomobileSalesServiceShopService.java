package com.huicharge.huichargecrm.service;

import com.huicharge.huichargecrm.model.dto.ShopInsertDTO;
import com.huicharge.huichargecrm.model.dto.ShopModifyDTO;

/**
 * @author 鲁昊天
 * @date 2024/12/23
 */
public interface IAutomobileSalesServiceShopService {
    Boolean addAutomobileSalesServiceShop(ShopInsertDTO dto);

    Boolean modifyAutomobileSalesServiceShop(ShopModifyDTO dto);

    Boolean deleteAutomobileSalesServiceShop(Integer id);
}
