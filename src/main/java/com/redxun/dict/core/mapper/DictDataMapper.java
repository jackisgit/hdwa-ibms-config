package com.redxun.dict.core.mapper;

import com.redxun.dict.core.entity.DictData;
import org.apache.ibatis.annotations.Mapper;
import com.redxun.common.base.db.BaseDao;

/**
* 字典数据数据库访问层
*/
@Mapper
public interface DictDataMapper extends BaseDao<DictData> {

}
