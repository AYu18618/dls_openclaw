package com.ruoyi.system.service;

import java.util.List;
import com.ruoyi.system.domain.OcFavorite;

/**
 * 用户收藏记录Service接口
 * 
 * @author ruoyi
 * @date 2026-03-04
 */
public interface IOcFavoriteService 
{
    /**
     * 查询用户收藏记录
     * 
     * @param userId 用户收藏记录主键
     * @return 用户收藏记录
     */
    public OcFavorite selectOcFavoriteByUserId(String userId);

    /**
     * 查询用户收藏记录列表
     * 
     * @param ocFavorite 用户收藏记录
     * @return 用户收藏记录集合
     */
    public List<OcFavorite> selectOcFavoriteList(OcFavorite ocFavorite);

    /**
     * 新增用户收藏记录
     * 
     * @param ocFavorite 用户收藏记录
     * @return 结果
     */
    public int insertOcFavorite(OcFavorite ocFavorite);

    /**
     * 修改用户收藏记录
     * 
     * @param ocFavorite 用户收藏记录
     * @return 结果
     */
    public int updateOcFavorite(OcFavorite ocFavorite);

    /**
     * 批量删除用户收藏记录
     * 
     * @param userIds 需要删除的用户收藏记录主键集合
     * @return 结果
     */
    public int deleteOcFavoriteByUserIds(String[] userIds);

    /**
     * 删除用户收藏记录信息
     * 
     * @param userId 用户收藏记录主键
     * @return 结果
     */
    public int deleteOcFavoriteByUserId(String userId);
}
