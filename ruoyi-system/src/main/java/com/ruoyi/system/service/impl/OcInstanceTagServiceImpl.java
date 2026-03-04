package com.ruoyi.system.service.impl;

import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import com.ruoyi.system.mapper.OcInstanceTagMapper;
import com.ruoyi.system.domain.OcInstanceTag;
import com.ruoyi.system.service.IOcInstanceTagService;

/**
 * 实例与标签关联Service业务层处理
 * 
 * @author ruoyi
 * @date 2026-03-04
 */
@Service
public class OcInstanceTagServiceImpl implements IOcInstanceTagService 
{
    @Autowired
    private OcInstanceTagMapper ocInstanceTagMapper;

    /**
     * 查询实例与标签关联
     * 
     * @param instanceId 实例与标签关联主键
     * @return 实例与标签关联
     */
    @Override
    public OcInstanceTag selectOcInstanceTagByInstanceId(String instanceId)
    {
        return ocInstanceTagMapper.selectOcInstanceTagByInstanceId(instanceId);
    }

    /**
     * 查询实例与标签关联列表
     * 
     * @param ocInstanceTag 实例与标签关联
     * @return 实例与标签关联
     */
    @Override
    public List<OcInstanceTag> selectOcInstanceTagList(OcInstanceTag ocInstanceTag)
    {
        return ocInstanceTagMapper.selectOcInstanceTagList(ocInstanceTag);
    }

    /**
     * 新增实例与标签关联
     * 
     * @param ocInstanceTag 实例与标签关联
     * @return 结果
     */
    @Override
    public int insertOcInstanceTag(OcInstanceTag ocInstanceTag)
    {
        return ocInstanceTagMapper.insertOcInstanceTag(ocInstanceTag);
    }

    /**
     * 修改实例与标签关联
     * 
     * @param ocInstanceTag 实例与标签关联
     * @return 结果
     */
    @Override
    public int updateOcInstanceTag(OcInstanceTag ocInstanceTag)
    {
        return ocInstanceTagMapper.updateOcInstanceTag(ocInstanceTag);
    }

    /**
     * 批量删除实例与标签关联
     * 
     * @param instanceIds 需要删除的实例与标签关联主键
     * @return 结果
     */
    @Override
    public int deleteOcInstanceTagByInstanceIds(String[] instanceIds)
    {
        return ocInstanceTagMapper.deleteOcInstanceTagByInstanceIds(instanceIds);
    }

    /**
     * 删除实例与标签关联信息
     * 
     * @param instanceId 实例与标签关联主键
     * @return 结果
     */
    @Override
    public int deleteOcInstanceTagByInstanceId(String instanceId)
    {
        return ocInstanceTagMapper.deleteOcInstanceTagByInstanceId(instanceId);
    }
}
