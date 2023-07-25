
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
package com.redxun.dict.core.entity;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonIgnore;
import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonProperty;
import com.redxun.common.base.entity.BaseExtEntity;
import com.redxun.dict.core.vo.ConfigDictionaryVo;
import lombok.Getter;
import lombok.Setter;
import lombok.experimental.Accessors;

import java.util.List;


@Setter
@Getter
@Accessors(chain = true)
@TableName(value = "w_config_dictionary")
@JsonInclude(JsonInclude.Include.NON_NULL)
public class ConfigDictionary  extends BaseExtEntity<java.lang.String> {

    @JsonCreator
    public ConfigDictionary() {
    }

    //主键id
    @JsonProperty(value = "dictId")
    @TableId(value = "ID_",type = IdType.INPUT)
	private String id;

    //编码,编码中不允许有顶级编码'/'
    @TableField(value = "CODE_")
    private String code;
    //有效状态(1-有效；0-无效)
    @JsonProperty(value = "valid")
    @TableField(value = "DELETED_")
    private Short deleted;
    //字典类型
    @TableField(value = "DICT_TYPE_")
    private String dictType;
    //集团编码
    @TableField(value = "GROUP_CODE_")
    private String groupCode;
    //名称
    @TableField(value = "NAME_")
    private String name;
    //json对象数据
    @JsonIgnore
    @TableField(value = "OBJECT_DATA_")
    private String objectData;
    //父级编码，基类编码为'/'
    @TableField(value = "PARENT_CODE_")
    private String parentCode;
    //项目Id
    @TableField(value = "PROJECT_ID_")
    private String projectId;
    //描述
    @JsonIgnore
    @TableField(value = "REMARK_")
    private String remark;
    //展示顺序
    @TableField(value = "SORT_NUM_")
    private Short sortNum;

    @TableField(exist=false)
    private List<ConfigDictionaryVo> children;


    @Override
    public String getPkId() {
        return id;
    }

    @Override
    public void setPkId(String pkId) {
        this.id=pkId;
    }


    /**
    生成子表属性的Array List
    */

}



