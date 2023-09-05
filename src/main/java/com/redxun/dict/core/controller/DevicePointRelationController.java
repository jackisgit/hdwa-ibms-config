//
//package com.redxun.dict.core.controller;
//
//import com.hdwa.core.util.beanUtil.ListConverterUtils;
//import com.redxun.common.annotation.ClassDefine;
//import com.redxun.common.base.db.BaseService;
//import com.redxun.dict.core.entity.ConfigSysModule;
//import com.redxun.dict.core.entity.DevicePointRelation;
//import com.redxun.dict.core.service.DevicePointRelationServiceImpl;
//import com.redxun.web.controller.BaseController;
//import io.swagger.annotations.Api;
//import io.swagger.annotations.ApiOperation;
//import lombok.extern.slf4j.Slf4j;
//import org.springframework.beans.factory.annotation.Autowired;
//import org.springframework.web.bind.annotation.GetMapping;
//import org.springframework.web.bind.annotation.RequestMapping;
//import org.springframework.web.bind.annotation.RestController;
//
//import java.util.List;
//import java.util.Map;
//
//@Slf4j
//@RestController
//@RequestMapping("/config/core/devicePointRelation")
//@Api(tags = "设备点位关系表")
//@ClassDefine(title = "设备点位关系表", alias = "DevicePointRelationController", path = "/config/core/devicePointRelation", packages = "core", packageName = "子系统名称")
//public class DevicePointRelationController extends BaseController<ConfigSysModule> {
//
//    @Autowired
//    DevicePointRelationServiceImpl devicePointRelationService;
//
//
//    @Override
//    public BaseService getBaseService() {
//        return devicePointRelationService;
//    }
//
//    @Override
//    public String getComment() {
//        return "设备点位关系表，数据手动录入";
//    }
//
//
//    /*****************************feign接口 start***************************/
//    @ApiOperation(value = "获取设备点位关系列表", notes = "获取设备点位关系列表")
//    @GetMapping(value = "/list")
//    public List<DevicePointRelation> getDevicePointRelationList() {
//        return new ListConverterUtils(DevicePointRelation.class).converterList(devicePointRelationService.selectList());
//    }
//
//    @ApiOperation(value = "获取慧云设备编码和设备类型编码对应关系", notes = "获取设备点位编码和设备类型编码对应关系")
//    @GetMapping(value = "/getDeviceTypeCodeMap")
//    public Map<String, String> getDeviceTypeCodeMap() {
//        return devicePointRelationService.deviceTypeCodeMap();
//    }
//
//}
//
