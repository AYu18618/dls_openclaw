package com.ruoyi.system.service;

import java.util.List;
import com.ruoyi.system.domain.OcUser;

/**
 * 前端业务用户Service接口
 * 
 * @author ruoyi
 * @date 2026-03-04
 */
public interface IOcUserService 
{
    /**
     * 查询前端业务用户
     * 
     * @param id 前端业务用户主键
     * @return 前端业务用户
     */
    public OcUser selectOcUserById(String id);

    /**
     * 查询前端业务用户列表
     * 
     * @param ocUser 前端业务用户
     * @return 前端业务用户集合
     */
    public List<OcUser> selectOcUserList(OcUser ocUser);

    /**
     * 新增前端业务用户
     * 
     * @param ocUser 前端业务用户
     * @return 结果
     */
    public int insertOcUser(OcUser ocUser);

    /**
     * 修改前端业务用户
     * 
     * @param ocUser 前端业务用户
     * @return 结果
     */
    public int updateOcUser(OcUser ocUser);

    /**
     * 批量删除前端业务用户
     * 
     * @param ids 需要删除的前端业务用户主键集合
     * @return 结果
     */
    public int deleteOcUserByIds(String[] ids);

    /**
     * 删除前端业务用户信息
     * 
     * @param id 前端业务用户主键
     * @return 结果
     */
    public int deleteOcUserById(String id);
}
