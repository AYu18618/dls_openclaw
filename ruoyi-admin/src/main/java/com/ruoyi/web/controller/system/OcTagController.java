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
import com.ruoyi.system.domain.OcTag;
import com.ruoyi.system.service.IOcTagService;
import com.ruoyi.common.utils.poi.ExcelUtil;
import com.ruoyi.common.core.page.TableDataInfo;

/**
 * 实例标签Controller
 * 
 * @author ruoyi
 * @date 2026-03-04
 */
@RestController
@RequestMapping("/system/oc_oc_tag")
public class OcTagController extends BaseController
{
    @Autowired
    private IOcTagService ocTagService;

    /**
     * 查询实例标签列表
     */
    @PreAuthorize("@ss.hasPermi('system:tag:list')")
    @GetMapping("/list")
    public TableDataInfo list(OcTag ocTag)
    {
        startPage();
        List<OcTag> list = ocTagService.selectOcTagList(ocTag);
        return getDataTable(list);
    }

    /**
     * 导出实例标签列表
     */
    @PreAuthorize("@ss.hasPermi('system:tag:export')")
    @Log(title = "实例标签", businessType = BusinessType.EXPORT)
    @PostMapping("/export")
    public void export(HttpServletResponse response, OcTag ocTag)
    {
        List<OcTag> list = ocTagService.selectOcTagList(ocTag);
        ExcelUtil<OcTag> util = new ExcelUtil<OcTag>(OcTag.class);
        util.exportExcel(response, list, "实例标签数据");
    }

    /**
     * 获取实例标签详细信息
     */
    @PreAuthorize("@ss.hasPermi('system:tag:query')")
    @GetMapping(value = "/{id}")
    public AjaxResult getInfo(@PathVariable("id") String id)
    {
        return success(ocTagService.selectOcTagById(id));
    }

    /**
     * 新增实例标签
     */
    @PreAuthorize("@ss.hasPermi('system:tag:add')")
    @Log(title = "实例标签", businessType = BusinessType.INSERT)
    @PostMapping
    public AjaxResult add(@RequestBody OcTag ocTag)
    {
        return toAjax(ocTagService.insertOcTag(ocTag));
    }

    /**
     * 修改实例标签
     */
    @PreAuthorize("@ss.hasPermi('system:tag:edit')")
    @Log(title = "实例标签", businessType = BusinessType.UPDATE)
    @PutMapping
    public AjaxResult edit(@RequestBody OcTag ocTag)
    {
        return toAjax(ocTagService.updateOcTag(ocTag));
    }

    /**
     * 删除实例标签
     */
    @PreAuthorize("@ss.hasPermi('system:tag:remove')")
    @Log(title = "实例标签", businessType = BusinessType.DELETE)
	@DeleteMapping("/{ids}")
    public AjaxResult remove(@PathVariable String[] ids)
    {
        return toAjax(ocTagService.deleteOcTagByIds(ids));
    }
}
