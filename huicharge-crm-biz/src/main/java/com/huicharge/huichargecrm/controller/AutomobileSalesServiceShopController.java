package com.huicharge.huichargecrm.controller;


import com.huicharge.huichargecrm.model.dto.ShopInsertDTO;
import com.huicharge.huichargecrm.model.dto.ShopModifyDTO;
import com.huicharge.huichargecrm.result.Result;
import com.huicharge.huichargecrm.service.IAutomobileSalesServiceShopService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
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
@Slf4j
@RequestMapping("/automobilesalesserviceshop")
public class AutomobileSalesServiceShopController {
    private final IAutomobileSalesServiceShopService shopService;

    /*
    * 新增4S店
    * */
    @PostMapping("add-automobile-sales-service-shop")
    Result<Boolean> addAutomobileSalesServiceShop(@RequestBody @Validated ShopInsertDTO dto) {
        Boolean isSave = shopService.addAutomobileSalesServiceShop(dto);
        return new Result<>(isSave);
    }
    /*
    * 修改4s店
    * */
    @PostMapping("modify-automobile-sales-service-shop")
    Result<Boolean> modifyAutomobileSalesServiceShop(@RequestBody @Validated ShopModifyDTO dto) {
        Boolean isModify = shopService.modifyAutomobileSalesServiceShop(dto);
        return new Result<>(isModify);
    }

}
