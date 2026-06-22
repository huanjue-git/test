package com.example.devtooltest.dao.entity;

import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import java.io.Serializable;
import java.util.Date;
import javax.persistence.*;
import lombok.Data;

@Data
@ApiModel("活动定义表")
@Table(name = "mktg_act")
public class MktgActPO implements Serializable {
    /**
     * 主键ID:camp code+camp_version
     */
    @Id
    @Column(name = "camp_id")
    @ApiModelProperty("主键ID:camp code+camp_version")
    private String campId;

    /**
     * 活动编码
     */
    @Column(name = "camp_code")
    @ApiModelProperty("活动编码")
    private String campCode;

    /**
     * 活动名称
     */
    @Column(name = "camp_name")
    @ApiModelProperty("活动名称")
    private String campName;

    /**
     * 创建时间
     */
    @Column(name = "create_time")
    @ApiModelProperty("创建时间")
    private Date createTime;

    /**
     * 修改时间
     */
    @Column(name = "update_time")
    @ApiModelProperty("修改时间")
    private Date updateTime;

    public static final String CAMP_ID = "campId";

    public static final String DB_CAMP_ID = "camp_id";

    public static final String CAMP_CODE = "campCode";

    public static final String DB_CAMP_CODE = "camp_code";

    public static final String CAMP_NAME = "campName";

    public static final String DB_CAMP_NAME = "camp_name";

    public static final String CREATE_TIME = "createTime";

    public static final String DB_CREATE_TIME = "create_time";

    public static final String UPDATE_TIME = "updateTime";

    public static final String DB_UPDATE_TIME = "update_time";

    private static final long serialVersionUID = 1L;

    public static MktgActPO defaultInstance() {
        MktgActPO instance = new MktgActPO();
        return instance;
    }

    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append(getClass().getSimpleName());
        sb.append(" [");
        sb.append("Hash = ").append(hashCode());
        sb.append(", campId=").append(campId);
        sb.append(", campCode=").append(campCode);
        sb.append(", campName=").append(campName);
        sb.append(", createTime=").append(createTime);
        sb.append(", updateTime=").append(updateTime);
        sb.append(", CAMP_ID=").append(CAMP_ID);
        sb.append(", DB_CAMP_ID=").append(DB_CAMP_ID);
        sb.append(", CAMP_CODE=").append(CAMP_CODE);
        sb.append(", DB_CAMP_CODE=").append(DB_CAMP_CODE);
        sb.append(", CAMP_NAME=").append(CAMP_NAME);
        sb.append(", DB_CAMP_NAME=").append(DB_CAMP_NAME);
        sb.append(", CREATE_TIME=").append(CREATE_TIME);
        sb.append(", DB_CREATE_TIME=").append(DB_CREATE_TIME);
        sb.append(", UPDATE_TIME=").append(UPDATE_TIME);
        sb.append(", DB_UPDATE_TIME=").append(DB_UPDATE_TIME);
        sb.append(", serialVersionUID=").append(serialVersionUID);
        sb.append("]");
        return sb.toString();
    }
}