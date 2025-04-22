package com.huicharge.huichargecrm.controller;

import cn.hutool.extra.spring.SpringUtil;
import org.springframework.web.bind.annotation.PostMapping;

/**
 * @author 鲁昊天
 * @version 1.0
 * @BelongsProject:huicharge-crm-learn
 * @BelongsPackage:com.huicharge.huichargecrm.controller
 * @Description <p>
 * <strong>提供者：</strong>(业务组提供)
 * <p>
 * <strong>使用者：</strong>(使用业务组，若分方法描述可省略此项)
 * <p>
 * <strong>设计状态：</strong>(支出接口类设计阶段：总体，详细)
 * <p>
 * @CreatTime 2025-0303  15:34
 **/
public class NewController {
    /**
    *@author
    *@date 2025/3/3 15:35
    */
    @PostMapping("/11/22")
    Integer test(){
       System.gc();
        return 1;
    }

    public static void main(String[] args) {
      System.out.println( SpringUtil.getBean("ludn111").toString()) ;
    }
}
