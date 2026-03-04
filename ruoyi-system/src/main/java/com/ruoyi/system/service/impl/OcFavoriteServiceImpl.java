package com.ruoyi.system.service.impl;

import java.util.List;
import com.ruoyi.common.utils.DateUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import com.ruoyi.system.mapper.OcFavoriteMapper;
import com.ruoyi.system.domain.OcFavorite;
import com.ruoyi.system.service.IOcFavoriteService;

/**
 * 用户收藏记录Service业务层处理
 * 
 * @author ruoyi
 * @date 2026-03-04
 */
@Service
public class OcFavoriteServiceImpl implements IOcFavoriteService 
{
    @Autowired
    private OcFavoriteMapper ocFavoriteMapper;

    /**
     * 查询用户收藏记录
     * 
     * @param userId 用户收藏记录主键
     * @return 用户收藏记录
     */
    @Override
    public OcFavorite selectOcFavoriteByUserId(String userId)
    {
        return ocFavoriteMapper.selectOcFavoriteByUserId(userId);
    }

    /**
     * 查询用户收藏记录列表
     * 
     * @param ocFavorite 用户收藏记录
     * @return 用户收藏记录
     */
    @Override
    public List<OcFavorite> selectOcFavoriteList(OcFavorite ocFavorite)
    {
        return ocFavoriteMapper.selectOcFavoriteList(ocFavorite);
    }

    /**
     * 新增用户收藏记录
     * 
     * @param ocFavorite 用户收藏记录
     * @return 结果
     */
    @Override
    public int insertOcFavorite(OcFavorite ocFavorite)
    {
        ocFavorite.setCreateTime(DateUtils.getNowDate());
        return ocFavoriteMapper.insertOcFavorite(ocFavorite);
    }

    /**
     * 修改用户收藏记录
     * 
     * @param ocFavorite 用户收藏记录
     * @return 结果
     */
    @Override
    public int updateOcFavorite(OcFavorite ocFavorite)
    {
        return ocFavoriteMapper.updateOcFavorite(ocFavorite);
    }

    /**
     * 批量删除用户收藏记录
     * 
     * @param userIds 需要删除的用户收藏记录主键
     * @return 结果
     */
    @Override
    public int deleteOcFavoriteByUserIds(String[] userIds)
    {
        return ocFavoriteMapper.deleteOcFavoriteByUserIds(userIds);
    }

    /**
     * 删除用户收藏记录信息
     * 
     * @param userId 用户收藏记录主键
     * @return 结果
     */
    @Override
    public int deleteOcFavoriteByUserId(String userId)
    {
        return ocFavoriteMapper.deleteOcFavoriteByUserId(userId);
    }
}
