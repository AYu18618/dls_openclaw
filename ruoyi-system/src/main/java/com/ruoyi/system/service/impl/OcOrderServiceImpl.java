package com.ruoyi.system.service.impl;

import java.util.List;
import com.ruoyi.common.utils.DateUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import com.ruoyi.system.mapper.OcOrderMapper;
import com.ruoyi.system.domain.OcOrder;
import com.ruoyi.system.service.IOcOrderService;

/**
 * 交易订单Service业务层处理
 * 
 * @author ruoyi
 * @date 2026-03-04
 */
@Service
public class OcOrderServiceImpl implements IOcOrderService 
{
    @Autowired
    private OcOrderMapper ocOrderMapper;

    /**
     * 查询交易订单
     * 
     * @param id 交易订单主键
     * @return 交易订单
     */
    @Override
    public OcOrder selectOcOrderById(String id)
    {
        return ocOrderMapper.selectOcOrderById(id);
    }

    /**
     * 查询交易订单列表
     * 
     * @param ocOrder 交易订单
     * @return 交易订单
     */
    @Override
    public List<OcOrder> selectOcOrderList(OcOrder ocOrder)
    {
        return ocOrderMapper.selectOcOrderList(ocOrder);
    }

    /**
     * 新增交易订单
     * 
     * @param ocOrder 交易订单
     * @return 结果
     */
    @Override
    public int insertOcOrder(OcOrder ocOrder)
    {
        ocOrder.setCreateTime(DateUtils.getNowDate());
        return ocOrderMapper.insertOcOrder(ocOrder);
    }

    /**
     * 修改交易订单
     * 
     * @param ocOrder 交易订单
     * @return 结果
     */
    @Override
    public int updateOcOrder(OcOrder ocOrder)
    {
        ocOrder.setUpdateTime(DateUtils.getNowDate());
        return ocOrderMapper.updateOcOrder(ocOrder);
    }

    /**
     * 批量删除交易订单
     * 
     * @param ids 需要删除的交易订单主键
     * @return 结果
     */
    @Override
    public int deleteOcOrderByIds(String[] ids)
    {
        return ocOrderMapper.deleteOcOrderByIds(ids);
    }

    /**
     * 删除交易订单信息
     * 
     * @param id 交易订单主键
     * @return 结果
     */
    @Override
    public int deleteOcOrderById(String id)
    {
        return ocOrderMapper.deleteOcOrderById(id);
    }
}
