package com.redxun.dict.core.mapper;

import com.redxun.dict.core.dto.ConfigDictionaryQueryDto;
import com.redxun.dict.core.entity.ConfigDictionary;
import org.apache.ibatis.annotations.Mapper;
import com.redxun.common.base.db.BaseDao;

import java.util.List;

/**
* 通用数据字典表数据库访问层
*/
@Mapper
public interface ConfigDictionaryMapper extends BaseDao<ConfigDictionary> {
    List<ConfigDictionary> selectList(ConfigDictionaryQueryDto queryDto);
}
