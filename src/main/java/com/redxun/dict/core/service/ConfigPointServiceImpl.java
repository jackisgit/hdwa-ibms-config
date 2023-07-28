
package com.redxun.dict.core.service;

import cn.hutool.core.bean.BeanUtil;
import com.alibaba.fastjson.JSON;
import com.alibaba.fastjson.JSONObject;
import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.hdwa.core.util.beanUtil.BeanUtils;
import com.redxun.common.base.db.BaseDao;
import com.redxun.common.base.db.BaseService;
import com.redxun.common.tool.IdGenerator;
import com.redxun.common.service.impl.SuperServiceImpl;
import com.redxun.common.tool.StringUtils;
import com.redxun.dict.core.dto.ConfigPointQueryDto;
import com.redxun.dict.core.entity.ConfigDictionary;
import com.redxun.dict.core.entity.ConfigPoint;
import com.redxun.dict.core.mapper.ConfigPointMapper;
import com.redxun.dict.core.vo.ConfigDictionaryVo;
import org.springframework.stereotype.Service;
import java.util.ArrayList;
import java.util.List;
import javax.annotation.Resource;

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
