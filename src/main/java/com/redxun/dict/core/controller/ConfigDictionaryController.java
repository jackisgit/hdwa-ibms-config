
package com.redxun.dict.core.controller;

import com.redxun.core.entity.ConfigDictionaryDto;
import com.redxun.common.annotation.ClassDefine;
import com.redxun.common.annotation.MethodDefine;
import com.redxun.common.annotation.ParamDefine;
import com.redxun.common.base.db.BaseService;
import com.redxun.common.base.entity.JsonResult;
import com.redxun.common.constant.HttpMethodConstants;
import com.redxun.common.utils.ExceptionUtil;
import com.redxun.dict.core.entity.ConfigDictionary;
import com.redxun.dict.core.service.ConfigDictionaryServiceImpl;
import com.redxun.web.controller.BaseController;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.HashMap;
import java.util.List;

@Slf4j
@RestController
@RequestMapping("/config/core/dictionary")
@Api(tags = "通用数据字典表")
@ClassDefine(title = "通用数据字典表", alias = "ConfigDictionaryController", path = "/config/core/dictionary", packages = "core", packageName = "子系统名称")
public class ConfigDictionaryController extends BaseController<ConfigDictionary> {

    @Autowired
    ConfigDictionaryServiceImpl configDictionaryService;


    @Override
    public BaseService getBaseService() {
        return configDictionaryService;
    }

    @Override
    public String getComment() {
        return "通用数据字典表";
    }

    /**
     * @param queryDto
     * @return com.redxun.common.base.entity.JsonResult
     * @Description: 根据字典类型查询数据字典
     * @author cgd
     * @date 2023/7/22 2:58 PM
     */
    @MethodDefine(title = "根据字典类型查询数据字典", path = "/queryByType", method = HttpMethodConstants.POST,
            params = {@ParamDefine(title = "查询条件", varName = "jsonObject")})
    @ApiOperation(value = "根据字典类型查询数据字典", notes = "根据字典类型查询数据字典")
    @PostMapping(value = "/queryByType")
    public JsonResult queryByType(@RequestBody ConfigDictionaryDto queryDto) {
        JsonResult jsonResult = JsonResult.getSuccessResult("返回数据成功!");
        try {
            List<ConfigDictionary> list = configDictionaryService.queryByType(queryDto);
            jsonResult.setData(list);
        } catch (Exception ex) {
            jsonResult.setSuccess(false);
            logger.error(ExceptionUtil.getExceptionMessage(ex));
            jsonResult.setMessage(ExceptionUtil.getExceptionMessage(ex));
        }
        return jsonResult;
    }

    /*****************************feign接口 start***************************/
    @ApiOperation(value = "根据字典类型查询数据字典code、name", notes = "根据字典类型查询数据字典")
    @PostMapping(value = "/queryConfigMapByType")
    public HashMap<String, String> queryConfigMapByType(@RequestBody ConfigDictionaryDto queryDto) {
        return configDictionaryService.queryConfigMapByType(queryDto);
    }
}



