
/**
 * <pre>
 *
 * 描述：通用数据字典表实体类定义
 * 表:w_config_dictionary
 * 作者：cgd
 * 邮箱:
 * 日期:2023-07-24 16:37:08
 * 版权：万达
 * </pre>
 */
package com.redxun.dict.core.vo;

import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.Data;

import java.util.List;


@Data
public class ConfigDictionaryVo {

    //主键id
    @JsonProperty(value = "dictId")
    private String id;

    //编码,编码中不允许有顶级编码'/'
    private String code;
    //有效状态(1-有效；0-无效)
    @JsonProperty(value = "valid")
    private Short deleted;
    //字典类型
    private String dictType;
    //集团编码
    private String groupCode;
    //名称
    private String name;
    //父级编码，基类编码为'/'
    private String parentCode;
    //项目Id
    private String projectId;
    //
    private String classCode;
    private String ibmsClassCode;
    private String ibmsSceneCode;


}



