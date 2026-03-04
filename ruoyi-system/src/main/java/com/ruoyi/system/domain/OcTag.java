package com.ruoyi.system.domain;

import org.apache.commons.lang3.builder.ToStringBuilder;
import org.apache.commons.lang3.builder.ToStringStyle;
import com.ruoyi.common.annotation.Excel;
import com.ruoyi.common.core.domain.BaseEntity;

/**
 * 实例标签对象 oc_tag
 * 
 * @author ruoyi
 * @date 2026-03-04
 */
public class OcTag extends BaseEntity
{
    private static final long serialVersionUID = 1L;

    /** 标签ID(UUID) */
    private String id;

    /** 标签名称 */
    @Excel(name = "标签名称")
    private String name;

    /** URL友好标识 */
    @Excel(name = "URL友好标识")
    private String slug;

    /** 使用次数 */
    @Excel(name = "使用次数")
    private Long count;

    public void setId(String id) 
    {
        this.id = id;
    }

    public String getId() 
    {
        return id;
    }

    public void setName(String name) 
    {
        this.name = name;
    }

    public String getName() 
    {
        return name;
    }

    public void setSlug(String slug) 
    {
        this.slug = slug;
    }

    public String getSlug() 
    {
        return slug;
    }

    public void setCount(Long count) 
    {
        this.count = count;
    }

    public Long getCount() 
    {
        return count;
    }

    @Override
    public String toString() {
        return new ToStringBuilder(this,ToStringStyle.MULTI_LINE_STYLE)
            .append("id", getId())
            .append("name", getName())
            .append("slug", getSlug())
            .append("count", getCount())
            .append("createTime", getCreateTime())
            .toString();
    }
}
