
package com.redxun.dict.core.controller;

import com.redxun.common.annotation.ClassDefine;
import com.redxun.common.annotation.MethodDefine;
import com.redxun.common.annotation.ParamDefine;
import com.redxun.common.base.db.BaseService;
import com.redxun.common.base.entity.JsonResult;
import com.redxun.common.constant.HttpMethodConstants;
import com.redxun.common.utils.ExceptionUtil;
import com.redxun.dict.core.dto.ConfigPointQueryDto;
import com.redxun.dict.core.entity.ConfigPoint;
import com.redxun.dict.core.service.ConfigPointServiceImpl;
import com.redxun.web.controller.BaseController;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@Slf4j
@RestController
@RequestMapping("/config/core/configPoint")
@Api(tags = "模块系统设备对象的信息点项目配置表")
@ClassDefine(title = "模块系统设备对象的信息点项目配置表", alias = "ConfigPointController", path = "/config/core/configPoint", packages = "core", packageName = "子系统名称")
public class ConfigPointController extends BaseController<ConfigPoint> {

    @Autowired
    ConfigPointServiceImpl configPointService;


    @Override
    public BaseService getBaseService() {
        return configPointService;
    }

    @Override
    public String getComment() {
        return "模块系统设备对象的信息点项目配置表";
    }

    /**
     * @param configPointQueryDto
     * @return com.redxun.common.base.entity.JsonResult
     * @Description: 根据字典类型查询数据字典
     * @author cgd
     * @date 2023/7/22 2:58 PM
     */
    @MethodDefine(title = "查询信息点配置", path = "/list", method = HttpMethodConstants.POST,
            params = {@ParamDefine(title = "查询条件", varName = "configPointQueryDto")})
    @ApiOperation(value = "查询信息点配置", notes = "查询信息点配置")
    @PostMapping(value = "/list")
    public JsonResult findConfigPointList(@RequestBody ConfigPointQueryDto configPointQueryDto) {
        JsonResult jsonResult = JsonResult.getSuccessResult("返回数据成功!");
        try {
//            QueryWrapper wrapper = new QueryWrapper();
//            wrapper.in("CLASS_CODE_", jsonObject.getString("classCode"));
//            wrapper.in("SCENE_CODE_", jsonObject.getString("sceneCode"));
//            wrapper.in("PROJECT_ID_", jsonObject.getString("projectId"));
//            wrapper.in("POINT_TYPE_", jsonObject.getString("pointType"));
//            wrapper.in("GROUP_CODE_", jsonObject.getString("groupCode"));
//            wrapper.orderByAsc("SORT_NUM_");

            List<ConfigPoint> list = configPointService.findConfigPointList(configPointQueryDto);
            jsonResult.setData(list);
        } catch (Exception ex) {
            jsonResult.setSuccess(false);
            logger.error(ExceptionUtil.getExceptionMessage(ex));
            jsonResult.setMessage(ExceptionUtil.getExceptionMessage(ex));
        }
        return jsonResult;
    }

}

