
/**
 * <pre>
 *
 * 描述：万达项目ID与博锐尚格项目ID映射表实体类定义
 * 表:w_project_relation
 * 作者：cgd
 * 邮箱: 
 * 日期:2023-09-04 13:48:50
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


@Setter
@Getter
@Accessors(chain = true)
@TableName(value = "w_project_relation")
public class ProjectRelation  extends BaseExtEntity<java.lang.String> {

    @JsonCreator
    public ProjectRelation() {
    }

    //博锐尚格项目id
    @TableId(value = "project_id",type = IdType.INPUT)
	private String projectId;

    //万达项目id
    @TableField(value = "wd_projectid")
    private String wdProjectid;
    //万达广场ID
    @TableField(value = "wd_plazaid")
    private String wdPlazaid;
    //是否推送大数据(0:否 1:是)
    @TableField(value = "is_push")
    private Short isPush;
    //广场名称
    @TableField(value = "square_name")
    private String squareName;



    @Override
    public String getPkId() {
        return projectId;
    }

    @Override
    public void setPkId(String pkId) {
        this.projectId=pkId;
    }


    /**
    生成子表属性的Array List
    */

}



