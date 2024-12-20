package com.huicharge.huichargecrm.service.impl;

import cn.hutool.core.bean.BeanUtil;
import com.huicharge.huichargecrm.exception.BusinessException;
import com.huicharge.huichargecrm.model.dto.ShopInsertDTO;
import com.huicharge.huichargecrm.model.dto.ShopModifyDTO;
import com.huicharge.huichargecrm.model.entity.AutomobileSalesServiceShop;
import com.huicharge.huichargecrm.mapper.AutomobileSalesServiceShopMapper;
import com.huicharge.huichargecrm.result.ResultCodes;
import com.huicharge.huichargecrm.service.IAutomobileSalesServiceShopService;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import org.springframework.stereotype.Service;

/**
 * <p>
 * 4s店铺 服务实现类
 * </p>
 *
 * @author 小牛
 * @since 2024-12-17
 */
@Service
public class AutomobileSalesServiceShopServiceImpl extends ServiceImpl<AutomobileSalesServiceShopMapper, AutomobileSalesServiceShop> implements IAutomobileSalesServiceShopService {
    /*
     *新增4s店
     * */
    @Override
    public Boolean addAutomobileSalesServiceShop(ShopInsertDTO dto) {
        AutomobileSalesServiceShop shop =
                BeanUtil.copyProperties(dto, AutomobileSalesServiceShop.class);
        return this.save(shop);
    }

    /*
     *修改4S店
     * */
    @Override
    public Boolean modifyAutomobileSalesServiceShop(ShopModifyDTO dto) {
        AutomobileSalesServiceShop shop = this.lambdaQuery()
                .eq(AutomobileSalesServiceShop::getId, dto.getId())
                .one();
        if (shop == null) {
            throw new BusinessException(ResultCodes.OPERATION_EXCEPTION);//没有该店铺
        }
        shop = BeanUtil.copyProperties(dto, AutomobileSalesServiceShop.class);
        return null;
    }
}
