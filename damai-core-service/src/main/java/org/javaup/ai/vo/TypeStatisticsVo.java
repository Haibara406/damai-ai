package org.javaup.ai.vo;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;

/**
 * @description: 按类型统计结果
 * @author: haibaraiii
 **/
@Data
@NoArgsConstructor
@AllArgsConstructor
public class TypeStatisticsVo {
    
    /**
     * 请求类型
     */
    private String requestType;
    
    /**
     * 调用次数
     */
    private int calls;
    
    /**
     * Token总数
     */
    private int totalTokens;
    
    /**
     * 预估费用
     */
    private BigDecimal totalCost;
}
