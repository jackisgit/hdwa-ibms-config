
package com.redxun.dict.core.controller;

import com.alibaba.fastjson.JSON;
import com.redxun.common.base.db.BaseService;
import com.redxun.dict.core.entity.ConfigSysModule;
import com.redxun.dict.core.service.ConfigSysModuleServiceImpl;
import com.redxun.web.controller.BaseController;
import io.swagger.annotations.Api;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.*;

@Slf4j
@RestController
@RequestMapping("/openApi")
@Api(tags = "开放接口")
public class OpenApiController extends BaseController<ConfigSysModule> {

    @Autowired
    ConfigSysModuleServiceImpl configSysModuleService;


    @Override
    public BaseService getBaseService() {
        return configSysModuleService;
    }

    @Override
    public String getComment() {
        return null;
    }

    @PostMapping(value = "/callback")
    public String callback(Map params) {
        log.info("接收参数:{}", JSON.toJSONString(params));
        return "{\"error\":0}";
    }

}

