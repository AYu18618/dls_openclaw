package com.ruoyi.system.service.impl;

import java.util.List;
import com.ruoyi.common.utils.DateUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import com.ruoyi.system.mapper.OcAffiliateLinkMapper;
import com.ruoyi.system.domain.OcAffiliateLink;
import com.ruoyi.system.service.IOcAffiliateLinkService;

/**
 * 推广链接记录Service业务层处理
 * 
 * @author ruoyi
 * @date 2026-03-04
 */
@Service
public class OcAffiliateLinkServiceImpl implements IOcAffiliateLinkService 
{
    @Autowired
    private OcAffiliateLinkMapper ocAffiliateLinkMapper;

    /**
     * 查询推广链接记录
     * 
     * @param id 推广链接记录主键
     * @return 推广链接记录
     */
    @Override
    public OcAffiliateLink selectOcAffiliateLinkById(String id)
    {
        return ocAffiliateLinkMapper.selectOcAffiliateLinkById(id);
    }

    /**
     * 查询推广链接记录列表
     * 
     * @param ocAffiliateLink 推广链接记录
     * @return 推广链接记录
     */
    @Override
    public List<OcAffiliateLink> selectOcAffiliateLinkList(OcAffiliateLink ocAffiliateLink)
    {
        return ocAffiliateLinkMapper.selectOcAffiliateLinkList(ocAffiliateLink);
    }

    /**
     * 新增推广链接记录
     * 
     * @param ocAffiliateLink 推广链接记录
     * @return 结果
     */
    @Override
    public int insertOcAffiliateLink(OcAffiliateLink ocAffiliateLink)
    {
        ocAffiliateLink.setCreateTime(DateUtils.getNowDate());
        return ocAffiliateLinkMapper.insertOcAffiliateLink(ocAffiliateLink);
    }

    /**
     * 修改推广链接记录
     * 
     * @param ocAffiliateLink 推广链接记录
     * @return 结果
     */
    @Override
    public int updateOcAffiliateLink(OcAffiliateLink ocAffiliateLink)
    {
        ocAffiliateLink.setUpdateTime(DateUtils.getNowDate());
        return ocAffiliateLinkMapper.updateOcAffiliateLink(ocAffiliateLink);
    }

    /**
     * 批量删除推广链接记录
     * 
     * @param ids 需要删除的推广链接记录主键
     * @return 结果
     */
    @Override
    public int deleteOcAffiliateLinkByIds(String[] ids)
    {
        return ocAffiliateLinkMapper.deleteOcAffiliateLinkByIds(ids);
    }

    /**
     * 删除推广链接记录信息
     * 
     * @param id 推广链接记录主键
     * @return 结果
     */
    @Override
    public int deleteOcAffiliateLinkById(String id)
    {
        return ocAffiliateLinkMapper.deleteOcAffiliateLinkById(id);
    }
}
