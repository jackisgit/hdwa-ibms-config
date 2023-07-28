
package com.redxun.dict.core.service;

import cn.hutool.core.bean.BeanUtil;
import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.redxun.common.base.db.BaseDao;
import com.redxun.common.base.db.BaseService;
import com.redxun.common.tool.IdGenerator;
import com.redxun.common.service.impl.SuperServiceImpl;
import com.redxun.dict.core.dto.GroupProjectDto;
import com.redxun.dict.core.entity.ConfigSysModule;
import com.redxun.dict.core.mapper.ConfigSysModuleMapper;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;
import javax.annotation.Resource;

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

    public List<ConfigSysModule> listProjectModule(GroupProjectDto dto) {
        return configSysModuleMapper.listProjectModule(dto.getGroupCode(), dto.getProjectId());
    }

    public List<ConfigSysModule> listProjectModuleBySceneCode(String groupCode, String projectId, String sceneCode) {
        return configSysModuleMapper.listProjectModuleBySceneCode(groupCode, projectId, sceneCode);
    }
}
