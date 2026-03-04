package com.ruoyi.system.mapper;

import java.util.List;
import com.ruoyi.system.domain.OcInstance;

/**
 * 实例信息Mapper接口
 * 
 * @author ruoyi
 * @date 2026-03-04
 */
public interface OcInstanceMapper 
{
    /**
     * 查询实例信息
     * 
     * @param id 实例信息主键
     * @return 实例信息
     */
    public OcInstance selectOcInstanceById(String id);

    /**
     * 查询实例信息列表
     * 
     * @param ocInstance 实例信息
     * @return 实例信息集合
     */
    public List<OcInstance> selectOcInstanceList(OcInstance ocInstance);

    /**
     * 新增实例信息
     * 
     * @param ocInstance 实例信息
     * @return 结果
     */
    public int insertOcInstance(OcInstance ocInstance);

    /**
     * 修改实例信息
     * 
     * @param ocInstance 实例信息
     * @return 结果
     */
    public int updateOcInstance(OcInstance ocInstance);

    /**
     * 删除实例信息
     * 
     * @param id 实例信息主键
     * @return 结果
     */
    public int deleteOcInstanceById(String id);

    /**
     * 批量删除实例信息
     * 
     * @param ids 需要删除的数据主键集合
     * @return 结果
     */
    public int deleteOcInstanceByIds(String[] ids);
}
