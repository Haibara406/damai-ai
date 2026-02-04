package org.javaup.ai.vo.result;

import lombok.Data;
import lombok.EqualsAndHashCode;
import org.javaup.ai.vo.result.base.ApiResponse;

import java.io.Serial;
import java.io.Serializable;

/**
 * @description: 创建订单结果返回体
 * @author: haibaraiii
 **/
@EqualsAndHashCode(callSuper = true)
@Data
public class CreateOrderResult extends ApiResponse implements Serializable {
    
    @Serial
    private static final long serialVersionUID = 1L;
    
    private String data;
}
