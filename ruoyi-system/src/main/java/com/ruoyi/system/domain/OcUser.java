package com.ruoyi.system.domain;

import java.math.BigDecimal;
import java.util.Date;
import com.fasterxml.jackson.annotation.JsonFormat;
import org.apache.commons.lang3.builder.ToStringBuilder;
import org.apache.commons.lang3.builder.ToStringStyle;
import com.ruoyi.common.annotation.Excel;
import com.ruoyi.common.core.domain.BaseEntity;

/**
 * 前端业务用户对象 oc_user
 * 
 * @author ruoyi
 * @date 2026-03-04
 */
public class OcUser extends BaseEntity
{
    private static final long serialVersionUID = 1L;

    /** 用户ID(UUID) */
    private String id;

    /** 邮箱 */
    @Excel(name = "邮箱")
    private String email;

    /** 密码（加密） */
    @Excel(name = "密码", readConverterExp = "加=密")
    private String password;

    /** 昵称 */
    @Excel(name = "昵称")
    private String name;

    /** 头像URL */
    @Excel(name = "头像URL")
    private String avatar;

    /** 个人简介 */
    @Excel(name = "个人简介")
    private String bio;

    /** 角色(USER/CREATOR/ADMIN) */
    @Excel(name = "角色(USER/CREATOR/ADMIN)")
    private String role;

    /** 会员等级(FREE/MONTHLY/YEARLY/LIFETIME) */
    @Excel(name = "会员等级(FREE/MONTHLY/YEARLY/LIFETIME)")
    private String membershipLevel;

    /** 会员到期时间 */
    @JsonFormat(pattern = "yyyy-MM-dd")
    @Excel(name = "会员到期时间", width = 30, dateFormat = "yyyy-MM-dd")
    private Date membershipExpireAt;

    /** 余额（创作者收益） */
    @Excel(name = "余额", readConverterExp = "创=作者收益")
    private BigDecimal balance;

    /** 总收益 */
    @Excel(name = "总收益")
    private BigDecimal totalEarnings;

    /** 是否认证 */
    @Excel(name = "是否认证")
    private Integer isVerified;

    public void setId(String id) 
    {
        this.id = id;
    }

    public String getId() 
    {
        return id;
    }

    public void setEmail(String email) 
    {
        this.email = email;
    }

    public String getEmail() 
    {
        return email;
    }

    public void setPassword(String password) 
    {
        this.password = password;
    }

    public String getPassword() 
    {
        return password;
    }

    public void setName(String name) 
    {
        this.name = name;
    }

    public String getName() 
    {
        return name;
    }

    public void setAvatar(String avatar) 
    {
        this.avatar = avatar;
    }

    public String getAvatar() 
    {
        return avatar;
    }

    public void setBio(String bio) 
    {
        this.bio = bio;
    }

    public String getBio() 
    {
        return bio;
    }

    public void setRole(String role) 
    {
        this.role = role;
    }

    public String getRole() 
    {
        return role;
    }

    public void setMembershipLevel(String membershipLevel) 
    {
        this.membershipLevel = membershipLevel;
    }

    public String getMembershipLevel() 
    {
        return membershipLevel;
    }

    public void setMembershipExpireAt(Date membershipExpireAt) 
    {
        this.membershipExpireAt = membershipExpireAt;
    }

    public Date getMembershipExpireAt() 
    {
        return membershipExpireAt;
    }

    public void setBalance(BigDecimal balance) 
    {
        this.balance = balance;
    }

    public BigDecimal getBalance() 
    {
        return balance;
    }

    public void setTotalEarnings(BigDecimal totalEarnings) 
    {
        this.totalEarnings = totalEarnings;
    }

    public BigDecimal getTotalEarnings() 
    {
        return totalEarnings;
    }

    public void setIsVerified(Integer isVerified) 
    {
        this.isVerified = isVerified;
    }

    public Integer getIsVerified() 
    {
        return isVerified;
    }

    @Override
    public String toString() {
        return new ToStringBuilder(this,ToStringStyle.MULTI_LINE_STYLE)
            .append("id", getId())
            .append("email", getEmail())
            .append("password", getPassword())
            .append("name", getName())
            .append("avatar", getAvatar())
            .append("bio", getBio())
            .append("role", getRole())
            .append("membershipLevel", getMembershipLevel())
            .append("membershipExpireAt", getMembershipExpireAt())
            .append("balance", getBalance())
            .append("totalEarnings", getTotalEarnings())
            .append("isVerified", getIsVerified())
            .append("createTime", getCreateTime())
            .append("updateTime", getUpdateTime())
            .toString();
    }
}
