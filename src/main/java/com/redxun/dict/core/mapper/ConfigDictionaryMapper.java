package com.redxun.dict.core.mapper;

import com.redxun.dict.core.entity.ConfigDictionary;
import org.apache.ibatis.annotations.Mapper;
import com.redxun.common.base.db.BaseDao;

/**
* 通用数据字典表数据库访问层
*/
@Mapper
public interface ConfigDictionaryMapper extends BaseDao<ConfigDictionary> {

}
