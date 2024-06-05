
package com.redxun.dict.core.service;

import com.alibaba.fastjson.JSON;
import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.redxun.common.base.db.BaseDao;
import com.redxun.common.base.db.BaseService;
import com.redxun.common.service.impl.SuperServiceImpl;
import com.redxun.dict.core.entity.ProjectRelation;
import com.redxun.dict.core.mapper.ProjectRelationMapper;
import org.springframework.data.redis.core.RedisTemplate;
import org.springframework.stereotype.Service;

import javax.annotation.Resource;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.TimeUnit;
import java.util.stream.Collectors;

/**
 * [万达项目ID与机电项目ID映射表]业务服务类
 */
@Service
public class ProjectRelationServiceImpl extends SuperServiceImpl<ProjectRelationMapper, ProjectRelation> implements BaseService<ProjectRelation> {

    @Resource
    private ProjectRelationMapper projectRelationMapper;

    @Resource
    RedisTemplate redisTemplate;

    @Override
    public BaseDao<ProjectRelation> getRepository() {
        return projectRelationMapper;
    }

    public Map<String, String> getProjectRelationMap() {
        Object value = redisTemplate.opsForValue().get("PROJECT_RELATION");
        if (value != null) {
            return JSON.parseObject(JSON.toJSONString(value), Map.class);
        }

        List<ProjectRelation> list = projectRelationMapper.selectList(new QueryWrapper<>());
        Map<String, String> map = list.stream().collect(Collectors.toMap(ProjectRelation::getProjectId, ProjectRelation::getWdProjectid));
        redisTemplate.opsForValue().set("PROJECT_RELATION", map, 12, TimeUnit.HOURS);
        return map;
    }

    /**
     * 获得plazaId
     * @return
     */
    public Map<String, String> getPlazaRelationMap() {
        Object value = redisTemplate.opsForValue().get("PROJECT_RELATION_PLAZA");
        if (value != null) {
            return JSON.parseObject(JSON.toJSONString(value), Map.class);
        }

        List<ProjectRelation> list = projectRelationMapper.selectList(new QueryWrapper<>());
        Map<String, String> map = list.stream().collect(Collectors.toMap(ProjectRelation::getProjectId, ProjectRelation::getWdPlazaid));
        redisTemplate.opsForValue().set("PROJECT_RELATION_PLAZA", map, 12, TimeUnit.HOURS);
        return map;
    }

    public Map<String, String> getProjectRelationInfo(String projectId) {
        ProjectRelation projectRelation = projectRelationMapper.selectById(projectId);
        if (projectRelation != null) {
            Map<String, String> map = new HashMap<>();
            map.put("projectId", projectRelation.getProjectId());
            map.put("wdProjectid", projectRelation.getWdProjectid());
            map.put("wdPlazaid", projectRelation.getWdPlazaid());
            return map;
        }
        return null;
    }
}
