package com.example.mapper;

import com.example.entity.Notice;
import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import org.apache.ibatis.annotations.Mapper;

/**
 * <p>
 * 公告信息表 Mapper 接口
 * </p>
 *
 * @author Frank
 * @since 2025-07-30
 */
@Mapper
public interface NoticeMapper extends BaseMapper<Notice> {

}
