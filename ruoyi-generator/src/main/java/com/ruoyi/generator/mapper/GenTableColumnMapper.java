package com.ruoyi.generator.mapper;

import java.util.List;
import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.baomidou.mybatisplus.core.toolkit.Wrappers;
import com.ruoyi.common.utils.mybatis.MpQueryUtils;
import com.ruoyi.generator.domain.GenTableColumn;
import org.apache.ibatis.annotations.Select;

/**
 * 业务字段 数据层
 *
 * @author ruoyi
 */
public interface GenTableColumnMapper extends BaseMapper<GenTableColumn>
{
    /**
     * 根据表名称查询列信息
     *
     * @param tableName 表名称
     * @return 列信息
     */
    @Select({
            "<script>",
            "select column_name, (case when (is_nullable = 'no' &amp;&amp; column_key != 'PRI')",
            "then '1' else '0' end) as is_required,",
            "(case when column_key = 'PRI' then '1' else '0' end) as is_pk,",
            "ordinal_position as sort, column_comment,",
            "(case when extra = 'auto_increment' then '1' else '0' end) as is_increment, column_type",
            "from information_schema.columns",
            "where table_schema = (select database()) and table_name = (#{tableName})",
            "order by ordinal_position",
            "</script>"
    })
    List<GenTableColumn> selectDbTableColumnsByName(String tableName);

    /**
     * 新增业务字段
     *
     * @param genTableColumn 业务字段信息
     * @return 结果
     */
    default int insertGenTableColumn(GenTableColumn genTableColumn)
    {
        MpQueryUtils.fillCreateTime(genTableColumn);
        return insert(genTableColumn);
    }

    /**
     * 修改业务字段
     *
     * @param genTableColumn 业务字段信息
     * @return 结果
     */
    default int updateGenTableColumn(GenTableColumn genTableColumn)
    {
        MpQueryUtils.fillUpdateTime(genTableColumn);
        return updateById(genTableColumn);
    }

    /**
     * 批量删除业务字段
     *
     * @param ids 需要删除的数据ID
     * @return 结果
     */
    default int deleteGenTableColumnByIds(Long[] ids)
    {
        return delete(Wrappers.<GenTableColumn>lambdaQuery().in(GenTableColumn::getTableId, List.of(ids)));
    }
}
