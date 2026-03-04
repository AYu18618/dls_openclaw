package com.ruoyi.system.service.impl;

import java.util.List;
import com.ruoyi.common.utils.DateUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import com.ruoyi.system.mapper.OcUserMapper;
import com.ruoyi.system.domain.OcUser;
import com.ruoyi.system.service.IOcUserService;

/**
 * 前端业务用户Service业务层处理
 * 
 * @author ruoyi
 * @date 2026-03-04
 */
@Service
public class OcUserServiceImpl implements IOcUserService 
{
    @Autowired
    private OcUserMapper ocUserMapper;

    /**
     * 查询前端业务用户
     * 
     * @param id 前端业务用户主键
     * @return 前端业务用户
     */
    @Override
    public OcUser selectOcUserById(String id)
    {
        return ocUserMapper.selectOcUserById(id);
    }

    /**
     * 查询前端业务用户列表
     * 
     * @param ocUser 前端业务用户
     * @return 前端业务用户
     */
    @Override
    public List<OcUser> selectOcUserList(OcUser ocUser)
    {
        return ocUserMapper.selectOcUserList(ocUser);
    }

    /**
     * 新增前端业务用户
     * 
     * @param ocUser 前端业务用户
     * @return 结果
     */
    @Override
    public int insertOcUser(OcUser ocUser)
    {
        ocUser.setCreateTime(DateUtils.getNowDate());
        return ocUserMapper.insertOcUser(ocUser);
    }

    /**
     * 修改前端业务用户
     * 
     * @param ocUser 前端业务用户
     * @return 结果
     */
    @Override
    public int updateOcUser(OcUser ocUser)
    {
        ocUser.setUpdateTime(DateUtils.getNowDate());
        return ocUserMapper.updateOcUser(ocUser);
    }

    /**
     * 批量删除前端业务用户
     * 
     * @param ids 需要删除的前端业务用户主键
     * @return 结果
     */
    @Override
    public int deleteOcUserByIds(String[] ids)
    {
        return ocUserMapper.deleteOcUserByIds(ids);
    }

    /**
     * 删除前端业务用户信息
     * 
     * @param id 前端业务用户主键
     * @return 结果
     */
    @Override
    public int deleteOcUserById(String id)
    {
        return ocUserMapper.deleteOcUserById(id);
    }
}
