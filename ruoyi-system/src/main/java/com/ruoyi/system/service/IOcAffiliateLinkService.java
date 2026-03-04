package com.ruoyi.system.service;

import java.util.List;
import com.ruoyi.system.domain.OcAffiliateLink;

/**
 * 推广链接记录Service接口
 * 
 * @author ruoyi
 * @date 2026-03-04
 */
public interface IOcAffiliateLinkService 
{
    /**
     * 查询推广链接记录
     * 
     * @param id 推广链接记录主键
     * @return 推广链接记录
     */
    public OcAffiliateLink selectOcAffiliateLinkById(String id);

    /**
     * 查询推广链接记录列表
     * 
     * @param ocAffiliateLink 推广链接记录
     * @return 推广链接记录集合
     */
    public List<OcAffiliateLink> selectOcAffiliateLinkList(OcAffiliateLink ocAffiliateLink);

    /**
     * 新增推广链接记录
     * 
     * @param ocAffiliateLink 推广链接记录
     * @return 结果
     */
    public int insertOcAffiliateLink(OcAffiliateLink ocAffiliateLink);

    /**
     * 修改推广链接记录
     * 
     * @param ocAffiliateLink 推广链接记录
     * @return 结果
     */
    public int updateOcAffiliateLink(OcAffiliateLink ocAffiliateLink);

    /**
     * 批量删除推广链接记录
     * 
     * @param ids 需要删除的推广链接记录主键集合
     * @return 结果
     */
    public int deleteOcAffiliateLinkByIds(String[] ids);

    /**
     * 删除推广链接记录信息
     * 
     * @param id 推广链接记录主键
     * @return 结果
     */
    public int deleteOcAffiliateLinkById(String id);
}
