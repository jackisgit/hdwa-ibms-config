package com.redxun.dict.core.mapper;

import com.redxun.dict.core.entity.ProjectRelation;
import org.apache.ibatis.annotations.Mapper;
import com.redxun.common.base.db.BaseDao;

/**
* 万达项目ID与博锐尚格项目ID映射表数据库访问层
*/
@Mapper
public interface ProjectRelationMapper extends BaseDao<ProjectRelation> {

}
