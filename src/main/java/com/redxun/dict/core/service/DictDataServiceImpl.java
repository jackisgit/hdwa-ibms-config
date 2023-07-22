
package com.redxun.dict.core.service;

import cn.hutool.core.bean.BeanUtil;
import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.redxun.common.base.db.BaseDao;
import com.redxun.common.base.db.BaseService;
import com.redxun.common.base.search.QueryFilter;
import com.redxun.common.tool.IdGenerator;
import com.redxun.common.service.impl.SuperServiceImpl;
import com.redxun.dict.core.entity.DictData;
import com.redxun.dict.core.mapper.DictDataMapper;
import org.springframework.stereotype.Service;
import java.util.ArrayList;
import java.util.List;
import javax.annotation.Resource;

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
