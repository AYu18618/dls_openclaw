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
import com.ruoyi.system.domain.OcInstanceTag;
import com.ruoyi.system.service.IOcInstanceTagService;
import com.ruoyi.common.utils.poi.ExcelUtil;
import com.ruoyi.common.core.page.TableDataInfo;

/**
 * 实例与标签关联Controller
 * 
 * @author ruoyi
 * @date 2026-03-04
 */
@RestController
@RequestMapping("/system/oc_tag")
public class OcInstanceTagController extends BaseController
{
    @Autowired
    private IOcInstanceTagService ocInstanceTagService;

    /**
     * 查询实例与标签关联列表
     */
    @PreAuthorize("@ss.hasPermi('system:tag:list')")
    @GetMapping("/list")
    public TableDataInfo list(OcInstanceTag ocInstanceTag)
    {
        startPage();
        List<OcInstanceTag> list = ocInstanceTagService.selectOcInstanceTagList(ocInstanceTag);
        return getDataTable(list);
    }

    /**
     * 导出实例与标签关联列表
     */
    @PreAuthorize("@ss.hasPermi('system:tag:export')")
    @Log(title = "实例与标签关联", businessType = BusinessType.EXPORT)
    @PostMapping("/export")
    public void export(HttpServletResponse response, OcInstanceTag ocInstanceTag)
    {
        List<OcInstanceTag> list = ocInstanceTagService.selectOcInstanceTagList(ocInstanceTag);
        ExcelUtil<OcInstanceTag> util = new ExcelUtil<OcInstanceTag>(OcInstanceTag.class);
        util.exportExcel(response, list, "实例与标签关联数据");
    }

    /**
     * 获取实例与标签关联详细信息
     */
    @PreAuthorize("@ss.hasPermi('system:tag:query')")
    @GetMapping(value = "/{instanceId}")
    public AjaxResult getInfo(@PathVariable("instanceId") String instanceId)
    {
        return success(ocInstanceTagService.selectOcInstanceTagByInstanceId(instanceId));
    }

    /**
     * 新增实例与标签关联
     */
    @PreAuthorize("@ss.hasPermi('system:tag:add')")
    @Log(title = "实例与标签关联", businessType = BusinessType.INSERT)
    @PostMapping
    public AjaxResult add(@RequestBody OcInstanceTag ocInstanceTag)
    {
        return toAjax(ocInstanceTagService.insertOcInstanceTag(ocInstanceTag));
    }

    /**
     * 修改实例与标签关联
     */
    @PreAuthorize("@ss.hasPermi('system:tag:edit')")
    @Log(title = "实例与标签关联", businessType = BusinessType.UPDATE)
    @PutMapping
    public AjaxResult edit(@RequestBody OcInstanceTag ocInstanceTag)
    {
        return toAjax(ocInstanceTagService.updateOcInstanceTag(ocInstanceTag));
    }

    /**
     * 删除实例与标签关联
     */
    @PreAuthorize("@ss.hasPermi('system:tag:remove')")
    @Log(title = "实例与标签关联", businessType = BusinessType.DELETE)
	@DeleteMapping("/{instanceIds}")
    public AjaxResult remove(@PathVariable String[] instanceIds)
    {
        return toAjax(ocInstanceTagService.deleteOcInstanceTagByInstanceIds(instanceIds));
    }
}
