package com.ruoyi.system.service.impl;

import java.util.List;
import com.ruoyi.common.utils.DateUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import com.ruoyi.system.mapper.OcInstanceMapper;
import com.ruoyi.system.domain.OcInstance;
import com.ruoyi.system.service.IOcInstanceService;

/**
 * 实例信息Service业务层处理
 * 
 * @author ruoyi
 * @date 2026-03-04
 */
@Service
public class OcInstanceServiceImpl implements IOcInstanceService 
{
    @Autowired
    private OcInstanceMapper ocInstanceMapper;

    /**
     * 查询实例信息
     * 
     * @param id 实例信息主键
     * @return 实例信息
     */
    @Override
    public OcInstance selectOcInstanceById(String id)
    {
        return ocInstanceMapper.selectOcInstanceById(id);
    }

    /**
     * 查询实例信息列表
     * 
     * @param ocInstance 实例信息
     * @return 实例信息
     */
    @Override
    public List<OcInstance> selectOcInstanceList(OcInstance ocInstance)
    {
        return ocInstanceMapper.selectOcInstanceList(ocInstance);
    }

    /**
     * 新增实例信息
     * 
     * @param ocInstance 实例信息
     * @return 结果
     */
    @Override
    public int insertOcInstance(OcInstance ocInstance)
    {
        ocInstance.setCreateTime(DateUtils.getNowDate());
        return ocInstanceMapper.insertOcInstance(ocInstance);
    }

    /**
     * 修改实例信息
     * 
     * @param ocInstance 实例信息
     * @return 结果
     */
    @Override
    public int updateOcInstance(OcInstance ocInstance)
    {
        ocInstance.setUpdateTime(DateUtils.getNowDate());
        return ocInstanceMapper.updateOcInstance(ocInstance);
    }

    /**
     * 批量删除实例信息
     * 
     * @param ids 需要删除的实例信息主键
     * @return 结果
     */
    @Override
    public int deleteOcInstanceByIds(String[] ids)
    {
        return ocInstanceMapper.deleteOcInstanceByIds(ids);
    }

    /**
     * 删除实例信息信息
     * 
     * @param id 实例信息主键
     * @return 结果
     */
    @Override
    public int deleteOcInstanceById(String id)
    {
        return ocInstanceMapper.deleteOcInstanceById(id);
    }
}
