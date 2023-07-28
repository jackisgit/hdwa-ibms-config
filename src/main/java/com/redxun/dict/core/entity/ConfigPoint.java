
/**
 * <pre>
 *
 * 描述：模块系统设备对象的信息点项目配置表实体类定义
 * 表:w_config_point
 * 作者：cgd
 * 邮箱:
 * 日期:2023-07-28 07:59:27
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

import java.util.ArrayList;
import java.util.List;


@Setter
@Getter
@Accessors(chain = true)
@TableName(value = "w_config_point")
@JsonInclude(JsonInclude.Include.NON_NULL)
public class ConfigPoint extends BaseExtEntity<java.lang.String> {

    @JsonCreator
    public ConfigPoint() {
    }

    //主键
    @TableId(value = "ID_", type = IdType.INPUT)
    private String id;

    //是否批量控制（1:是; 0:否）
    @TableField(value = "BATCH_CTRL_")
    private Integer batchCtrl;
    //设备类型缩写编码
    @TableField(value = "CLASS_ABBR_CODE_")
    private String classAbbrCode;
    //设备类型全拼编码
    @TableField(value = "CLASS_CODE_")
    private String classCode;
    //设备类型名称
    @TableField(value = "CLASS_NAME_")
    private String className;
    //信息点编制日期
    @TableField(value = "CREATE_DATA_")
    private String createData;
    //数据源
    @TableField(value = "DATA_SOURCE_")
    private String dataSource;
    //数据类型
    @TableField(value = "DATA_TYPE_")
    private String dataType;
    //数据状态（0: 新增;1:修改;2:删除）
    @TableField(value = "DELETED_")
    private Integer deleted;
    //字典选择
    @TableField(value = "DICT_VALUE_")
    private String dictValue;
    //信息点阶段
    @TableField(value = "INFO_STAGE_")
    private String infoStage;
    //是否默认显示（1:是; 0:否）
    @TableField(value = "IS_SHOW_")
    private Integer isShow;
    //是否关键信息点（1:是; 0:否）
    @TableField(value = "KEY_POINT_")
    private Integer keyPoint;
    //信息点别名
    @TableField(value = "POINT_ALIAS_")
    private String pointAlias;
    //信息点编码
    @TableField(value = "POINT_CODE_")
    private String pointCode;
    //信息点名称
    @TableField(value = "POINT_NAME_")
    private String pointName;
    //信息点是否显示 （1:是; 0:否）
    @TableField(value = "POINT_STATUS_")
    private Integer pointStatus;
    //信息点类型（0：基本参数；1：设定参数；2：运行参数）
    @TableField(value = "POINT_TYPE_")
    private Integer pointType;
    //备注
    @TableField(value = "REMARK_")
    private String remark;
    //产品模块编码
    @TableField(value = "SCENE_CODE_")
    private String sceneCode;
    //产品模块名称
    @TableField(value = "SCENE_NAME_")
    private String sceneName;
    //顺序
    @TableField(value = "SORT_NUM_")
    private Integer sortNum;
    //标准状态（1:标准;2:新增）
    @TableField(value = "STANDARD_STATUS_")
    private String standardStatus;
    //系统编码
    @TableField(value = "SYS_CODE_")
    private String sysCode;
    //系统名称
    @TableField(value = "SYS_NAME_")
    private String sysName;
    //单位
    @TableField(value = "UNIT_")
    private String unit;
    //取值范围
    @TableField(value = "VALUE_RANGE_")
    private String valueRange;
    //config_project_version表ID
    @TableField(value = "VERSION_ID_")
    private String versionId;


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



