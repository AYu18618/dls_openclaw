package com.ruoyi.system.service;

import java.util.List;
import com.ruoyi.system.domain.OcOrder;

/**
 * 交易订单Service接口
 * 
 * @author ruoyi
 * @date 2026-03-04
 */
public interface IOcOrderService 
{
    /**
     * 查询交易订单
     * 
     * @param id 交易订单主键
     * @return 交易订单
     */
    public OcOrder selectOcOrderById(String id);

    /**
     * 查询交易订单列表
     * 
     * @param ocOrder 交易订单
     * @return 交易订单集合
     */
    public List<OcOrder> selectOcOrderList(OcOrder ocOrder);

    /**
     * 新增交易订单
     * 
     * @param ocOrder 交易订单
     * @return 结果
     */
    public int insertOcOrder(OcOrder ocOrder);

    /**
     * 修改交易订单
     * 
     * @param ocOrder 交易订单
     * @return 结果
     */
    public int updateOcOrder(OcOrder ocOrder);

    /**
     * 批量删除交易订单
     * 
     * @param ids 需要删除的交易订单主键集合
     * @return 结果
     */
    public int deleteOcOrderByIds(String[] ids);

    /**
     * 删除交易订单信息
     * 
     * @param id 交易订单主键
     * @return 结果
     */
    public int deleteOcOrderById(String id);
}
