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
import com.ruoyi.system.domain.OcReview;
import com.ruoyi.system.service.IOcReviewService;
import com.ruoyi.common.utils.poi.ExcelUtil;
import com.ruoyi.common.core.page.TableDataInfo;

/**
 * 实例评价Controller
 * 
 * @author ruoyi
 * @date 2026-03-04
 */
@RestController
@RequestMapping("/system/oc_review")
public class OcReviewController extends BaseController
{
    @Autowired
    private IOcReviewService ocReviewService;

    /**
     * 查询实例评价列表
     */
    @PreAuthorize("@ss.hasPermi('system:review:list')")
    @GetMapping("/list")
    public TableDataInfo list(OcReview ocReview)
    {
        startPage();
        List<OcReview> list = ocReviewService.selectOcReviewList(ocReview);
        return getDataTable(list);
    }

    /**
     * 导出实例评价列表
     */
    @PreAuthorize("@ss.hasPermi('system:review:export')")
    @Log(title = "实例评价", businessType = BusinessType.EXPORT)
    @PostMapping("/export")
    public void export(HttpServletResponse response, OcReview ocReview)
    {
        List<OcReview> list = ocReviewService.selectOcReviewList(ocReview);
        ExcelUtil<OcReview> util = new ExcelUtil<OcReview>(OcReview.class);
        util.exportExcel(response, list, "实例评价数据");
    }

    /**
     * 获取实例评价详细信息
     */
    @PreAuthorize("@ss.hasPermi('system:review:query')")
    @GetMapping(value = "/{id}")
    public AjaxResult getInfo(@PathVariable("id") String id)
    {
        return success(ocReviewService.selectOcReviewById(id));
    }

    /**
     * 新增实例评价
     */
    @PreAuthorize("@ss.hasPermi('system:review:add')")
    @Log(title = "实例评价", businessType = BusinessType.INSERT)
    @PostMapping
    public AjaxResult add(@RequestBody OcReview ocReview)
    {
        return toAjax(ocReviewService.insertOcReview(ocReview));
    }

    /**
     * 修改实例评价
     */
    @PreAuthorize("@ss.hasPermi('system:review:edit')")
    @Log(title = "实例评价", businessType = BusinessType.UPDATE)
    @PutMapping
    public AjaxResult edit(@RequestBody OcReview ocReview)
    {
        return toAjax(ocReviewService.updateOcReview(ocReview));
    }

    /**
     * 删除实例评价
     */
    @PreAuthorize("@ss.hasPermi('system:review:remove')")
    @Log(title = "实例评价", businessType = BusinessType.DELETE)
	@DeleteMapping("/{ids}")
    public AjaxResult remove(@PathVariable String[] ids)
    {
        return toAjax(ocReviewService.deleteOcReviewByIds(ids));
    }
}
