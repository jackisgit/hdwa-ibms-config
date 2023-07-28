package com.redxun.dict.core.mapper;

import com.redxun.common.base.db.BaseDao;
import com.redxun.dict.core.dto.ConfigPointQueryDto;
import com.redxun.dict.core.entity.ConfigPoint;
import org.apache.ibatis.annotations.Mapper;

import java.util.List;

/**
* 模块系统设备对象的信息点项目配置表数据库访问层
*/
@Mapper
public interface ConfigPointMapper extends BaseDao<ConfigPoint> {

    List<ConfigPoint> findConfigPointList(ConfigPointQueryDto configPointQueryDto);
}
