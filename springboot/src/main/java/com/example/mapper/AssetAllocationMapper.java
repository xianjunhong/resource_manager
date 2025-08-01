package com.example.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.example.entity.AssetAllocation;
import com.example.vo.AssetAllocationVo;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;
import org.apache.ibatis.annotations.Select;

import java.util.List;
import java.util.Map;

/**
 * <p>
 * 资产信息 Mapper 接口
 * </p>
 *
 * @author Frank
 * @since 2025-07-31
 */
@Mapper
public interface AssetAllocationMapper extends BaseMapper<AssetAllocation> {

    /**
     * 自定义 SQL：按部门 ID 查询资产申请（JOIN employee 和 department），支持可选 status 过滤
     *
     * @param page         分页对象
     * @param departmentId 部门 ID
     * @param status       可选：审批状态（null 时忽略）
     * @return 分页结果
     */

    Page<AssetAllocationVo> selectAssetAllocationVo(Page<AssetAllocationVo> page,       //为了分页
                                                    @Param("departmentId") Integer departmentId,
                                                    @Param("employeeId") Integer employeeId,
                                                    @Param("status") String status);


    @Select("SELECT ac.name AS name ,SUM(aa.num) AS value FROM asset_allocation aa join asset_catalog ac on ac.id = aa.asset_id GROUP BY ac.name")
    List<Map<String, Object>> selectWordCloudStats();
}
