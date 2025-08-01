package com.example.controller;

import com.baomidou.mybatisplus.core.metadata.IPage;
import com.example.common.Result;
import com.example.common.enums.LevelEnum;
import com.example.common.enums.RoleEnum;
import com.example.entity.Account;
import com.example.entity.Employee;
import com.example.entity.Financial;
import com.example.service.impl.EmployeeServiceImpl;
import com.example.service.FinancialService;
import com.example.utils.TokenUtils;
import com.github.pagehelper.PageInfo;
import org.springframework.web.bind.annotation.*;

import javax.annotation.Resource;
import java.util.List;
import java.util.Map;

/**
 * 财务支出控制器
 */
@RestController
@RequestMapping("/financial")
public class FinancialController {

    @Resource
    private FinancialService financialService;
    @Resource
    private EmployeeServiceImpl employeeServiceImpl;

    /**
     * 新增支出
     */
    @PostMapping("/add")
    public Result add(@RequestBody Financial financial) {
        financialService.save(financial);
        return Result.success();
    }

    /**
     * 删除
     */
    @DeleteMapping("/delete/{id}")
    public Result deleteById(@PathVariable Integer id) {
        financialService.removeById(id);
        return Result.success();
    }

    /**
     * 批量删除
     */
    @DeleteMapping("/delete/batch")
    public Result deleteBatch(@RequestBody List<Integer> ids) {
        financialService.removeBatchByIds(ids);
        return Result.success();
    }

    /**
     * 修改
     */
    @PutMapping("/update")
    public Result updateById(@RequestBody Financial financial) {
        financialService.updateById(financial);
        return Result.success();
    }

    /**
     * 根据ID查询
     */
    @GetMapping("/selectById/{id}")
    public Result selectById(@PathVariable Integer id) {
        Financial financial = financialService.getById(id);
        return Result.success(financial);
    }

    /**
     * 查询所有
     */
    @GetMapping("/selectAll")
    public Result selectAll(Financial financial) {
        List<Financial> list = financialService.list();
        return Result.success(list);
    }

    /**
     * 分页查询
     */
    @GetMapping("/selectPage")
    public Result selectPage(Financial financial,
                             @RequestParam(defaultValue = "1") Integer pageNum,
                             @RequestParam(defaultValue = "10") Integer pageSize) {
        Account currentUser = TokenUtils.getCurrentUser();
        if (RoleEnum.USER.name().equals(currentUser.getRole())){
            Employee employee = employeeServiceImpl.getById(currentUser.getId());
            if(LevelEnum.HEADER.level.equals(employee.getLevel())) {
                financial.setDepartmentId(employee.getDepartmentId());
            }
        }
        IPage<Financial> page = financialService.selectPage(financial, pageNum, pageSize);
        return Result.success(page);
    }

    /**
     * 统计每个部门的支出情况
     */
    @GetMapping("/departmentStats")
    public Result selectDepartmentStats() {
        List<Map<String, Object>> stats = financialService.selectDepartmentStats();
        return Result.success(stats);
    }
}