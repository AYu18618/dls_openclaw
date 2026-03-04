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
import com.ruoyi.system.domain.OcFavorite;
import com.ruoyi.system.service.IOcFavoriteService;
import com.ruoyi.common.utils.poi.ExcelUtil;
import com.ruoyi.common.core.page.TableDataInfo;

/**
 * 用户收藏记录Controller
 * 
 * @author ruoyi
 * @date 2026-03-04
 */
@RestController
@RequestMapping("/system/oc_favorite")
public class OcFavoriteController extends BaseController
{
    @Autowired
    private IOcFavoriteService ocFavoriteService;

    /**
     * 查询用户收藏记录列表
     */
    @PreAuthorize("@ss.hasPermi('system:favorite:list')")
    @GetMapping("/list")
    public TableDataInfo list(OcFavorite ocFavorite)
    {
        startPage();
        List<OcFavorite> list = ocFavoriteService.selectOcFavoriteList(ocFavorite);
        return getDataTable(list);
    }

    /**
     * 导出用户收藏记录列表
     */
    @PreAuthorize("@ss.hasPermi('system:favorite:export')")
    @Log(title = "用户收藏记录", businessType = BusinessType.EXPORT)
    @PostMapping("/export")
    public void export(HttpServletResponse response, OcFavorite ocFavorite)
    {
        List<OcFavorite> list = ocFavoriteService.selectOcFavoriteList(ocFavorite);
        ExcelUtil<OcFavorite> util = new ExcelUtil<OcFavorite>(OcFavorite.class);
        util.exportExcel(response, list, "用户收藏记录数据");
    }

    /**
     * 获取用户收藏记录详细信息
     */
    @PreAuthorize("@ss.hasPermi('system:favorite:query')")
    @GetMapping(value = "/{userId}")
    public AjaxResult getInfo(@PathVariable("userId") String userId)
    {
        return success(ocFavoriteService.selectOcFavoriteByUserId(userId));
    }

    /**
     * 新增用户收藏记录
     */
    @PreAuthorize("@ss.hasPermi('system:favorite:add')")
    @Log(title = "用户收藏记录", businessType = BusinessType.INSERT)
    @PostMapping
    public AjaxResult add(@RequestBody OcFavorite ocFavorite)
    {
        return toAjax(ocFavoriteService.insertOcFavorite(ocFavorite));
    }

    /**
     * 修改用户收藏记录
     */
    @PreAuthorize("@ss.hasPermi('system:favorite:edit')")
    @Log(title = "用户收藏记录", businessType = BusinessType.UPDATE)
    @PutMapping
    public AjaxResult edit(@RequestBody OcFavorite ocFavorite)
    {
        return toAjax(ocFavoriteService.updateOcFavorite(ocFavorite));
    }

    /**
     * 删除用户收藏记录
     */
    @PreAuthorize("@ss.hasPermi('system:favorite:remove')")
    @Log(title = "用户收藏记录", businessType = BusinessType.DELETE)
	@DeleteMapping("/{userIds}")
    public AjaxResult remove(@PathVariable String[] userIds)
    {
        return toAjax(ocFavoriteService.deleteOcFavoriteByUserIds(userIds));
    }
}
