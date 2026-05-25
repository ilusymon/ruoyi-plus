package com.ruoyi.system.service.impl;

import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.core.toolkit.Wrappers;
import com.ruoyi.common.utils.DateUtils;
import com.ruoyi.common.utils.mybatis.MpQueryUtils;
import com.ruoyi.system.domain.SysLogininfor;
import com.ruoyi.system.mapper.SysLogininforMapper;
import com.ruoyi.system.service.ISysLogininforService;

/**
 * 系统访问日志情况信息 服务层处理
 * 
 * @author ruoyi
 */
@Service
public class SysLogininforServiceImpl implements ISysLogininforService
{

    @Autowired
    private SysLogininforMapper logininforMapper;

    /**
     * 新增系统登录日志
     * 
     * @param logininfor 访问日志对象
     */
    @Override
    public void insertLogininfor(SysLogininfor logininfor)
    {
        logininfor.setLoginTime(DateUtils.getNowDate());
        logininforMapper.insert(logininfor);
    }

    /**
     * 查询系统登录日志集合
     * 
     * @param logininfor 访问日志对象
     * @return 登录记录集合
     */
    @Override
    public List<SysLogininfor> selectLogininforList(SysLogininfor logininfor)
    {
        LambdaQueryWrapper<SysLogininfor> wrapper = Wrappers.<SysLogininfor>lambdaQuery()
                .like(MpQueryUtils.hasText(logininfor.getIpaddr()), SysLogininfor::getIpaddr, logininfor.getIpaddr())
                .eq(MpQueryUtils.hasText(logininfor.getStatus()), SysLogininfor::getStatus, logininfor.getStatus())
                .like(MpQueryUtils.hasText(logininfor.getUserName()),
                        SysLogininfor::getUserName, logininfor.getUserName())
                .orderByDesc(SysLogininfor::getInfoId);
        String beginTime = MpQueryUtils.paramText(logininfor, "beginTime");
        String endTime = MpQueryUtils.paramText(logininfor, "endTime");
        wrapper.ge(MpQueryUtils.hasText(beginTime), SysLogininfor::getLoginTime, beginTime);
        wrapper.le(MpQueryUtils.hasText(endTime), SysLogininfor::getLoginTime, endTime);
        return logininforMapper.selectList(wrapper);
    }

    /**
     * 批量删除系统登录日志
     * 
     * @param infoIds 需要删除的登录日志ID
     * @return 结果
     */
    @Override
    public int deleteLogininforByIds(Long[] infoIds)
    {
        if (infoIds == null || infoIds.length == 0)
        {
            return 0;
        }
        return logininforMapper.delete(Wrappers.<SysLogininfor>lambdaQuery()
                .in(SysLogininfor::getInfoId, List.of(infoIds)));
    }

    /**
     * 清空系统登录日志
     */
    @Override
    public void cleanLogininfor()
    {
        logininforMapper.delete(Wrappers.<SysLogininfor>lambdaQuery());
    }
}
