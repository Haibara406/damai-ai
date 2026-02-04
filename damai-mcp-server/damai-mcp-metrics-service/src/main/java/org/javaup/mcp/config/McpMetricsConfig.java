package org.javaup.mcp.config;

import org.javaup.mcp.tool.MetricsQueryMcpTool;
import org.springframework.ai.tool.ToolCallbackProvider;
import org.springframework.ai.tool.method.MethodToolCallbackProvider;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

/**
 * @description: MCP Server配置类 - 注册MCP工具，将指标查询工具暴露给MCP Client
 * @author: haibaraiii
 **/
@Configuration
public class McpMetricsConfig {

    /**
     * 注册MCP工具回调提供者
     * 把metricsQueryMcpTool中的@Tool方法注册为MCP可调用的工具
     */
    @Bean
    public ToolCallbackProvider logQueryToolCallbackProvider(MetricsQueryMcpTool metricsQueryMcpTool) {
        return MethodToolCallbackProvider.builder()
                .toolObjects(metricsQueryMcpTool)
                .build();
    }
}
