package org.javaup.mcp;

import org.dromara.easyes.spring.annotation.EsMapperScan;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

/**
 * @description: 这是一个独立运行的MCP Server
 * @author: haibaraiii
 **/
@SpringBootApplication
@EsMapperScan("org.javaup.mcp.mapper")
public class DaMaiMcpLogApplication {

    public static void main(String[] args) {
        SpringApplication.run(DaMaiMcpLogApplication.class, args);
    }
}
