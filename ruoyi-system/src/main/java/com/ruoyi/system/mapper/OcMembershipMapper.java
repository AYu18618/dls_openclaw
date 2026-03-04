package com.ruoyi.system.mapper;

import java.util.List;
import com.ruoyi.system.domain.OcMembership;

/**
 * 会员购买记录Mapper接口
 * 
 * @author ruoyi
 * @date 2026-03-04
 */
public interface OcMembershipMapper 
{
    /**
     * 查询会员购买记录
     * 
     * @param id 会员购买记录主键
     * @return 会员购买记录
     */
    public OcMembership selectOcMembershipById(String id);

    /**
     * 查询会员购买记录列表
     * 
     * @param ocMembership 会员购买记录
     * @return 会员购买记录集合
     */
    public List<OcMembership> selectOcMembershipList(OcMembership ocMembership);

    /**
     * 新增会员购买记录
     * 
     * @param ocMembership 会员购买记录
     * @return 结果
     */
    public int insertOcMembership(OcMembership ocMembership);

    /**
     * 修改会员购买记录
     * 
     * @param ocMembership 会员购买记录
     * @return 结果
     */
    public int updateOcMembership(OcMembership ocMembership);

    /**
     * 删除会员购买记录
     * 
     * @param id 会员购买记录主键
     * @return 结果
     */
    public int deleteOcMembershipById(String id);

    /**
     * 批量删除会员购买记录
     * 
     * @param ids 需要删除的数据主键集合
     * @return 结果
     */
    public int deleteOcMembershipByIds(String[] ids);
}
