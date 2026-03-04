package com.ruoyi.system.service;

import java.util.List;
import com.ruoyi.system.domain.OcReview;

/**
 * 实例评价Service接口
 * 
 * @author ruoyi
 * @date 2026-03-04
 */
public interface IOcReviewService 
{
    /**
     * 查询实例评价
     * 
     * @param id 实例评价主键
     * @return 实例评价
     */
    public OcReview selectOcReviewById(String id);

    /**
     * 查询实例评价列表
     * 
     * @param ocReview 实例评价
     * @return 实例评价集合
     */
    public List<OcReview> selectOcReviewList(OcReview ocReview);

    /**
     * 新增实例评价
     * 
     * @param ocReview 实例评价
     * @return 结果
     */
    public int insertOcReview(OcReview ocReview);

    /**
     * 修改实例评价
     * 
     * @param ocReview 实例评价
     * @return 结果
     */
    public int updateOcReview(OcReview ocReview);

    /**
     * 批量删除实例评价
     * 
     * @param ids 需要删除的实例评价主键集合
     * @return 结果
     */
    public int deleteOcReviewByIds(String[] ids);

    /**
     * 删除实例评价信息
     * 
     * @param id 实例评价主键
     * @return 结果
     */
    public int deleteOcReviewById(String id);
}
