package com.ruoyi.system.service.impl;

import java.util.List;
import com.ruoyi.common.utils.DateUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import com.ruoyi.system.mapper.OcMembershipMapper;
import com.ruoyi.system.domain.OcMembership;
import com.ruoyi.system.service.IOcMembershipService;

/**
 * 会员购买记录Service业务层处理
 * 
 * @author ruoyi
 * @date 2026-03-04
 */
@Service
public class OcMembershipServiceImpl implements IOcMembershipService 
{
    @Autowired
    private OcMembershipMapper ocMembershipMapper;

    /**
     * 查询会员购买记录
     * 
     * @param id 会员购买记录主键
     * @return 会员购买记录
     */
    @Override
    public OcMembership selectOcMembershipById(String id)
    {
        return ocMembershipMapper.selectOcMembershipById(id);
    }

    /**
     * 查询会员购买记录列表
     * 
     * @param ocMembership 会员购买记录
     * @return 会员购买记录
     */
    @Override
    public List<OcMembership> selectOcMembershipList(OcMembership ocMembership)
    {
        return ocMembershipMapper.selectOcMembershipList(ocMembership);
    }

    /**
     * 新增会员购买记录
     * 
     * @param ocMembership 会员购买记录
     * @return 结果
     */
    @Override
    public int insertOcMembership(OcMembership ocMembership)
    {
        ocMembership.setCreateTime(DateUtils.getNowDate());
        return ocMembershipMapper.insertOcMembership(ocMembership);
    }

    /**
     * 修改会员购买记录
     * 
     * @param ocMembership 会员购买记录
     * @return 结果
     */
    @Override
    public int updateOcMembership(OcMembership ocMembership)
    {
        ocMembership.setUpdateTime(DateUtils.getNowDate());
        return ocMembershipMapper.updateOcMembership(ocMembership);
    }

    /**
     * 批量删除会员购买记录
     * 
     * @param ids 需要删除的会员购买记录主键
     * @return 结果
     */
    @Override
    public int deleteOcMembershipByIds(String[] ids)
    {
        return ocMembershipMapper.deleteOcMembershipByIds(ids);
    }

    /**
     * 删除会员购买记录信息
     * 
     * @param id 会员购买记录主键
     * @return 结果
     */
    @Override
    public int deleteOcMembershipById(String id)
    {
        return ocMembershipMapper.deleteOcMembershipById(id);
    }
}
