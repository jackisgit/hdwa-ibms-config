
package com.redxun.dict.core.controller;

import com.redxun.common.annotation.ClassDefine;
import com.redxun.common.base.db.BaseService;
import com.redxun.dict.core.entity.ProjectRelation;
import com.redxun.dict.core.service.ProjectRelationServiceImpl;
import com.redxun.web.controller.BaseController;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import java.util.Map;

@Slf4j
@RestController
@RequestMapping("/config/core/projectRelation")
@Api(tags = "万达项目ID与机电项目ID映射表")
@ClassDefine(title = "万达项目ID与机电项目ID映射表", alias = "ProjectRelationController", path = "/config/core/projectRelation", packages = "core", packageName = "子系统名称")
public class ProjectRelationController extends BaseController<ProjectRelation> {

    @Autowired
    ProjectRelationServiceImpl projectRelationService;

    @Override
    public BaseService getBaseService() {
        return projectRelationService;
    }

    @Override
    public String getComment() {
        return "万达项目ID机电项目ID映射表";
    }


    /*****************************feign接口 start***************************/
    @ApiOperation(value = "返回projectId 与 万达ID对应关系", notes = "Map<projectId,wdId>")
    @GetMapping(value = "/getProjectMap")
    public Map<String, String> getProjectRelationMap() {
        return projectRelationService.getProjectRelationMap();
    }

    @ApiOperation(value = "返回projectId 与 工程信息化ID对应关系", notes = "Map<projectId,plazaId>")
    @GetMapping(value = "/getProjectToPlazaMap")
    public Map<String, String> getProjectToPlazaMap() {
        return projectRelationService.getPlazaRelationMap();
    }

    @ApiOperation(value = "返回projectId 与 万达ID对应关系", notes = "返回projectId 与 万达ID对应关系")
    @GetMapping(value = "/getProjectInfo")
    public Map<String, String> getProjectRelationInfo(@RequestParam(value = "projectId") String projectId) {
        return projectRelationService.getProjectRelationInfo(projectId);
    }

}

