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
import com.ruoyi.system.domain.OcMembership;
import com.ruoyi.system.service.IOcMembershipService;
import com.ruoyi.common.utils.poi.ExcelUtil;
import com.ruoyi.common.core.page.TableDataInfo;

/**
 * 会员购买记录Controller
 * 
 * @author ruoyi
 * @date 2026-03-04
 */
@RestController
@RequestMapping("/system/oc_membership")
public class OcMembershipController extends BaseController
{
    @Autowired
    private IOcMembershipService ocMembershipService;

    /**
     * 查询会员购买记录列表
     */
    @PreAuthorize("@ss.hasPermi('system:membership:list')")
    @GetMapping("/list")
    public TableDataInfo list(OcMembership ocMembership)
    {
        startPage();
        List<OcMembership> list = ocMembershipService.selectOcMembershipList(ocMembership);
        return getDataTable(list);
    }

    /**
     * 导出会员购买记录列表
     */
    @PreAuthorize("@ss.hasPermi('system:membership:export')")
    @Log(title = "会员购买记录", businessType = BusinessType.EXPORT)
    @PostMapping("/export")
    public void export(HttpServletResponse response, OcMembership ocMembership)
    {
        List<OcMembership> list = ocMembershipService.selectOcMembershipList(ocMembership);
        ExcelUtil<OcMembership> util = new ExcelUtil<OcMembership>(OcMembership.class);
        util.exportExcel(response, list, "会员购买记录数据");
    }

    /**
     * 获取会员购买记录详细信息
     */
    @PreAuthorize("@ss.hasPermi('system:membership:query')")
    @GetMapping(value = "/{id}")
    public AjaxResult getInfo(@PathVariable("id") String id)
    {
        return success(ocMembershipService.selectOcMembershipById(id));
    }

    /**
     * 新增会员购买记录
     */
    @PreAuthorize("@ss.hasPermi('system:membership:add')")
    @Log(title = "会员购买记录", businessType = BusinessType.INSERT)
    @PostMapping
    public AjaxResult add(@RequestBody OcMembership ocMembership)
    {
        return toAjax(ocMembershipService.insertOcMembership(ocMembership));
    }

    /**
     * 修改会员购买记录
     */
    @PreAuthorize("@ss.hasPermi('system:membership:edit')")
    @Log(title = "会员购买记录", businessType = BusinessType.UPDATE)
    @PutMapping
    public AjaxResult edit(@RequestBody OcMembership ocMembership)
    {
        return toAjax(ocMembershipService.updateOcMembership(ocMembership));
    }

    /**
     * 删除会员购买记录
     */
    @PreAuthorize("@ss.hasPermi('system:membership:remove')")
    @Log(title = "会员购买记录", businessType = BusinessType.DELETE)
	@DeleteMapping("/{ids}")
    public AjaxResult remove(@PathVariable String[] ids)
    {
        return toAjax(ocMembershipService.deleteOcMembershipByIds(ids));
    }
}
