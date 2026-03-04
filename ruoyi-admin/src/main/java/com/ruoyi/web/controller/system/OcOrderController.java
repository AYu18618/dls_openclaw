package com.ruoyi.system.controller;

import java.util.List;
import javax.servlet.http.HttpServletResponse;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import com.ruoyi.common.annotation.Log;
import com.ruoyi.common.core.controller.BaseController;
import com.ruoyi.common.core.domain.AjaxResult;
import com.ruoyi.common.enums.BusinessType;
import com.ruoyi.system.domain.OcOrder;
import com.ruoyi.system.service.IOcOrderService;
import com.ruoyi.common.utils.poi.ExcelUtil;
import com.ruoyi.common.core.page.TableDataInfo;

/**
 * 交易订单Controller
 * 
 * @author ruoyi
 * @date 2026-03-04
 */
@RestController
@RequestMapping("/system/oc_order")
public class OcOrderController extends BaseController
{
    @Autowired
    private IOcOrderService ocOrderService;

    /**
     * 查询交易订单列表
     */
    @PreAuthorize("@ss.hasPermi('system:order:list')")
    @GetMapping("/list")
    public TableDataInfo list(OcOrder ocOrder)
    {
        startPage();
        List<OcOrder> list = ocOrderService.selectOcOrderList(ocOrder);
        return getDataTable(list);
    }

    /**
     * 导出交易订单列表
     */
    @PreAuthorize("@ss.hasPermi('system:order:export')")
    @Log(title = "交易订单", businessType = BusinessType.EXPORT)
    @PostMapping("/export")
    public void export(HttpServletResponse response, OcOrder ocOrder)
    {
        List<OcOrder> list = ocOrderService.selectOcOrderList(ocOrder);
        ExcelUtil<OcOrder> util = new ExcelUtil<OcOrder>(OcOrder.class);
        util.exportExcel(response, list, "交易订单数据");
    }

    /**
     * 获取交易订单详细信息
     */
    @PreAuthorize("@ss.hasPermi('system:order:query')")
    @GetMapping(value = "/{id}")
    public AjaxResult getInfo(@PathVariable("id") String id)
    {
        return success(ocOrderService.selectOcOrderById(id));
    }

    /**
     * 新增交易订单
     */
    @PreAuthorize("@ss.hasPermi('system:order:add')")
    @Log(title = "交易订单", businessType = BusinessType.INSERT)
    @PostMapping
    public AjaxResult add(@RequestBody OcOrder ocOrder)
    {
        return toAjax(ocOrderService.insertOcOrder(ocOrder));
    }

    /**
     * 修改交易订单
     */
    @PreAuthorize("@ss.hasPermi('system:order:edit')")
    @Log(title = "交易订单", businessType = BusinessType.UPDATE)
    @PutMapping
    public AjaxResult edit(@RequestBody OcOrder ocOrder)
    {
        return toAjax(ocOrderService.updateOcOrder(ocOrder));
    }

    /**
     * 删除交易订单
     */
    @PreAuthorize("@ss.hasPermi('system:order:remove')")
    @Log(title = "交易订单", businessType = BusinessType.DELETE)
	@DeleteMapping("/{ids}")
    public AjaxResult remove(@PathVariable String[] ids)
    {
        return toAjax(ocOrderService.deleteOcOrderByIds(ids));
    }
}
