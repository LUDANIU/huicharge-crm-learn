package com.huicharge.huichargecrm.service;

import com.huicharge.huichargecrm.model.dto.ShopInsertDTO;
import com.huicharge.huichargecrm.model.dto.ShopModifyDTO;
import com.huicharge.huichargecrm.model.entity.AutomobileSalesServiceShopDO;
import com.baomidou.mybatisplus.extension.service.IService;

/**
 * <p>
 * 4s店铺 服务类
 * </p>
 *
 * @author 小牛
 * @since 2024-12-17
 */
public interface IAutomobileSalesServiceShopService extends IService<AutomobileSalesServiceShopDO> {
    /*
     *新增4S店
     * */
    Boolean addAutomobileSalesServiceShop(ShopInsertDTO dto);

    /*
     *修改4S店
     * */
    Boolean modifyAutomobileSalesServiceShop(ShopModifyDTO dto);

    /*
     *软删除4S店
     * */
    Boolean deleteAutomobileSalesServiceShop(Integer id);
}
