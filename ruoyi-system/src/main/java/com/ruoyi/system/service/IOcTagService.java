package com.ruoyi.system.service;

import java.util.List;
import com.ruoyi.system.domain.OcTag;

/**
 * 实例标签Service接口
 * 
 * @author ruoyi
 * @date 2026-03-04
 */
public interface IOcTagService 
{
    /**
     * 查询实例标签
     * 
     * @param id 实例标签主键
     * @return 实例标签
     */
    public OcTag selectOcTagById(String id);

    /**
     * 查询实例标签列表
     * 
     * @param ocTag 实例标签
     * @return 实例标签集合
     */
    public List<OcTag> selectOcTagList(OcTag ocTag);

    /**
     * 新增实例标签
     * 
     * @param ocTag 实例标签
     * @return 结果
     */
    public int insertOcTag(OcTag ocTag);

    /**
     * 修改实例标签
     * 
     * @param ocTag 实例标签
     * @return 结果
     */
    public int updateOcTag(OcTag ocTag);

    /**
     * 批量删除实例标签
     * 
     * @param ids 需要删除的实例标签主键集合
     * @return 结果
     */
    public int deleteOcTagByIds(String[] ids);

    /**
     * 删除实例标签信息
     * 
     * @param id 实例标签主键
     * @return 结果
     */
    public int deleteOcTagById(String id);
}
