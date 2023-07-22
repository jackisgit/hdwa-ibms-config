
/**
 * <pre>
 *
 * 描述：字典数据实体类定义
 * 表:w_dict_data
 * 作者：cgd
 * 邮箱: 
 * 日期:2023-07-22 14:32:57
 * 版权：万达
 * </pre>
 */
package com.redxun.dict.core.entity;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import com.fasterxml.jackson.annotation.JsonCreator;
import com.redxun.common.base.entity.BaseExtEntity;
import lombok.Getter;
import lombok.Setter;
import lombok.experimental.Accessors;
import java.util.ArrayList;
import java.util.List;


@Setter
@Getter
@Accessors(chain = true)
@TableName(value = "w_dict_data")
public class DictData  extends BaseExtEntity<java.lang.String> {

    @JsonCreator
    public DictData() {
    }

    //ID_
    @TableId(value = "ID_",type = IdType.INPUT)
	private String id;

    //字典数据编码
    @TableField(value = "CODE_")
    private String code;
    //创建用户
    @TableField(value = "CREATE_BY_NAME")
    private String createByName;
    //状态
    @TableField(value = "DELETED_")
    private Integer deleted;
    //字典类型ID
    @TableField(value = "DICT_TYPE_ID_")
    private String dictTypeId;
    //字典数据标签
    @TableField(value = "LABEL_")
    private String label;
    //排序号
    @TableField(value = "ORDER_NUM_")
    private Integer orderNum;
    //父节点
    @TableField(value = "PARENT_ID_")
    private String parentId;
    //备注
    @TableField(value = "REMARK_")
    private String remark;
    //字典类型
    @TableField(value = "TYPE_")
    private String type;
    //更新用户
    @TableField(value = "UPDATE_BY_NAME")
    private String updateByName;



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



