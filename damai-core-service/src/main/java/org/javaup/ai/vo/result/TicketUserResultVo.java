package org.javaup.ai.vo.result;

import lombok.Data;
import lombok.EqualsAndHashCode;
import org.javaup.ai.vo.TicketUserVo;
import org.javaup.ai.vo.result.base.ApiResponse;

import java.io.Serial;
import java.io.Serializable;
import java.util.List;

/**
 * @description: 票务用户列表结果返回体
 * @author: haibaraiii
 **/
@EqualsAndHashCode(callSuper = true)
@Data
public class TicketUserResultVo extends ApiResponse implements Serializable {
    
    @Serial
    private static final long serialVersionUID = 1L;
    
    private List<TicketUserVo> data;
}
