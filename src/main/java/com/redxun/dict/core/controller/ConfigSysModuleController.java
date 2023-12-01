
package com.redxun.dict.core.controller;

import com.alibaba.fastjson.JSON;
import com.redxun.core.entity.ConfigSysModuleDto;
import com.redxun.core.entity.GroupProjectParam;
import com.redxun.core.util.beanUtil.ListConverterUtils;
import com.redxun.common.annotation.ClassDefine;
import com.redxun.common.annotation.MethodDefine;
import com.redxun.common.annotation.ParamDefine;
import com.redxun.common.base.db.BaseService;
import com.redxun.common.base.entity.JsonResult;
import com.redxun.common.constant.HttpMethodConstants;
import com.redxun.common.utils.ExceptionUtil;
import com.redxun.dict.core.entity.ConfigSysModule;
import com.redxun.dict.core.service.ConfigSysModuleServiceImpl;
import com.redxun.web.controller.BaseController;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import javax.validation.Valid;
import java.util.*;

@Slf4j
@RestController
@RequestMapping("/config/core/configSysModule")
@Api(tags = "模块与系统的项目配置表")
@ClassDefine(title = "模块与系统的项目配置表", alias = "ConfigSysModuleController", path = "/config/core/configSysModule", packages = "core", packageName = "子系统名称")
public class ConfigSysModuleController extends BaseController<ConfigSysModule> {

    @Autowired
    ConfigSysModuleServiceImpl configSysModuleService;


    @Override
    public BaseService getBaseService() {
        return configSysModuleService;
    }

    @Override
    public String getComment() {
        return "模块与系统的项目配置表";
    }

    @MethodDefine(title = "查询项目最新版本已配置有效产品模块", path = "/list", method = HttpMethodConstants.POST,
            params = {@ParamDefine(title = "查询条件", varName = "groupProjectDto")})
    @ApiOperation(value = "查询项目最新版本已配置有效产品模块", notes = "查询项目最新版本已配置有效产品模块")
    @PostMapping(value = "/list")
    public JsonResult findConfigSysModuleList(@Valid @RequestBody GroupProjectParam groupProjectDto) {
        JsonResult jsonResult = JsonResult.getSuccessResult("返回数据成功!");
        try {
            List<ConfigSysModule> list = configSysModuleService.listProjectModule(groupProjectDto);
            jsonResult.setData(list);
        } catch (Exception ex) {
            jsonResult.setSuccess(false);
            logger.error(ExceptionUtil.getExceptionMessage(ex));
            jsonResult.setMessage(ExceptionUtil.getExceptionMessage(ex));
        }
        return jsonResult;
    }

    @MethodDefine(title = "查询项目最新版本已配置有效产品模块及子集", path = "/treeList", method = HttpMethodConstants.POST,
            params = {@ParamDefine(title = "查询条件", varName = "groupProjectDto")})
    @ApiOperation(value = "查询项目最新版本已配置有效产品模块及子集", notes = "查询项目最新版本已配置有效产品模块及子集")
    @PostMapping(value = "/treeList")
    public JsonResult findConfigSysModuleTreeList(@Valid @RequestBody GroupProjectParam groupProjectDto) {
        JsonResult jsonResult = JsonResult.getSuccessResult("返回数据成功!");
        try {
            List<ConfigSysModule> list = configSysModuleService.listProjectModuleWithChild(groupProjectDto);
            jsonResult.setData(list);
        } catch (Exception ex) {
            jsonResult.setSuccess(false);
            logger.error(ExceptionUtil.getExceptionMessage(ex));
            jsonResult.setMessage(ExceptionUtil.getExceptionMessage(ex));
        }
        return jsonResult;
    }

    @MethodDefine(title = "根据产品模块编码查询指定项目已配置的最新版本有效设备类型", path = "/listBySceneCode", method = HttpMethodConstants.GET)
    @ApiOperation(value = "根据产品模块编码查询指定项目已配置的最新版本有效设备类型", notes = "根据产品模块编码查询指定项目已配置的最新版本有效设备类型")
    @GetMapping(value = "/listBySceneCode/{groupCode}/{projectId}/{sceneCode}")
    public JsonResult findConfigSysModuleList(@PathVariable("groupCode") String groupCode, @PathVariable("projectId") String projectId, @PathVariable("sceneCode") String sceneCode) {
        JsonResult jsonResult = JsonResult.getSuccessResult("返回数据成功!");
        try {
            List<ConfigSysModule> list = configSysModuleService.listProjectModuleBySceneCode(groupCode, projectId, sceneCode);
            jsonResult.setData(list);
        } catch (Exception ex) {
            jsonResult.setSuccess(false);
            logger.error(ExceptionUtil.getExceptionMessage(ex));
            jsonResult.setMessage(ExceptionUtil.getExceptionMessage(ex));
        }
        return jsonResult;
    }


    /*****************************feign接口 start***************************/

    @MethodDefine(title = "根据产品模块编码查询指定项目已配置的最新版本有效设备类型", path = "/listByParams", method = HttpMethodConstants.GET,
            params = {@ParamDefine(title = "查询条件", varName = "configPointQueryDto")})
    @ApiOperation(value = "根据产品模块编码查询指定项目已配置的最新版本有效设备类型", notes = "根据产品模块编码查询指定项目已配置的最新版本有效设备类型")
    @PostMapping(value = "/listByParams")
    public List<ConfigSysModuleDto> listProjectModuleByParams(@RequestBody GroupProjectParam groupProjectParam) {
        List<ConfigSysModule> list = configSysModuleService.listProjectModuleByParams(groupProjectParam);
        return new ListConverterUtils(ConfigSysModuleDto.class).converterList(list);
    }

    @ApiOperation(value = "查询项目最新版本已配置有效产品模块", notes = "查询项目最新版本已配置有效产品模块")
    @PostMapping(value = "/treeList/feign")
    public List<ConfigSysModuleDto> findConfigSysModuleTreeListFeign(@RequestBody GroupProjectParam groupProjectParam) {
        List<ConfigSysModule> list = configSysModuleService.listProjectModuleWithChild(groupProjectParam);
        return new ListConverterUtils(ConfigSysModuleDto.class).converterList(list);
    }

}

