package com.ruoyi.system.service.impl;

import java.util.List;
import com.ruoyi.common.utils.DateUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import com.ruoyi.system.mapper.OcTagMapper;
import com.ruoyi.system.domain.OcTag;
import com.ruoyi.system.service.IOcTagService;

/**
 * 实例标签Service业务层处理
 * 
 * @author ruoyi
 * @date 2026-03-04
 */
@Service
public class OcTagServiceImpl implements IOcTagService 
{
    @Autowired
    private OcTagMapper ocTagMapper;

    /**
     * 查询实例标签
     * 
     * @param id 实例标签主键
     * @return 实例标签
     */
    @Override
    public OcTag selectOcTagById(String id)
    {
        return ocTagMapper.selectOcTagById(id);
    }

    /**
     * 查询实例标签列表
     * 
     * @param ocTag 实例标签
     * @return 实例标签
     */
    @Override
    public List<OcTag> selectOcTagList(OcTag ocTag)
    {
        return ocTagMapper.selectOcTagList(ocTag);
    }

    /**
     * 新增实例标签
     * 
     * @param ocTag 实例标签
     * @return 结果
     */
    @Override
    public int insertOcTag(OcTag ocTag)
    {
        ocTag.setCreateTime(DateUtils.getNowDate());
        return ocTagMapper.insertOcTag(ocTag);
    }

    /**
     * 修改实例标签
     * 
     * @param ocTag 实例标签
     * @return 结果
     */
    @Override
    public int updateOcTag(OcTag ocTag)
    {
        return ocTagMapper.updateOcTag(ocTag);
    }

    /**
     * 批量删除实例标签
     * 
     * @param ids 需要删除的实例标签主键
     * @return 结果
     */
    @Override
    public int deleteOcTagByIds(String[] ids)
    {
        return ocTagMapper.deleteOcTagByIds(ids);
    }

    /**
     * 删除实例标签信息
     * 
     * @param id 实例标签主键
     * @return 结果
     */
    @Override
    public int deleteOcTagById(String id)
    {
        return ocTagMapper.deleteOcTagById(id);
    }
}
