
package com.redxun.dict.core.service;

import com.alibaba.fastjson.JSON;
import com.alibaba.fastjson.JSONObject;
import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.hdwa.core.util.beanUtil.BeanUtils;
import com.redxun.common.base.db.BaseDao;
import com.redxun.common.base.db.BaseService;
import com.redxun.common.service.impl.SuperServiceImpl;
import com.redxun.common.tool.StringUtils;
import com.redxun.dict.core.entity.ConfigDictionary;
import com.redxun.dict.core.mapper.ConfigDictionaryMapper;
import com.redxun.dict.core.vo.ConfigDictionaryVo;
import org.springframework.stereotype.Service;

import javax.annotation.Resource;
import java.util.ArrayList;
import java.util.List;

/**
 * [通用数据字典表]业务服务类
 */
@Service
public class ConfigDictionaryServiceImpl extends SuperServiceImpl<ConfigDictionaryMapper, ConfigDictionary> implements BaseService<ConfigDictionary> {

    @Resource
    private ConfigDictionaryMapper configDictionaryMapper;

    @Override
    public BaseDao<ConfigDictionary> getRepository() {
        return configDictionaryMapper;
    }

    public List<ConfigDictionary> queryByType(QueryWrapper wrapper) {
        QueryWrapper childWrapper = (QueryWrapper) wrapper.clone();
        wrapper.in("PARENT_CODE_", "/");
        List<ConfigDictionary> list = configDictionaryMapper.selectList(wrapper);
        for (ConfigDictionary configDictionary : list) {
            childWrapper.in("PARENT_CODE_", configDictionary.getCode());
            List<ConfigDictionary> childList = configDictionaryMapper.selectList(childWrapper);

            if (childList.size() > 0) {
                List<ConfigDictionaryVo> newChildList = new ArrayList<>();
                for (ConfigDictionary child : childList) {
                    ConfigDictionaryVo vo = new ConfigDictionaryVo();
                    BeanUtils.copy(child, vo);
                    if (StringUtils.isNoneEmpty(child.getObjectData())) {
                        JSONObject objectData = JSON.parseObject(child.getObjectData());
                        vo.setClassCode(objectData.getString("classCode"));
                        vo.setIbmsClassCode(objectData.getString("ibmsClassCode"));
                        vo.setIbmsSceneCode(objectData.getString("ibmsSceneCode"));
                    }
                    newChildList.add(vo);
                }
                configDictionary.setChildren(newChildList);
            }
        }
        return list;
    }
}
