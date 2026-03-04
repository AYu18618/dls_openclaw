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
import com.ruoyi.system.domain.OcAffiliateLink;
import com.ruoyi.system.service.IOcAffiliateLinkService;
import com.ruoyi.common.utils.poi.ExcelUtil;
import com.ruoyi.common.core.page.TableDataInfo;

/**
 * 推广链接记录Controller
 * 
 * @author ruoyi
 * @date 2026-03-04
 */
@RestController
@RequestMapping("/system/oc_link")
public class OcAffiliateLinkController extends BaseController
{
    @Autowired
    private IOcAffiliateLinkService ocAffiliateLinkService;

    /**
     * 查询推广链接记录列表
     */
    @PreAuthorize("@ss.hasPermi('system:link:list')")
    @GetMapping("/list")
    public TableDataInfo list(OcAffiliateLink ocAffiliateLink)
    {
        startPage();
        List<OcAffiliateLink> list = ocAffiliateLinkService.selectOcAffiliateLinkList(ocAffiliateLink);
        return getDataTable(list);
    }

    /**
     * 导出推广链接记录列表
     */
    @PreAuthorize("@ss.hasPermi('system:link:export')")
    @Log(title = "推广链接记录", businessType = BusinessType.EXPORT)
    @PostMapping("/export")
    public void export(HttpServletResponse response, OcAffiliateLink ocAffiliateLink)
    {
        List<OcAffiliateLink> list = ocAffiliateLinkService.selectOcAffiliateLinkList(ocAffiliateLink);
        ExcelUtil<OcAffiliateLink> util = new ExcelUtil<OcAffiliateLink>(OcAffiliateLink.class);
        util.exportExcel(response, list, "推广链接记录数据");
    }

    /**
     * 获取推广链接记录详细信息
     */
    @PreAuthorize("@ss.hasPermi('system:link:query')")
    @GetMapping(value = "/{id}")
    public AjaxResult getInfo(@PathVariable("id") String id)
    {
        return success(ocAffiliateLinkService.selectOcAffiliateLinkById(id));
    }

    /**
     * 新增推广链接记录
     */
    @PreAuthorize("@ss.hasPermi('system:link:add')")
    @Log(title = "推广链接记录", businessType = BusinessType.INSERT)
    @PostMapping
    public AjaxResult add(@RequestBody OcAffiliateLink ocAffiliateLink)
    {
        return toAjax(ocAffiliateLinkService.insertOcAffiliateLink(ocAffiliateLink));
    }

    /**
     * 修改推广链接记录
     */
    @PreAuthorize("@ss.hasPermi('system:link:edit')")
    @Log(title = "推广链接记录", businessType = BusinessType.UPDATE)
    @PutMapping
    public AjaxResult edit(@RequestBody OcAffiliateLink ocAffiliateLink)
    {
        return toAjax(ocAffiliateLinkService.updateOcAffiliateLink(ocAffiliateLink));
    }

    /**
     * 删除推广链接记录
     */
    @PreAuthorize("@ss.hasPermi('system:link:remove')")
    @Log(title = "推广链接记录", businessType = BusinessType.DELETE)
	@DeleteMapping("/{ids}")
    public AjaxResult remove(@PathVariable String[] ids)
    {
        return toAjax(ocAffiliateLinkService.deleteOcAffiliateLinkByIds(ids));
    }
}
