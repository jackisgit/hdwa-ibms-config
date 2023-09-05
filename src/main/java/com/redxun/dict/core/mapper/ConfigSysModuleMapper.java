package com.redxun.dict.core.mapper;

import com.redxun.core.entity.GroupProjectParam;
import com.redxun.dict.core.entity.ConfigSysModule;
import org.apache.ibatis.annotations.Mapper;
import com.redxun.common.base.db.BaseDao;
import org.apache.ibatis.annotations.Param;

import java.util.List;

/**
 * 模块与系统的项目配置表数据库访问层
 */
@Mapper
public interface ConfigSysModuleMapper extends BaseDao<ConfigSysModule> {

    List<ConfigSysModule> listProjectModule(@Param("groupCode") String groupCode, @Param("projectId") String projectId);

    List<ConfigSysModule> listProjectModuleBySceneCode(@Param("groupCode") String groupCode, @Param("projectId") String projectId, @Param("sceneCode") String sceneCode);

    List<ConfigSysModule> listProjectModuleByParams(GroupProjectParam groupProjectParam);
}
