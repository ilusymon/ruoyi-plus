package com.ruoyi.quartz.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.baomidou.mybatisplus.core.toolkit.Wrappers;
import com.ruoyi.common.utils.mybatis.MpQueryUtils;
import com.ruoyi.quartz.domain.SysJob;

/**
 * 调度任务信息 数据层
 *
 * @author ruoyi
 */
public interface SysJobMapper extends BaseMapper<SysJob>
{
    /**
     * 通过调度ID查询调度任务信息
     *
     * @param jobId 调度ID
     * @return 角色对象信息
     */
    default SysJob selectJobById(Long jobId)
    {
        return selectById(jobId);
    }

    /**
     * 修改调度任务信息
     *
     * @param job 调度任务信息
     * @return 结果
     */
    default int updateJob(SysJob job)
    {
        MpQueryUtils.fillUpdateTime(job);
        return updateById(job);
    }
}
