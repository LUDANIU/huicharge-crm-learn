package com.huicharge.huichargecrm.controller;


import com.huicharge.huichargecrm.model.dto.ShopInsertDTO;
import com.huicharge.huichargecrm.result.Result;
import com.huicharge.huichargecrm.service.IAutomobileSalesServiceShopService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;

import org.springframework.web.bind.annotation.RestController;

/**
 * <p>
 * 4s店铺 前端控制器
 * </p>
 *
 * @author 小牛
 * @since 2024-12-17
 */
@RestController
@RequiredArgsConstructor
@RequestMapping("/automobilesalesserviceshop")
public class AutomobileSalesServiceShopController {
    private final IAutomobileSalesServiceShopService shopService;

    @PostMapping("add-automobile-sales-service-shop")
    Result<Boolean> addAutomobileSalesServiceShop(ShopInsertDTO dto) {
        Boolean isSave = shopService.addAutomobileSalesServiceShop(dto);
        return new Result<>(isSave);
    }

}
