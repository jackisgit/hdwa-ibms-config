package com.redxun.dict.core.dto;

import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

import javax.validation.constraints.NotBlank;

/**
 * @author cgd
 * @Description:项目配置信息点查询参数
 * @return
 * @date 2023/7/28 11:19 AM
 */
@Data
public class ConfigPointQueryDto {

    //@NotBlank(message = "集团编码不可为空")
    @ApiModelProperty(value = "集团编码", required = true)
    private String groupCode;

    @NotBlank(message = "项目ID不可为空")
    @ApiModelProperty(value = "项目ID", required = true)
    private String projectId;

    @ApiModelProperty(value = "产品模块编码")
    private String sceneCode;

    @ApiModelProperty(value = "设备类型编码")
    private String classCode;

    @ApiModelProperty(value = "信息点名称")
    private String pointName;

    @ApiModelProperty(value = "信息点编码")
    private String pointCode;

    @ApiModelProperty(value = "信息点类型（0：基本参数；1：设定参数；2：运行参数）")
    private Integer pointType;

    @ApiModelProperty(value = "版本表主键")
    private String versionId;

    @ApiModelProperty(value = "信息点是否显示 0：显示 1：隐藏")
    private Integer isShow;

    @ApiModelProperty(value = "系统编码")
    private String sysCode;

    @ApiModelProperty(value = "设备类型缩写编码")
    private String classAbbrCode;

}
