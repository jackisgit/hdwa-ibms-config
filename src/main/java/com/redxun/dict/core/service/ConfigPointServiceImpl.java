
package com.redxun.dict.core.service;

import com.redxun.common.base.db.BaseDao;
import com.redxun.common.base.db.BaseService;
import com.redxun.common.service.impl.SuperServiceImpl;
import com.redxun.dict.core.dto.ConfigPointQueryDto;
import com.redxun.dict.core.entity.ConfigPoint;
import com.redxun.dict.core.mapper.ConfigPointMapper;
import org.springframework.stereotype.Service;

import javax.annotation.Resource;
import java.util.List;

/**
* [模块系统设备对象的信息点项目配置表]业务服务类
*/
@Service
public class ConfigPointServiceImpl extends SuperServiceImpl<ConfigPointMapper, ConfigPoint> implements BaseService<ConfigPoint> {

    @Resource
    private ConfigPointMapper configPointMapper;

    @Override
    public BaseDao<ConfigPoint> getRepository() {
        return configPointMapper;
    }

    public List<ConfigPoint> findConfigPointList(ConfigPointQueryDto configPointQueryDto) {
        List<ConfigPoint> list = configPointMapper.findConfigPointList(configPointQueryDto);
        //TODO 调用dmp接口对比过滤数据
        return list;
    }
}
