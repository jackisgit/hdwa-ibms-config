
package com.redxun.dict.core.service;

import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.redxun.common.base.db.BaseDao;
import com.redxun.common.base.db.BaseService;
import com.redxun.common.service.impl.SuperServiceImpl;
import com.redxun.dict.core.entity.DictData;
import com.redxun.dict.core.mapper.DictDataMapper;
import org.springframework.stereotype.Service;

import javax.annotation.Resource;
import java.util.List;

/**
* [字典数据]业务服务类
*/
@Service
public class DictDataServiceImpl extends SuperServiceImpl<DictDataMapper, DictData> implements BaseService<DictData> {

    @Resource
    private DictDataMapper dictDataMapper;

    @Override
    public BaseDao<DictData> getRepository() {
        return dictDataMapper;
    }

    public List<DictData> queryByType(QueryWrapper wrapper) {
       return dictDataMapper.selectList(wrapper);
    }
}
