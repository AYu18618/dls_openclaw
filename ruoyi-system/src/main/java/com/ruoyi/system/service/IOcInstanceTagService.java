package com.ruoyi.system.service;

import java.util.List;
import com.ruoyi.system.domain.OcInstanceTag;

/**
 * 实例与标签关联Service接口
 * 
 * @author ruoyi
 * @date 2026-03-04
 */
public interface IOcInstanceTagService 
{
    /**
     * 查询实例与标签关联
     * 
     * @param instanceId 实例与标签关联主键
     * @return 实例与标签关联
     */
    public OcInstanceTag selectOcInstanceTagByInstanceId(String instanceId);

    /**
     * 查询实例与标签关联列表
     * 
     * @param ocInstanceTag 实例与标签关联
     * @return 实例与标签关联集合
     */
    public List<OcInstanceTag> selectOcInstanceTagList(OcInstanceTag ocInstanceTag);

    /**
     * 新增实例与标签关联
     * 
     * @param ocInstanceTag 实例与标签关联
     * @return 结果
     */
    public int insertOcInstanceTag(OcInstanceTag ocInstanceTag);

    /**
     * 修改实例与标签关联
     * 
     * @param ocInstanceTag 实例与标签关联
     * @return 结果
     */
    public int updateOcInstanceTag(OcInstanceTag ocInstanceTag);

    /**
     * 批量删除实例与标签关联
     * 
     * @param instanceIds 需要删除的实例与标签关联主键集合
     * @return 结果
     */
    public int deleteOcInstanceTagByInstanceIds(String[] instanceIds);

    /**
     * 删除实例与标签关联信息
     * 
     * @param instanceId 实例与标签关联主键
     * @return 结果
     */
    public int deleteOcInstanceTagByInstanceId(String instanceId);
}
