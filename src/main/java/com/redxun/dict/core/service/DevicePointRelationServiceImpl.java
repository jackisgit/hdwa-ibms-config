//package com.redxun.dict.core.service;
//
//import com.alibaba.fastjson.JSON;
//import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
//import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
//import com.redxun.common.base.db.BaseDao;
//import com.redxun.common.base.db.BaseService;
//import com.redxun.common.service.impl.SuperServiceImpl;
//import com.redxun.dict.core.entity.ConfigPoint;
//import com.redxun.dict.core.entity.DevicePointRelation;
//import com.redxun.dict.core.mapper.ConfigSysModuleMapper;
//import com.redxun.dict.core.mapper.DevicePointRelationMapper;
//import org.apache.commons.lang3.StringUtils;
//import org.springframework.data.redis.core.RedisTemplate;
//import org.springframework.stereotype.Service;
//
//import javax.annotation.Resource;
//import java.util.*;
//import java.util.concurrent.TimeUnit;
//
//@Service
//public class DevicePointRelationServiceImpl extends SuperServiceImpl<DevicePointRelationMapper, DevicePointRelation> implements BaseService<DevicePointRelation> {
//
//    @Resource
//    RedisTemplate<String, List<DevicePointRelation>> redisTemplate;
//
//    @Resource
//    private DevicePointRelationMapper devicePointRelationMapper;
//
//    @Override
//    public BaseDao<DevicePointRelation> getRepository() {
//        return devicePointRelationMapper;
//    }
//
//
//    public List<DevicePointRelation> selectList() {
//        Object value = redisTemplate.opsForValue().get("DEVICE_POINT_RELATION");
//        if (value != null) {
//            return JSON.parseArray(JSON.toJSONString(value), DevicePointRelation.class);
//        }
//        List<DevicePointRelation> list = devicePointRelationMapper.selectList(new QueryWrapper<>());
//        redisTemplate.opsForValue().set("DEVICE_POINT_RELATION", list, 12, TimeUnit.HOURS);
//        return list;
//    }
//
//    /**
//     * 点位编码映射
//     * key: 设备编码_点位编码(慧云)
//     * value: 点位编码(信科)_是否必传
//     */
//    public Map<String, List<String>> queryPointCodeRelationMap(String deviceCode) {
//        Map<String, List<String>> result = new HashMap<>();
//        List<DevicePointRelation> list = selectList();
//        if (StringUtils.isNotBlank(deviceCode)) {
//            list.removeIf(l -> !Objects.equals(l.getDeviceCodeHy(), deviceCode));
//        }
//        list.forEach(data -> {
//            String key = data.getDeviceCodeHy() + "_" + data.getPointCodeHy();
//            String value = data.getPointCodeXk() + "_" + data.getRequiredType();
//            if (result.get(key) == null) {
//                result.put(key, new ArrayList<String>() {{
//                    add(value);
//                }});
//            } else {
//                result.get(key).add(value);
//            }
//        });
//        return result;
//    }
//
//    /**
//     * 点位值
//     * key: 点位编码(信科)
//     * value: 字典值_是否必传
//     */
//    public Map<String, String> queryPointValueMap(String deviceCode) {
//        Map<String, String> result = new HashMap<>();
//        List<DevicePointRelation> list = selectList();
//        if (StringUtils.isNotBlank(deviceCode)) {
//            list.removeIf(l -> !Objects.equals(l.getDeviceCodeHy(), deviceCode));
//        }
//        list.forEach(data -> {
//            result.put(data.getPointCodeXk(), data.getDictValue() + "_" + data.getRequiredType());
//        });
//        return result;
//    }
//
//    /**
//     * 设备类型编码
//     *
//     * @return
//     */
//    public Map<String, String> deviceTypeCodeMap() {
//        Map<String, String> result = new HashMap<>();
//        List<DevicePointRelation> list = selectList();
//        list.forEach(data -> {
//            if(StringUtils.isNotEmpty(data.getDeviceCodeHy())){
//                result.put(data.getDeviceCodeHy(), data.getDeviceTypeCode());
//            }
//        });
//        return result;
//    }
//
//}