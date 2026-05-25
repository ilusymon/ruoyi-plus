package com.ruoyi.system.domain;

import java.util.Date;
import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.Getter;
import lombok.Setter;
import lombok.ToString;

/**
 * 公告已读记录表 sys_notice_read
 *
 * @author ruoyi
 */
@TableName("sys_notice_read")
@Getter
@Setter
@ToString
public class SysNoticeRead
{
    /** 主键 */
    @TableId(value = "read_id", type = IdType.AUTO)
    private Long readId;

    /** 公告ID */
    private Long noticeId;

    /** 用户ID */
    private Long userId;

    /** 阅读时间 */
    private Date readTime;
}
