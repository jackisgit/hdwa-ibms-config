
package com.redxun.dict.core.service;

import com.redxun.core.entity.GroupProjectParam;
import com.redxun.common.base.db.BaseDao;
import com.redxun.common.base.db.BaseService;
import com.redxun.common.service.impl.SuperServiceImpl;
import com.redxun.dict.core.entity.ConfigSysModule;
import com.redxun.dict.core.mapper.ConfigSysModuleMapper;
import org.springframework.cache.annotation.Cacheable;
import org.springframework.stereotype.Service;

import javax.annotation.Resource;
import java.util.List;

/**
 * [模块与系统的项目配置表]业务服务类
 */
@Service
public class ConfigSysModuleServiceImpl extends SuperServiceImpl<ConfigSysModuleMapper, ConfigSysModule> implements BaseService<ConfigSysModule> {

    @Resource
    private ConfigSysModuleMapper configSysModuleMapper;

    @Override
    public BaseDao<ConfigSysModule> getRepository() {
        return configSysModuleMapper;
    }

    public List<ConfigSysModule> listProjectModule(GroupProjectParam dto) {
        return configSysModuleMapper.listProjectModule(dto.getGroupCode(), dto.getProjectId());
    }

    public List<ConfigSysModule> listProjectModuleBySceneCode(String groupCode, String projectId, String sceneCode) {
        return configSysModuleMapper.listProjectModuleBySceneCode(groupCode, projectId, sceneCode);
    }

    @Cacheable(value = "CONFIG_SYS_MODULE")
    public List<ConfigSysModule> listProjectModuleWithChild(GroupProjectParam dto) {
        List<ConfigSysModule> list = configSysModuleMapper.listProjectModule(dto.getGroupCode(), dto.getProjectId());
        for (ConfigSysModule configSysModule : list) {
            configSysModule.setChildren(configSysModuleMapper.listProjectModuleBySceneCode(dto.getGroupCode(), dto.getProjectId(), configSysModule.getSceneCode()));
        }
        return list;
    }

    public List<ConfigSysModule> listProjectModuleByParams(GroupProjectParam groupProjectParam) {
        return configSysModuleMapper.listProjectModuleByParams(groupProjectParam);
    }
}
