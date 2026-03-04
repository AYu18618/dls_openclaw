package com.ruoyi.system.service.impl;

import java.util.List;
import com.ruoyi.common.utils.DateUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import com.ruoyi.system.mapper.OcReviewMapper;
import com.ruoyi.system.domain.OcReview;
import com.ruoyi.system.service.IOcReviewService;

/**
 * 实例评价Service业务层处理
 * 
 * @author ruoyi
 * @date 2026-03-04
 */
@Service
public class OcReviewServiceImpl implements IOcReviewService 
{
    @Autowired
    private OcReviewMapper ocReviewMapper;

    /**
     * 查询实例评价
     * 
     * @param id 实例评价主键
     * @return 实例评价
     */
    @Override
    public OcReview selectOcReviewById(String id)
    {
        return ocReviewMapper.selectOcReviewById(id);
    }

    /**
     * 查询实例评价列表
     * 
     * @param ocReview 实例评价
     * @return 实例评价
     */
    @Override
    public List<OcReview> selectOcReviewList(OcReview ocReview)
    {
        return ocReviewMapper.selectOcReviewList(ocReview);
    }

    /**
     * 新增实例评价
     * 
     * @param ocReview 实例评价
     * @return 结果
     */
    @Override
    public int insertOcReview(OcReview ocReview)
    {
        ocReview.setCreateTime(DateUtils.getNowDate());
        return ocReviewMapper.insertOcReview(ocReview);
    }

    /**
     * 修改实例评价
     * 
     * @param ocReview 实例评价
     * @return 结果
     */
    @Override
    public int updateOcReview(OcReview ocReview)
    {
        ocReview.setUpdateTime(DateUtils.getNowDate());
        return ocReviewMapper.updateOcReview(ocReview);
    }

    /**
     * 批量删除实例评价
     * 
     * @param ids 需要删除的实例评价主键
     * @return 结果
     */
    @Override
    public int deleteOcReviewByIds(String[] ids)
    {
        return ocReviewMapper.deleteOcReviewByIds(ids);
    }

    /**
     * 删除实例评价信息
     * 
     * @param id 实例评价主键
     * @return 结果
     */
    @Override
    public int deleteOcReviewById(String id)
    {
        return ocReviewMapper.deleteOcReviewById(id);
    }
}
