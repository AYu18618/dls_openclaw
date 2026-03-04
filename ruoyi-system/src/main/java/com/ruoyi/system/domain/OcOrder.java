package com.ruoyi.system.domain;

import java.math.BigDecimal;
import java.util.Date;
import com.fasterxml.jackson.annotation.JsonFormat;
import org.apache.commons.lang3.builder.ToStringBuilder;
import org.apache.commons.lang3.builder.ToStringStyle;
import com.ruoyi.common.annotation.Excel;
import com.ruoyi.common.core.domain.BaseEntity;

/**
 * 交易订单对象 oc_order
 * 
 * @author ruoyi
 * @date 2026-03-04
 */
public class OcOrder extends BaseEntity
{
    private static final long serialVersionUID = 1L;

    /** 订单ID(UUID) */
    private String id;

    /** 订单号 */
    @Excel(name = "订单号")
    private String orderNo;

    /** 用户ID */
    @Excel(name = "用户ID")
    private String userId;

    /** 实例ID */
    @Excel(name = "实例ID")
    private String instanceId;

    /** 订单金额 */
    @Excel(name = "订单金额")
    private BigDecimal amount;

    /** 原价 */
    @Excel(name = "原价")
    private BigDecimal originalAmount;

    /** 折扣金额 */
    @Excel(name = "折扣金额")
    private BigDecimal discount;

    /** 平台抽成 */
    @Excel(name = "平台抽成")
    private BigDecimal platformFee;

    /** 推广佣金 */
    @Excel(name = "推广佣金")
    private BigDecimal affiliateFee;

    /** 创作者收益 */
    @Excel(name = "创作者收益")
    private BigDecimal creatorEarnings;

    /** 支付方式 */
    @Excel(name = "支付方式")
    private String paymentMethod;

    /** 支付ID（如Stripe ID） */
    @Excel(name = "支付ID", readConverterExp = "如=Stripe,I=D")
    private String paymentId;

    /** 状态(PENDING/PAID/FAILED/REFUNDED) */
    @Excel(name = "状态(PENDING/PAID/FAILED/REFUNDED)")
    private String status;

    /** 推广链接ID */
    @Excel(name = "推广链接ID")
    private String affiliateLinkId;

    /** 支付时间 */
    @JsonFormat(pattern = "yyyy-MM-dd")
    @Excel(name = "支付时间", width = 30, dateFormat = "yyyy-MM-dd")
    private Date paidAt;

    /** 退款时间 */
    @JsonFormat(pattern = "yyyy-MM-dd")
    @Excel(name = "退款时间", width = 30, dateFormat = "yyyy-MM-dd")
    private Date refundedAt;

    public void setId(String id) 
    {
        this.id = id;
    }

    public String getId() 
    {
        return id;
    }

    public void setOrderNo(String orderNo) 
    {
        this.orderNo = orderNo;
    }

    public String getOrderNo() 
    {
        return orderNo;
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

    public void setAmount(BigDecimal amount) 
    {
        this.amount = amount;
    }

    public BigDecimal getAmount() 
    {
        return amount;
    }

    public void setOriginalAmount(BigDecimal originalAmount) 
    {
        this.originalAmount = originalAmount;
    }

    public BigDecimal getOriginalAmount() 
    {
        return originalAmount;
    }

    public void setDiscount(BigDecimal discount) 
    {
        this.discount = discount;
    }

    public BigDecimal getDiscount() 
    {
        return discount;
    }

    public void setPlatformFee(BigDecimal platformFee) 
    {
        this.platformFee = platformFee;
    }

    public BigDecimal getPlatformFee() 
    {
        return platformFee;
    }

    public void setAffiliateFee(BigDecimal affiliateFee) 
    {
        this.affiliateFee = affiliateFee;
    }

    public BigDecimal getAffiliateFee() 
    {
        return affiliateFee;
    }

    public void setCreatorEarnings(BigDecimal creatorEarnings) 
    {
        this.creatorEarnings = creatorEarnings;
    }

    public BigDecimal getCreatorEarnings() 
    {
        return creatorEarnings;
    }

    public void setPaymentMethod(String paymentMethod) 
    {
        this.paymentMethod = paymentMethod;
    }

    public String getPaymentMethod() 
    {
        return paymentMethod;
    }

    public void setPaymentId(String paymentId) 
    {
        this.paymentId = paymentId;
    }

    public String getPaymentId() 
    {
        return paymentId;
    }

    public void setStatus(String status) 
    {
        this.status = status;
    }

    public String getStatus() 
    {
        return status;
    }

    public void setAffiliateLinkId(String affiliateLinkId) 
    {
        this.affiliateLinkId = affiliateLinkId;
    }

    public String getAffiliateLinkId() 
    {
        return affiliateLinkId;
    }

    public void setPaidAt(Date paidAt) 
    {
        this.paidAt = paidAt;
    }

    public Date getPaidAt() 
    {
        return paidAt;
    }

    public void setRefundedAt(Date refundedAt) 
    {
        this.refundedAt = refundedAt;
    }

    public Date getRefundedAt() 
    {
        return refundedAt;
    }

    @Override
    public String toString() {
        return new ToStringBuilder(this,ToStringStyle.MULTI_LINE_STYLE)
            .append("id", getId())
            .append("orderNo", getOrderNo())
            .append("userId", getUserId())
            .append("instanceId", getInstanceId())
            .append("amount", getAmount())
            .append("originalAmount", getOriginalAmount())
            .append("discount", getDiscount())
            .append("platformFee", getPlatformFee())
            .append("affiliateFee", getAffiliateFee())
            .append("creatorEarnings", getCreatorEarnings())
            .append("paymentMethod", getPaymentMethod())
            .append("paymentId", getPaymentId())
            .append("status", getStatus())
            .append("affiliateLinkId", getAffiliateLinkId())
            .append("paidAt", getPaidAt())
            .append("refundedAt", getRefundedAt())
            .append("createTime", getCreateTime())
            .append("updateTime", getUpdateTime())
            .toString();
    }
}
