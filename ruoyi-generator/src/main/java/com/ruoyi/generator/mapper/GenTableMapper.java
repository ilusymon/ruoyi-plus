package com.ruoyi.generator.mapper;

import java.util.List;
import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.ruoyi.generator.domain.GenTable;
import org.apache.ibatis.annotations.Param;
import org.apache.ibatis.annotations.Select;
import org.apache.ibatis.annotations.Update;

/**
 * 业务 数据层
 *
 * @author ruoyi
 */
public interface GenTableMapper extends BaseMapper<GenTable>
{
    /**
     * 查询据库列表
     *
     * @param genTable 业务信息
     * @return 数据库表集合
     */
    @Select({
            "<script>",
            "select table_name, table_comment, create_time, update_time from information_schema.tables",
            "where table_schema = (select database())",
            "AND table_name NOT LIKE 'qrtz\\_%' AND table_name NOT LIKE 'gen\\_%'",
            "AND table_name NOT IN (select table_name from gen_table)",
            "<if test=\"tableName != null and tableName != ''\">",
            "AND lower(table_name) like lower(concat('%', #{tableName}, '%'))",
            "</if>",
            "<if test=\"tableComment != null and tableComment != ''\">",
            "AND lower(table_comment) like lower(concat('%', #{tableComment}, '%'))",
            "</if>",
            "<if test=\"params.beginTime != null and params.beginTime != ''\">",
            "AND date_format(create_time,'%Y%m%d') &gt;= date_format(#{params.beginTime},'%Y%m%d')",
            "</if>",
            "<if test=\"params.endTime != null and params.endTime != ''\">",
            "AND date_format(create_time,'%Y%m%d') &lt;= date_format(#{params.endTime},'%Y%m%d')",
            "</if>",
            "order by create_time desc",
            "</script>"
    })
    List<GenTable> selectDbTableList(GenTable genTable);

    /**
     * 查询据库列表
     *
     * @param tableNames 表名称组
     * @return 数据库表集合
     */
    @Select({
            "<script>",
            "select table_name, table_comment, create_time, update_time from information_schema.tables",
            "where table_name NOT LIKE 'qrtz\\_%' and table_name NOT LIKE 'gen\\_%'",
            "and table_schema = (select database())",
            "and table_name in",
            "<foreach collection=\"array\" item=\"name\" open=\"(\" separator=\",\" close=\")\">",
            "#{name}",
            "</foreach>",
            "</script>"
    })
    List<GenTable> selectDbTableListByNames(String[] tableNames);

    /**
     * 查询所有表信息
     *
     * @return 表信息集合
     */
    List<GenTable> selectGenTableAll();

    /**
     * 查询表ID业务信息
     *
     * @param id 业务ID
     * @return 业务信息
     */
    GenTable selectGenTableById(Long id);

    /**
     * 查询表名称业务信息
     *
     * @param tableName 表名称
     * @return 业务信息
     */
    GenTable selectGenTableByName(String tableName);

    /**
     * 创建表
     *
     * @param sql 表结构
     * @return 结果
     */
    @Update({
            "<script>",
            "${sql}",
            "</script>"
    })
    int createTable(@Param("sql") String sql);
}
