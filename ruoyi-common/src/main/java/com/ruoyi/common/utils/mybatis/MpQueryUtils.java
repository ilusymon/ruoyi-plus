package com.ruoyi.common.utils.mybatis;

import com.ruoyi.common.core.domain.BaseEntity;
import com.ruoyi.common.utils.DateUtils;
import com.ruoyi.common.utils.StringUtils;

/**
 * MyBatis-Plus 查询辅助工具。
 *
 * @author laixm
 */
public final class MpQueryUtils
{
    private MpQueryUtils()
    {
    }

    /**
     * 判断字符串是否非空。
     *
     * @param value 字符串
     * @return 是否非空
     */
    public static boolean hasText(String value)
    {
        return StringUtils.isNotEmpty(value);
    }

    /**
     * 读取 BaseEntity 查询参数。
     *
     * @param entity 实体
     * @param key 参数键
     * @return 参数值
     */
    public static String paramText(BaseEntity entity, String key)
    {
        if (entity == null || entity.getParams() == null)
        {
            return null;
        }
        Object value = entity.getParams().get(key);
        return value == null ? null : String.valueOf(value);
    }

    /**
     * 补齐创建时间。
     *
     * @param entity 实体
     */
    public static void fillCreateTime(BaseEntity entity)
    {
        if (entity != null && entity.getCreateTime() == null)
        {
            entity.setCreateTime(DateUtils.getNowDate());
        }
    }

    /**
     * 补齐更新时间。
     *
     * @param entity 实体
     */
    public static void fillUpdateTime(BaseEntity entity)
    {
        if (entity != null)
        {
            entity.setUpdateTime(DateUtils.getNowDate());
        }
    }
}
