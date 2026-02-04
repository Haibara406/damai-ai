package org.javaup.ai.vo;

import lombok.Data;

/**
 * @description: 聊天记录实体类
 * @author: haibaraiii
 **/
@Data
public class ChatTypeHistoryVo  {
    
    private Long id;
    
    private Integer type;
    
    private String chatId;
    
    private String title;
}
