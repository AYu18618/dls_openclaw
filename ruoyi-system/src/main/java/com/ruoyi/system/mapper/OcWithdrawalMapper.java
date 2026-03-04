package com.ruoyi.system.mapper;

import java.util.List;
import com.ruoyi.system.domain.OcWithdrawal;

/**
 * 创作者提现记录Mapper接口
 * 
 * @author ruoyi
 * @date 2026-03-04
 */
public interface OcWithdrawalMapper 
{
    /**
     * 查询创作者提现记录
     * 
     * @param id 创作者提现记录主键
     * @return 创作者提现记录
     */
    public OcWithdrawal selectOcWithdrawalById(String id);

    /**
     * 查询创作者提现记录列表
     * 
     * @param ocWithdrawal 创作者提现记录
     * @return 创作者提现记录集合
     */
    public List<OcWithdrawal> selectOcWithdrawalList(OcWithdrawal ocWithdrawal);

    /**
     * 新增创作者提现记录
     * 
     * @param ocWithdrawal 创作者提现记录
     * @return 结果
     */
    public int insertOcWithdrawal(OcWithdrawal ocWithdrawal);

    /**
     * 修改创作者提现记录
     * 
     * @param ocWithdrawal 创作者提现记录
     * @return 结果
     */
    public int updateOcWithdrawal(OcWithdrawal ocWithdrawal);

    /**
     * 删除创作者提现记录
     * 
     * @param id 创作者提现记录主键
     * @return 结果
     */
    public int deleteOcWithdrawalById(String id);

    /**
     * 批量删除创作者提现记录
     * 
     * @param ids 需要删除的数据主键集合
     * @return 结果
     */
    public int deleteOcWithdrawalByIds(String[] ids);
}
