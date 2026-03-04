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
import com.ruoyi.system.domain.OcWithdrawal;
import com.ruoyi.system.service.IOcWithdrawalService;
import com.ruoyi.common.utils.poi.ExcelUtil;
import com.ruoyi.common.core.page.TableDataInfo;

/**
 * 创作者提现记录Controller
 * 
 * @author ruoyi
 * @date 2026-03-04
 */
@RestController
@RequestMapping("/system/oc_withdrawal")
public class OcWithdrawalController extends BaseController
{
    @Autowired
    private IOcWithdrawalService ocWithdrawalService;

    /**
     * 查询创作者提现记录列表
     */
    @PreAuthorize("@ss.hasPermi('system:withdrawal:list')")
    @GetMapping("/list")
    public TableDataInfo list(OcWithdrawal ocWithdrawal)
    {
        startPage();
        List<OcWithdrawal> list = ocWithdrawalService.selectOcWithdrawalList(ocWithdrawal);
        return getDataTable(list);
    }

    /**
     * 导出创作者提现记录列表
     */
    @PreAuthorize("@ss.hasPermi('system:withdrawal:export')")
    @Log(title = "创作者提现记录", businessType = BusinessType.EXPORT)
    @PostMapping("/export")
    public void export(HttpServletResponse response, OcWithdrawal ocWithdrawal)
    {
        List<OcWithdrawal> list = ocWithdrawalService.selectOcWithdrawalList(ocWithdrawal);
        ExcelUtil<OcWithdrawal> util = new ExcelUtil<OcWithdrawal>(OcWithdrawal.class);
        util.exportExcel(response, list, "创作者提现记录数据");
    }

    /**
     * 获取创作者提现记录详细信息
     */
    @PreAuthorize("@ss.hasPermi('system:withdrawal:query')")
    @GetMapping(value = "/{id}")
    public AjaxResult getInfo(@PathVariable("id") String id)
    {
        return success(ocWithdrawalService.selectOcWithdrawalById(id));
    }

    /**
     * 新增创作者提现记录
     */
    @PreAuthorize("@ss.hasPermi('system:withdrawal:add')")
    @Log(title = "创作者提现记录", businessType = BusinessType.INSERT)
    @PostMapping
    public AjaxResult add(@RequestBody OcWithdrawal ocWithdrawal)
    {
        return toAjax(ocWithdrawalService.insertOcWithdrawal(ocWithdrawal));
    }

    /**
     * 修改创作者提现记录
     */
    @PreAuthorize("@ss.hasPermi('system:withdrawal:edit')")
    @Log(title = "创作者提现记录", businessType = BusinessType.UPDATE)
    @PutMapping
    public AjaxResult edit(@RequestBody OcWithdrawal ocWithdrawal)
    {
        return toAjax(ocWithdrawalService.updateOcWithdrawal(ocWithdrawal));
    }

    /**
     * 删除创作者提现记录
     */
    @PreAuthorize("@ss.hasPermi('system:withdrawal:remove')")
    @Log(title = "创作者提现记录", businessType = BusinessType.DELETE)
	@DeleteMapping("/{ids}")
    public AjaxResult remove(@PathVariable String[] ids)
    {
        return toAjax(ocWithdrawalService.deleteOcWithdrawalByIds(ids));
    }
}
