package com.ruoyi.system.mapper;

import java.util.Date;
import java.util.List;
import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.baomidou.mybatisplus.core.toolkit.Wrappers;
import com.ruoyi.common.core.domain.entity.SysUser;
import com.ruoyi.common.utils.mybatis.MpQueryUtils;

/**
 * 用户表 数据层
 *
 * @author ruoyi
 */
public interface SysUserMapper extends BaseMapper<SysUser>
{
    String DEL_FLAG_NORMAL = "0";

    String DEL_FLAG_DELETE = "2";

    /**
     * 根据条件分页查询用户列表
     *
     * @param sysUser 用户信息
     * @return 用户信息集合信息
     */
    List<SysUser> selectUserList(SysUser sysUser);

    /**
     * 根据条件分页查询已配用户角色列表
     *
     * @param user 用户信息
     * @return 用户信息集合信息
     */
    List<SysUser> selectAllocatedList(SysUser user);

    /**
     * 根据条件分页查询未分配用户角色列表
     *
     * @param user 用户信息
     * @return 用户信息集合信息
     */
    List<SysUser> selectUnallocatedList(SysUser user);

    /**
     * 通过用户名查询用户
     *
     * @param userName 用户名
     * @return 用户对象信息
     */
    SysUser selectUserByUserName(String userName);

    /**
     * 通过用户ID查询用户
     *
     * @param userId 用户ID
     * @return 用户对象信息
     */
    SysUser selectUserById(Long userId);

    /**
     * 新增用户信息
     *
     * @param user 用户信息
     * @return 结果
     */
    default int insertUser(SysUser user)
    {
        MpQueryUtils.fillCreateTime(user);
        return insert(user);
    }

    /**
     * 修改用户信息
     *
     * @param user 用户信息
     * @return 结果
     */
    default int updateUser(SysUser user)
    {
        MpQueryUtils.fillUpdateTime(user);
        return updateById(user);
    }

    /**
     * 重置用户密码
     *
     * @param userId 用户ID
     * @param password 密码
     * @return 结果
     */
    default int resetUserPwd(Long userId, String password)
    {
        return update(null, Wrappers.<SysUser>lambdaUpdate()
                .set(SysUser::getPwdUpdateDate, new Date())
                .set(SysUser::getPassword, password)
                .set(SysUser::getUpdateTime, new Date())
                .eq(SysUser::getUserId, userId));
    }
}
