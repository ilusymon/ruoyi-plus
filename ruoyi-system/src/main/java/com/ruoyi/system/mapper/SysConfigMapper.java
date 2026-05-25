package com.ruoyi.system.mapper;

import java.util.List;
import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.baomidou.mybatisplus.core.toolkit.Wrappers;
import com.ruoyi.common.utils.mybatis.MpQueryUtils;
import com.ruoyi.system.domain.SysConfig;

/**
 * 参数配置 数据层
 *
 * @author ruoyi
 */
public interface SysConfigMapper extends BaseMapper<SysConfig>
{
    /**
     * 查询参数配置信息
     *
     * @param config 参数配置信息
     * @return 参数配置信息
     */
    default SysConfig selectConfig(SysConfig config)
    {
        return selectOne(Wrappers.<SysConfig>lambdaQuery()
                .eq(config.getConfigId() != null, SysConfig::getConfigId, config.getConfigId())
                .eq(MpQueryUtils.hasText(config.getConfigKey()), SysConfig::getConfigKey, config.getConfigKey()));
    }

    /**
     * 查询参数配置列表
     *
     * @param config 参数配置信息
     * @return 参数配置集合
     */
    default List<SysConfig> selectConfigList(SysConfig config)
    {
        LambdaQueryWrapper<SysConfig> wrapper = Wrappers.<SysConfig>lambdaQuery()
                .like(MpQueryUtils.hasText(config.getConfigName()), SysConfig::getConfigName, config.getConfigName())
                .eq(MpQueryUtils.hasText(config.getConfigType()), SysConfig::getConfigType, config.getConfigType())
                .like(MpQueryUtils.hasText(config.getConfigKey()), SysConfig::getConfigKey, config.getConfigKey());
        String beginTime = MpQueryUtils.paramText(config, "beginTime");
        String endTime = MpQueryUtils.paramText(config, "endTime");
        wrapper.apply(MpQueryUtils.hasText(beginTime),
                "date_format(create_time,'%Y%m%d') >= date_format({0},'%Y%m%d')", beginTime);
        wrapper.apply(MpQueryUtils.hasText(endTime),
                "date_format(create_time,'%Y%m%d') <= date_format({0},'%Y%m%d')", endTime);
        return selectList(wrapper);
    }
}
