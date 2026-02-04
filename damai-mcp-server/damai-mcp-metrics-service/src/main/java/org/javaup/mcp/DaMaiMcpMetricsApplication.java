package org.javaup.mcp;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

/**
 * @description: 大麦监控指标 MCP Server - 通过 Prometheus API 查询 JVM、内存、线程等指标
 * @author: haibaraiii
 **/
@SpringBootApplication
public class DaMaiMcpMetricsApplication {

    public static void main(String[] args) {
        SpringApplication.run(DaMaiMcpMetricsApplication.class, args);
    }
}
