
package com.redxun.dict.core.controller;

import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.redxun.common.annotation.ClassDefine;
import com.redxun.common.annotation.MethodDefine;
import com.redxun.common.annotation.ParamDefine;
import com.redxun.common.base.db.BaseService;
import com.redxun.common.base.entity.JsonPageResult;
import com.redxun.common.base.entity.QueryData;
import com.redxun.common.base.search.QueryFilter;
import com.redxun.common.base.search.QueryFilterBuilder;
import com.redxun.common.constant.HttpMethodConstants;
import com.redxun.common.utils.ContextUtil;
import com.redxun.common.utils.ExceptionUtil;
import com.redxun.dict.core.entity.DictData;
import com.redxun.dict.core.service.DictDataServiceImpl;
import com.baomidou.mybatisplus.core.toolkit.ObjectUtils;
import com.redxun.common.base.entity.JsonResult;
import com.redxun.common.tool.StringUtils;
import com.redxun.web.controller.BaseController;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.Arrays;
import java.util.List;

@Slf4j
@RestController
@RequestMapping("/config/core/dictData")
@Api(tags = "字典数据")
@ClassDefine(title = "字典数据", alias = "DictDataController", path = "/config/core/dictData", packages = "core", packageName = "子系统名称")
public class DictDataController extends BaseController<DictData> {

    @Autowired
    DictDataServiceImpl dictDataService;


    @Override
    public BaseService getBaseService() {
        return dictDataService;
    }

    @Override
    public String getComment() {
        return "字典数据";
    }


    /**
     * @param dictType
     * @return com.redxun.common.base.entity.JsonResult
     * @Description: 根据字典类型查询数据字典
     * @author cgd
     * @date 2023/7/22 2:58 PM
     */
    @MethodDefine(title = "根据字典类型查询数据字典", path = "/queryByType", method = HttpMethodConstants.GET,
            params = {@ParamDefine(title = "查询条件", varName = "queryData")})
    @ApiOperation(value = "根据字典类型查询数据字典", notes = "根据字典类型查询数据字典")
    @PostMapping(value = "/queryByType")
    public JsonResult queryByType(@RequestParam(value = "dictType") String dictType) {
        JsonResult jsonResult = JsonResult.getSuccessResult("返回数据成功!");
        try {
            QueryWrapper wrapper = new QueryWrapper();
            wrapper.in("TYPE_", dictType);
            List<DictData> list = dictDataService.queryByType(wrapper);
            jsonResult.setData(list);
        } catch (Exception ex) {
            jsonResult.setSuccess(false);
            logger.error(ExceptionUtil.getExceptionMessage(ex));
            jsonResult.setMessage(ExceptionUtil.getExceptionMessage(ex));
        }
        return jsonResult;
    }

}

