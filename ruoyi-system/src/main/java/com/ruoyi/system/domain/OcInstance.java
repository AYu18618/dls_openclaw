package com.ruoyi.system.domain;

import java.math.BigDecimal;
import java.util.Date;
import com.fasterxml.jackson.annotation.JsonFormat;
import org.apache.commons.lang3.builder.ToStringBuilder;
import org.apache.commons.lang3.builder.ToStringStyle;
import com.ruoyi.common.annotation.Excel;
import com.ruoyi.common.core.domain.BaseEntity;

/**
 * 实例信息对象 oc_instance
 * 
 * @author ruoyi
 * @date 2026-03-04
 */
public class OcInstance extends BaseEntity
{
    private static final long serialVersionUID = 1L;

    /** 实例ID(UUID) */
    private String id;

    /** 标题 */
    @Excel(name = "标题")
    private String title;

    /** URL友好标识 */
    @Excel(name = "URL友好标识")
    private String slug;

    /** 简介 */
    @Excel(name = "简介")
    private String description;

    /** 详细介绍（Markdown） */
    @Excel(name = "详细介绍", readConverterExp = "M=arkdown")
    private String content;

    /** 封面图URL */
    @Excel(name = "封面图URL")
    private String coverImage;

    /** 预览图URL数组 */
    @Excel(name = "预览图URL数组")
    private String previewImages;

    /** 配置文件URL */
    @Excel(name = "配置文件URL")
    private String fileUrl;

    /** 文件大小（字节） */
    @Excel(name = "文件大小", readConverterExp = "字=节")
    private Long fileSize;

    /** 分类 */
    @Excel(name = "分类")
    private String category;

    /** 价格 */
    @Excel(name = "价格")
    private BigDecimal price;

    /** 原价（用于显示折扣） */
    @Excel(name = "原价", readConverterExp = "用=于显示折扣")
    private BigDecimal originalPrice;

    /** 状态(PENDING/APPROVED/REJECTED/ARCHIVED) */
    @Excel(name = "状态(PENDING/APPROVED/REJECTED/ARCHIVED)")
    private String status;

    /** 拒绝原因 */
    @Excel(name = "拒绝原因")
    private String rejectReason;

    /** 浏览量 */
    @Excel(name = "浏览量")
    private Long viewCount;

    /** 购买量 */
    @Excel(name = "购买量")
    private Long purchaseCount;

    /** 收藏量 */
    @Excel(name = "收藏量")
    private Long favoriteCount;

    /** 评分（0-5） */
    @Excel(name = "评分", readConverterExp = "0=-5")
    private BigDecimal rating;

    /** 评价数 */
    @Excel(name = "评价数")
    private Long reviewCount;

    /** 创作者ID */
    @Excel(name = "创作者ID")
    private String creatorId;

    /** 发布时间 */
    @JsonFormat(pattern = "yyyy-MM-dd")
    @Excel(name = "发布时间", width = 30, dateFormat = "yyyy-MM-dd")
    private Date publishedAt;

    public void setId(String id) 
    {
        this.id = id;
    }

    public String getId() 
    {
        return id;
    }

    public void setTitle(String title) 
    {
        this.title = title;
    }

    public String getTitle() 
    {
        return title;
    }

    public void setSlug(String slug) 
    {
        this.slug = slug;
    }

    public String getSlug() 
    {
        return slug;
    }

    public void setDescription(String description) 
    {
        this.description = description;
    }

    public String getDescription() 
    {
        return description;
    }

    public void setContent(String content) 
    {
        this.content = content;
    }

    public String getContent() 
    {
        return content;
    }

    public void setCoverImage(String coverImage) 
    {
        this.coverImage = coverImage;
    }

    public String getCoverImage() 
    {
        return coverImage;
    }

    public void setPreviewImages(String previewImages) 
    {
        this.previewImages = previewImages;
    }

    public String getPreviewImages() 
    {
        return previewImages;
    }

    public void setFileUrl(String fileUrl) 
    {
        this.fileUrl = fileUrl;
    }

    public String getFileUrl() 
    {
        return fileUrl;
    }

    public void setFileSize(Long fileSize) 
    {
        this.fileSize = fileSize;
    }

    public Long getFileSize() 
    {
        return fileSize;
    }

    public void setCategory(String category) 
    {
        this.category = category;
    }

    public String getCategory() 
    {
        return category;
    }

    public void setPrice(BigDecimal price) 
    {
        this.price = price;
    }

    public BigDecimal getPrice() 
    {
        return price;
    }

    public void setOriginalPrice(BigDecimal originalPrice) 
    {
        this.originalPrice = originalPrice;
    }

    public BigDecimal getOriginalPrice() 
    {
        return originalPrice;
    }

    public void setStatus(String status) 
    {
        this.status = status;
    }

    public String getStatus() 
    {
        return status;
    }

    public void setRejectReason(String rejectReason) 
    {
        this.rejectReason = rejectReason;
    }

    public String getRejectReason() 
    {
        return rejectReason;
    }

    public void setViewCount(Long viewCount) 
    {
        this.viewCount = viewCount;
    }

    public Long getViewCount() 
    {
        return viewCount;
    }

    public void setPurchaseCount(Long purchaseCount) 
    {
        this.purchaseCount = purchaseCount;
    }

    public Long getPurchaseCount() 
    {
        return purchaseCount;
    }

    public void setFavoriteCount(Long favoriteCount) 
    {
        this.favoriteCount = favoriteCount;
    }

    public Long getFavoriteCount() 
    {
        return favoriteCount;
    }

    public void setRating(BigDecimal rating) 
    {
        this.rating = rating;
    }

    public BigDecimal getRating() 
    {
        return rating;
    }

    public void setReviewCount(Long reviewCount) 
    {
        this.reviewCount = reviewCount;
    }

    public Long getReviewCount() 
    {
        return reviewCount;
    }

    public void setCreatorId(String creatorId) 
    {
        this.creatorId = creatorId;
    }

    public String getCreatorId() 
    {
        return creatorId;
    }

    public void setPublishedAt(Date publishedAt) 
    {
        this.publishedAt = publishedAt;
    }

    public Date getPublishedAt() 
    {
        return publishedAt;
    }

    @Override
    public String toString() {
        return new ToStringBuilder(this,ToStringStyle.MULTI_LINE_STYLE)
            .append("id", getId())
            .append("title", getTitle())
            .append("slug", getSlug())
            .append("description", getDescription())
            .append("content", getContent())
            .append("coverImage", getCoverImage())
            .append("previewImages", getPreviewImages())
            .append("fileUrl", getFileUrl())
            .append("fileSize", getFileSize())
            .append("category", getCategory())
            .append("price", getPrice())
            .append("originalPrice", getOriginalPrice())
            .append("status", getStatus())
            .append("rejectReason", getRejectReason())
            .append("viewCount", getViewCount())
            .append("purchaseCount", getPurchaseCount())
            .append("favoriteCount", getFavoriteCount())
            .append("rating", getRating())
            .append("reviewCount", getReviewCount())
            .append("creatorId", getCreatorId())
            .append("publishedAt", getPublishedAt())
            .append("createTime", getCreateTime())
            .append("updateTime", getUpdateTime())
            .toString();
    }
}
