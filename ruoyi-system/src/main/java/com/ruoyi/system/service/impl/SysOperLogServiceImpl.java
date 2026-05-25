package com.ruoyi.system.service.impl;

import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.core.toolkit.Wrappers;
import com.ruoyi.common.utils.DateUtils;
import com.ruoyi.common.utils.mybatis.MpQueryUtils;
import com.ruoyi.system.domain.SysOperLog;
import com.ruoyi.system.mapper.SysOperLogMapper;
import com.ruoyi.system.service.ISysOperLogService;

/**
 * 操作日志 服务层处理
 * 
 * @author ruoyi
 */
@Service
public class SysOperLogServiceImpl implements ISysOperLogService
{
    @Autowired
    private SysOperLogMapper operLogMapper;

    /**
     * 新增操作日志
     * 
     * @param operLog 操作日志对象
     */
    @Override
    public void insertOperlog(SysOperLog operLog)
    {
        operLog.setOperTime(DateUtils.getNowDate());
        operLogMapper.insert(operLog);
    }

    /**
     * 查询系统操作日志集合
     * 
     * @param operLog 操作日志对象
     * @return 操作日志集合
     */
    @Override
    public List<SysOperLog> selectOperLogList(SysOperLog operLog)
    {
        LambdaQueryWrapper<SysOperLog> wrapper = Wrappers.<SysOperLog>lambdaQuery()
                .like(MpQueryUtils.hasText(operLog.getOperIp()), SysOperLog::getOperIp, operLog.getOperIp())
                .like(MpQueryUtils.hasText(operLog.getTitle()), SysOperLog::getTitle, operLog.getTitle())
                .eq(operLog.getBusinessType() != null, SysOperLog::getBusinessType, operLog.getBusinessType())
                .in(operLog.getBusinessTypes() != null && operLog.getBusinessTypes().length > 0,
                        SysOperLog::getBusinessType, List.of(operLog.getBusinessTypes()))
                .eq(operLog.getStatus() != null, SysOperLog::getStatus, operLog.getStatus())
                .like(MpQueryUtils.hasText(operLog.getOperName()), SysOperLog::getOperName, operLog.getOperName())
                .orderByDesc(SysOperLog::getOperId);
        String beginTime = MpQueryUtils.paramText(operLog, "beginTime");
        String endTime = MpQueryUtils.paramText(operLog, "endTime");
        wrapper.ge(MpQueryUtils.hasText(beginTime), SysOperLog::getOperTime, beginTime);
        wrapper.le(MpQueryUtils.hasText(endTime), SysOperLog::getOperTime, endTime);
        return operLogMapper.selectList(wrapper);
    }

    /**
     * 批量删除系统操作日志
     * 
     * @param operIds 需要删除的操作日志ID
     * @return 结果
     */
    @Override
    public int deleteOperLogByIds(Long[] operIds)
    {
        if (operIds == null || operIds.length == 0)
        {
            return 0;
        }
        return operLogMapper.delete(Wrappers.<SysOperLog>lambdaQuery()
                .in(SysOperLog::getOperId, List.of(operIds)));
    }

    /**
     * 查询操作日志详细
     * 
     * @param operId 操作ID
     * @return 操作日志对象
     */
    @Override
    public SysOperLog selectOperLogById(Long operId)
    {
        return operLogMapper.selectById(operId);
    }

    /**
     * 清空操作日志
     */
    @Override
    public void cleanOperLog()
    {
        operLogMapper.delete(Wrappers.<SysOperLog>lambdaQuery());
    }
}
