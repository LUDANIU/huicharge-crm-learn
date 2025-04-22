package com.huicharge.huichargecrm.service.impl;

import com.huicharge.huichargecrm.dao.IAutomobileSalesServiceShopDao;
import com.huicharge.huichargecrm.model.dto.ShopInsertDTO;
import com.huicharge.huichargecrm.model.dto.ShopModifyDTO;
import com.huicharge.huichargecrm.service.IAutomobileSalesServiceShopService;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

import javax.annotation.Resource;
import java.util.ArrayList;
import java.util.List;

/**
 * @author 鲁昊天
 * @date 2024/12/23
 */
@Slf4j
@Service
public class AutomobileSalesServiceShopServiceImpl implements IAutomobileSalesServiceShopService {
@Resource
private IAutomobileSalesServiceShopDao shopDao;
    @Override
    public Boolean addAutomobileSalesServiceShop(ShopInsertDTO dto) {
        return shopDao.addAutomobileSalesServiceShop(dto);
    }

    @Override
    public Boolean modifyAutomobileSalesServiceShop(ShopModifyDTO dto) {
        return shopDao.modifyAutomobileSalesServiceShop(dto);
    }

    @Override
    public Boolean deleteAutomobileSalesServiceShop(Integer id) {
        return shopDao.deleteAutomobileSalesServiceShop(id);
    }
    public static void main(String[] args) {
     
    }
}
