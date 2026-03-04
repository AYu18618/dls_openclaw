package com.ruoyi.system.service.impl;

import java.util.List;
import com.ruoyi.common.utils.DateUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import com.ruoyi.system.mapper.OcWithdrawalMapper;
import com.ruoyi.system.domain.OcWithdrawal;
import com.ruoyi.system.service.IOcWithdrawalService;

/**
 * 创作者提现记录Service业务层处理
 * 
 * @author ruoyi
 * @date 2026-03-04
 */
@Service
public class OcWithdrawalServiceImpl implements IOcWithdrawalService 
{
    @Autowired
    private OcWithdrawalMapper ocWithdrawalMapper;

    /**
     * 查询创作者提现记录
     * 
     * @param id 创作者提现记录主键
     * @return 创作者提现记录
     */
    @Override
    public OcWithdrawal selectOcWithdrawalById(String id)
    {
        return ocWithdrawalMapper.selectOcWithdrawalById(id);
    }

    /**
     * 查询创作者提现记录列表
     * 
     * @param ocWithdrawal 创作者提现记录
     * @return 创作者提现记录
     */
    @Override
    public List<OcWithdrawal> selectOcWithdrawalList(OcWithdrawal ocWithdrawal)
    {
        return ocWithdrawalMapper.selectOcWithdrawalList(ocWithdrawal);
    }

    /**
     * 新增创作者提现记录
     * 
     * @param ocWithdrawal 创作者提现记录
     * @return 结果
     */
    @Override
    public int insertOcWithdrawal(OcWithdrawal ocWithdrawal)
    {
        ocWithdrawal.setCreateTime(DateUtils.getNowDate());
        return ocWithdrawalMapper.insertOcWithdrawal(ocWithdrawal);
    }

    /**
     * 修改创作者提现记录
     * 
     * @param ocWithdrawal 创作者提现记录
     * @return 结果
     */
    @Override
    public int updateOcWithdrawal(OcWithdrawal ocWithdrawal)
    {
        ocWithdrawal.setUpdateTime(DateUtils.getNowDate());
        return ocWithdrawalMapper.updateOcWithdrawal(ocWithdrawal);
    }

    /**
     * 批量删除创作者提现记录
     * 
     * @param ids 需要删除的创作者提现记录主键
     * @return 结果
     */
    @Override
    public int deleteOcWithdrawalByIds(String[] ids)
    {
        return ocWithdrawalMapper.deleteOcWithdrawalByIds(ids);
    }

    /**
     * 删除创作者提现记录信息
     * 
     * @param id 创作者提现记录主键
     * @return 结果
     */
    @Override
    public int deleteOcWithdrawalById(String id)
    {
        return ocWithdrawalMapper.deleteOcWithdrawalById(id);
    }
}
