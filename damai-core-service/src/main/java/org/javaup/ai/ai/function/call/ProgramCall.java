package org.javaup.ai.ai.function.call;


import cn.hutool.http.HttpRequest;
import com.alibaba.fastjson.JSON;
import jakarta.annotation.Resource;
import org.dromara.easyes.core.conditions.select.LambdaEsQueryWrapper;
import org.dromara.easyes.core.kernel.EsWrappers;
import org.javaup.ai.ai.function.dto.ProgramRecommendFunctionDto;
import org.javaup.ai.ai.function.dto.ProgramSearchFunctionDto;
import org.javaup.ai.dto.ProgramDetailDto;
import org.javaup.ai.enums.BaseCode;
import org.javaup.ai.es.mapper.ProgramMapper;
import org.javaup.ai.utils.StringUtil;
import org.javaup.ai.vo.ProgramSearchVo;
import org.javaup.ai.vo.result.ProgramDetailResultVo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

import java.util.List;
import java.util.Objects;

import static org.javaup.ai.constants.DaMaiConstant.PROGRAM_DETAIL_URL;

/**
 * @description: 节目服务类
 * @author: haibaraiii
 **/
@Component
public class ProgramCall {

    @Resource
    private ProgramMapper programMapper;
    
    public List<ProgramSearchVo> recommendList(ProgramRecommendFunctionDto programRecommendFunctionDto){
        LambdaEsQueryWrapper<ProgramSearchVo> wrapper = EsWrappers.lambdaQuery(ProgramSearchVo.class);
        // 使用matchQuery对text字段进行模糊匹配
        if (StringUtil.isNotEmpty(programRecommendFunctionDto.getAreaName())) {
            wrapper.match(ProgramSearchVo::getAreaName, programRecommendFunctionDto.getAreaName());
        }
        if (StringUtil.isNotEmpty(programRecommendFunctionDto.getProgramCategory())) {
            wrapper.match(ProgramSearchVo::getParentProgramCategoryName, programRecommendFunctionDto.getProgramCategory());
        }
        return programMapper.selectList(wrapper);
    }

    public List<ProgramSearchVo> search(ProgramSearchFunctionDto programSearchFunctionDto){
        LambdaEsQueryWrapper<ProgramSearchVo> wrapper = EsWrappers.lambdaQuery(ProgramSearchVo.class);
        // 使用matchQuery对text字段进行模糊匹配
        if (StringUtil.isNotEmpty(programSearchFunctionDto.getCityName())) {
            wrapper.match(ProgramSearchVo::getAreaName, programSearchFunctionDto.getCityName());
        }
        if (StringUtil.isNotEmpty(programSearchFunctionDto.getActor())) {
            wrapper.match(ProgramSearchVo::getActor, programSearchFunctionDto.getActor());
        }
        if (Objects.nonNull(programSearchFunctionDto.getShowTime())) {
            wrapper.ge(ProgramSearchVo::getShowTime, programSearchFunctionDto.getShowTime());
        }
        return programMapper.selectList(wrapper);
    }

    public ProgramDetailResultVo detail(ProgramDetailDto programDetailDto) {
        String result = HttpRequest.post(PROGRAM_DETAIL_URL)
                .header("no_verify", "true")
                .body(JSON.toJSONString(programDetailDto))
                .timeout(20000)
                .execute().body();
        ProgramDetailResultVo programDetailResultVo = JSON.parseObject(result, ProgramDetailResultVo.class);
        if (!Objects.equals(programDetailResultVo.getCode(), BaseCode.SUCCESS.getCode())) {
            throw new RuntimeException("调用大麦系统查询节目失败");
        }
        return programDetailResultVo;
    }
}