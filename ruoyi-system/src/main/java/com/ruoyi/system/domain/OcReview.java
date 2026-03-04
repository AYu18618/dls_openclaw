package com.ruoyi.system.domain;

import org.apache.commons.lang3.builder.ToStringBuilder;
import org.apache.commons.lang3.builder.ToStringStyle;
import com.ruoyi.common.annotation.Excel;
import com.ruoyi.common.core.domain.BaseEntity;

/**
 * 实例评价对象 oc_review
 * 
 * @author ruoyi
 * @date 2026-03-04
 */
public class OcReview extends BaseEntity
{
    private static final long serialVersionUID = 1L;

    /** 评价ID(UUID) */
    private String id;

    /** 用户ID */
    @Excel(name = "用户ID")
    private String userId;

    /** 实例ID */
    @Excel(name = "实例ID")
    private String instanceId;

    /** 订单ID */
    @Excel(name = "订单ID")
    private String orderId;

    /** 评分（1-5） */
    @Excel(name = "评分", readConverterExp = "1=-5")
    private Long rating;

    /** 评价内容 */
    @Excel(name = "评价内容")
    private String content;

    public void setId(String id) 
    {
        this.id = id;
    }

    public String getId() 
    {
        return id;
    }

    public void setUserId(String userId) 
    {
        this.userId = userId;
    }

    public String getUserId() 
    {
        return userId;
    }

    public void setInstanceId(String instanceId) 
    {
        this.instanceId = instanceId;
    }

    public String getInstanceId() 
    {
        return instanceId;
    }

    public void setOrderId(String orderId) 
    {
        this.orderId = orderId;
    }

    public String getOrderId() 
    {
        return orderId;
    }

    public void setRating(Long rating) 
    {
        this.rating = rating;
    }

    public Long getRating() 
    {
        return rating;
    }

    public void setContent(String content) 
    {
        this.content = content;
    }

    public String getContent() 
    {
        return content;
    }

    @Override
    public String toString() {
        return new ToStringBuilder(this,ToStringStyle.MULTI_LINE_STYLE)
            .append("id", getId())
            .append("userId", getUserId())
            .append("instanceId", getInstanceId())
            .append("orderId", getOrderId())
            .append("rating", getRating())
            .append("content", getContent())
            .append("createTime", getCreateTime())
            .append("updateTime", getUpdateTime())
            .toString();
    }
}
