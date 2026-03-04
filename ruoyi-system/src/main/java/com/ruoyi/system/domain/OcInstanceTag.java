package com.ruoyi.system.domain;

import org.apache.commons.lang3.builder.ToStringBuilder;
import org.apache.commons.lang3.builder.ToStringStyle;
import com.ruoyi.common.annotation.Excel;
import com.ruoyi.common.core.domain.BaseEntity;

/**
 * 实例与标签关联对象 oc_instance_tag
 * 
 * @author ruoyi
 * @date 2026-03-04
 */
public class OcInstanceTag extends BaseEntity
{
    private static final long serialVersionUID = 1L;

    /** 实例ID */
    private String instanceId;

    /** 标签ID */
    private String tagId;

    public void setInstanceId(String instanceId) 
    {
        this.instanceId = instanceId;
    }

    public String getInstanceId() 
    {
        return instanceId;
    }

    public void setTagId(String tagId) 
    {
        this.tagId = tagId;
    }

    public String getTagId() 
    {
        return tagId;
    }

    @Override
    public String toString() {
        return new ToStringBuilder(this,ToStringStyle.MULTI_LINE_STYLE)
            .append("instanceId", getInstanceId())
            .append("tagId", getTagId())
            .toString();
    }
}
