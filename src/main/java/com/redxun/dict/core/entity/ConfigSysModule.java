
/**
 * <pre>
 *
 * 描述：模块与系统的项目配置表实体类定义
 * 表:w_config_sys_module
 * 作者：cgd
 * 邮箱:
 * 日期:2023-07-28 14:50:27
 * 版权：万达
 * </pre>
 */
package com.redxun.dict.core.entity;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonInclude;
import com.redxun.common.base.entity.BaseExtEntity;
import lombok.Getter;
import lombok.Setter;
import lombok.experimental.Accessors;

import java.util.List;


@Setter
@Getter
@Accessors(chain = true)
@TableName(value = "w_config_sys_module")
@JsonInclude(JsonInclude.Include.NON_NULL)
public class ConfigSysModule extends BaseExtEntity<java.lang.String> {

    @JsonCreator
    public ConfigSysModule() {
    }

    //主键
    @TableId(value = "ID_", type = IdType.INPUT)
    private String id;

    //产品模块名称
    @TableField(value = "SCENE_NAME_")
    private String sceneName;
    //产品模块编码
    @TableField(value = "SCENE_CODE_")
    private String sceneCode;
    //设备类型名称
    @TableField(value = "CLASS_NAME_")
    private String className;
    //设备类型全拼编码
    @TableField(value = "CLASS_CODE_")
    private String classCode;
    //设备类型缩写编码
    @TableField(value = "CLASS_ABBR_CODE_")
    private String classAbbrCode;
    //对象类型
    @TableField(value = "OBJ_TYPE_")
    private String objType;
    //所属系统名称
    @TableField(value = "SYS_NAME_")
    private String sysName;
    //所属系统编码
    @TableField(value = "SYS_CODE_")
    private String sysCode;
    //所属系统ID
    @TableField(value = "SYS_ID_")
    private String sysId;
    //应交付的系统图数量
    @TableField(value = "SYSGRAPH_NUM_")
    private Integer sysgraphNum;
    //应交付对象数量
    @TableField(value = "OBJ_NUM_")
    private Integer objNum;
    //是否有效（0：无效 1：有效）
    @TableField(value = "DELETED_")
    private Integer deleted;
    //config_project_version表ID
    @TableField(value = "VERSION_ID_")
    private String versionId;
    //顺序
    @TableField(value = "SORT_NUM_")
    private Integer sortNum;

    @TableField(exist = false)
    private List<ConfigSysModule> children;


    @Override
    public String getPkId() {
        return id;
    }

    @Override
    public void setPkId(String pkId) {
        this.id = pkId;
    }


    /**
     生成子表属性的Array List
     */

}



