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
import com.ruoyi.system.domain.OcInstance;
import com.ruoyi.system.service.IOcInstanceService;
import com.ruoyi.common.utils.poi.ExcelUtil;
import com.ruoyi.common.core.page.TableDataInfo;

/**
 * 实例信息Controller
 * 
 * @author ruoyi
 * @date 2026-03-04
 */
@RestController
@RequestMapping("/system/oc_instance")
public class OcInstanceController extends BaseController
{
    @Autowired
    private IOcInstanceService ocInstanceService;

    /**
     * 查询实例信息列表
     */
    @PreAuthorize("@ss.hasPermi('system:instance:list')")
    @GetMapping("/list")
    public TableDataInfo list(OcInstance ocInstance)
    {
        startPage();
        List<OcInstance> list = ocInstanceService.selectOcInstanceList(ocInstance);
        return getDataTable(list);
    }

    /**
     * 导出实例信息列表
     */
    @PreAuthorize("@ss.hasPermi('system:instance:export')")
    @Log(title = "实例信息", businessType = BusinessType.EXPORT)
    @PostMapping("/export")
    public void export(HttpServletResponse response, OcInstance ocInstance)
    {
        List<OcInstance> list = ocInstanceService.selectOcInstanceList(ocInstance);
        ExcelUtil<OcInstance> util = new ExcelUtil<OcInstance>(OcInstance.class);
        util.exportExcel(response, list, "实例信息数据");
    }

    /**
     * 获取实例信息详细信息
     */
    @PreAuthorize("@ss.hasPermi('system:instance:query')")
    @GetMapping(value = "/{id}")
    public AjaxResult getInfo(@PathVariable("id") String id)
    {
        return success(ocInstanceService.selectOcInstanceById(id));
    }

    /**
     * 新增实例信息
     */
    @PreAuthorize("@ss.hasPermi('system:instance:add')")
    @Log(title = "实例信息", businessType = BusinessType.INSERT)
    @PostMapping
    public AjaxResult add(@RequestBody OcInstance ocInstance)
    {
        return toAjax(ocInstanceService.insertOcInstance(ocInstance));
    }

    /**
     * 修改实例信息
     */
    @PreAuthorize("@ss.hasPermi('system:instance:edit')")
    @Log(title = "实例信息", businessType = BusinessType.UPDATE)
    @PutMapping
    public AjaxResult edit(@RequestBody OcInstance ocInstance)
    {
        return toAjax(ocInstanceService.updateOcInstance(ocInstance));
    }

    /**
     * 删除实例信息
     */
    @PreAuthorize("@ss.hasPermi('system:instance:remove')")
    @Log(title = "实例信息", businessType = BusinessType.DELETE)
	@DeleteMapping("/{ids}")
    public AjaxResult remove(@PathVariable String[] ids)
    {
        return toAjax(ocInstanceService.deleteOcInstanceByIds(ids));
    }
}
