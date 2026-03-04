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
import com.ruoyi.system.domain.OcUser;
import com.ruoyi.system.service.IOcUserService;
import com.ruoyi.common.utils.poi.ExcelUtil;
import com.ruoyi.common.core.page.TableDataInfo;

/**
 * 前端业务用户Controller
 * 
 * @author ruoyi
 * @date 2026-03-04
 */
@RestController
@RequestMapping("/system/oc_oc_user")
public class OcUserController extends BaseController
{
    @Autowired
    private IOcUserService ocUserService;

    /**
     * 查询前端业务用户列表
     */
    @PreAuthorize("@ss.hasPermi('system:user:list')")
    @GetMapping("/list")
    public TableDataInfo list(OcUser ocUser)
    {
        startPage();
        List<OcUser> list = ocUserService.selectOcUserList(ocUser);
        return getDataTable(list);
    }

    /**
     * 导出前端业务用户列表
     */
    @PreAuthorize("@ss.hasPermi('system:user:export')")
    @Log(title = "前端业务用户", businessType = BusinessType.EXPORT)
    @PostMapping("/export")
    public void export(HttpServletResponse response, OcUser ocUser)
    {
        List<OcUser> list = ocUserService.selectOcUserList(ocUser);
        ExcelUtil<OcUser> util = new ExcelUtil<OcUser>(OcUser.class);
        util.exportExcel(response, list, "前端业务用户数据");
    }

    /**
     * 获取前端业务用户详细信息
     */
    @PreAuthorize("@ss.hasPermi('system:user:query')")
    @GetMapping(value = "/{id}")
    public AjaxResult getInfo(@PathVariable("id") String id)
    {
        return success(ocUserService.selectOcUserById(id));
    }

    /**
     * 新增前端业务用户
     */
    @PreAuthorize("@ss.hasPermi('system:user:add')")
    @Log(title = "前端业务用户", businessType = BusinessType.INSERT)
    @PostMapping
    public AjaxResult add(@RequestBody OcUser ocUser)
    {
        return toAjax(ocUserService.insertOcUser(ocUser));
    }

    /**
     * 修改前端业务用户
     */
    @PreAuthorize("@ss.hasPermi('system:user:edit')")
    @Log(title = "前端业务用户", businessType = BusinessType.UPDATE)
    @PutMapping
    public AjaxResult edit(@RequestBody OcUser ocUser)
    {
        return toAjax(ocUserService.updateOcUser(ocUser));
    }

    /**
     * 删除前端业务用户
     */
    @PreAuthorize("@ss.hasPermi('system:user:remove')")
    @Log(title = "前端业务用户", businessType = BusinessType.DELETE)
	@DeleteMapping("/{ids}")
    public AjaxResult remove(@PathVariable String[] ids)
    {
        return toAjax(ocUserService.deleteOcUserByIds(ids));
    }
}
