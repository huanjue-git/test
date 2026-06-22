package com.example.devtooltest.dao.entity;

import java.io.Serializable;
import java.util.Date;
import javax.persistence.*;
import lombok.Data;

@Data
@Table(name = "mktg_act")
public class MktgActPO implements Serializable {
    /**
     * 主键ID:camp code+camp_version
     */
    @Id
    @Column(name = "camp_id")
    private String campId;

    /**
     * 活动编码
     */
    @Column(name = "camp_code")
    private String campCode;

    /**
     * 活动名称
     */
    @Column(name = "camp_name")
    private String campName;

    /**
     * 创建时间
     */
    @Column(name = "create_time")
    private Date createTime;

    /**
     * 修改时间
     */
    @Column(name = "update_time")
    private Date updateTime;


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
        sb.append("]");
        return sb.toString();
    }
}