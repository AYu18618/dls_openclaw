package com.ruoyi.system.domain;

import java.math.BigDecimal;
import org.apache.commons.lang3.builder.ToStringBuilder;
import org.apache.commons.lang3.builder.ToStringStyle;
import com.ruoyi.common.annotation.Excel;
import com.ruoyi.common.core.domain.BaseEntity;

/**
 * 推广链接记录对象 oc_affiliate_link
 * 
 * @author ruoyi
 * @date 2026-03-04
 */
public class OcAffiliateLink extends BaseEntity
{
    private static final long serialVersionUID = 1L;

    /** 链接ID(UUID) */
    private String id;

    /** 推广码 */
    @Excel(name = "推广码")
    private String code;

    /** 推广者ID */
    @Excel(name = "推广者ID")
    private String userId;

    /** 实例ID */
    @Excel(name = "实例ID")
    private String instanceId;

    /** 点击量 */
    @Excel(name = "点击量")
    private Long clickCount;

    /** 订单量 */
    @Excel(name = "订单量")
    private Long orderCount;

    /** 总收益 */
    @Excel(name = "总收益")
    private BigDecimal totalEarnings;

    public void setId(String id) 
    {
        this.id = id;
    }

    public String getId() 
    {
        return id;
    }

    public void setCode(String code) 
    {
        this.code = code;
    }

    public String getCode() 
    {
        return code;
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

    public void setClickCount(Long clickCount) 
    {
        this.clickCount = clickCount;
    }

    public Long getClickCount() 
    {
        return clickCount;
    }

    public void setOrderCount(Long orderCount) 
    {
        this.orderCount = orderCount;
    }

    public Long getOrderCount() 
    {
        return orderCount;
    }

    public void setTotalEarnings(BigDecimal totalEarnings) 
    {
        this.totalEarnings = totalEarnings;
    }

    public BigDecimal getTotalEarnings() 
    {
        return totalEarnings;
    }

    @Override
    public String toString() {
        return new ToStringBuilder(this,ToStringStyle.MULTI_LINE_STYLE)
            .append("id", getId())
            .append("code", getCode())
            .append("userId", getUserId())
            .append("instanceId", getInstanceId())
            .append("clickCount", getClickCount())
            .append("orderCount", getOrderCount())
            .append("totalEarnings", getTotalEarnings())
            .append("createTime", getCreateTime())
            .append("updateTime", getUpdateTime())
            .toString();
    }
}
