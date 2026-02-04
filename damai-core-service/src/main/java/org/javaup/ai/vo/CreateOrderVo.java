package org.javaup.ai.vo;

import lombok.Data;

/**
 * @description: 创建订单请求体
 * @author: haibaraiii
 **/
@Data
public class CreateOrderVo {

    private String orderNumber;
    
    private String orderListAddress;
}
