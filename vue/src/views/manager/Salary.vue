<template>
  <div>
    <div class="search">
      <el-date-picker
          v-model="searchForm.payDate"
          type="month"
          placeholder="选择薪资月份"
          value-format="yyyy-MM"
          style="width: 200px">
      </el-date-picker>
      <el-button type="info" plain style="margin-left: 10px" @click="load(1)">查询</el-button>
      <el-button type="warning" plain style="margin-left: 10px" @click="reset">重置</el-button>
    </div>

    <div class="operation" v-if="user.role === 'ADMIN'">
      <el-button type="primary" plain @click="handleAdd">新增</el-button>
      <el-button type="danger" plain @click="delBatch">批量删除</el-button>
    </div>

    <div class="table">
      <el-table :data="tableData" stripe  @selection-change="handleSelectionChange">
        <el-table-column type="selection" width="55" align="center"></el-table-column>
        <el-table-column prop="id" label="序号" width="80" align="center" sortable></el-table-column>
        <el-table-column prop="employeeName" label="员工名称" show-overflow-tooltip></el-table-column>
        <el-table-column prop="departmentName" label="部门名称" show-overflow-tooltip></el-table-column>
        <el-table-column prop="baseSalary" label="基础薪资" show-overflow-tooltip></el-table-column>
        <el-table-column prop="bonus" label="奖金" show-overflow-tooltip></el-table-column>
        <el-table-column prop="deduction" label="扣除金额" show-overflow-tooltip></el-table-column>
        <el-table-column prop="netSalary" label="净工资" show-overflow-tooltip></el-table-column>
        <el-table-column prop="payDate" label="发放时间" show-overflow-tooltip></el-table-column>
        <el-table-column prop="startDate" label="开始时间" show-overflow-tooltip></el-table-column>
        <el-table-column prop="endDate" label="结束时间" show-overflow-tooltip></el-table-column>
        <el-table-column prop="remark" label="备注" show-overflow-tooltip></el-table-column>

        <el-table-column label="操作" width="180" align="center">
          <template v-slot="scope">
            <el-button plain type="primary" @click="handleEdit(scope.row)" size="mini">编辑</el-button>
            <el-button plain type="danger" size="mini" @click=del(scope.row.id)>删除</el-button>
          </template>
        </el-table-column>
      </el-table>

      <div class="pagination">
        <el-pagination
            background
            @current-change="handleCurrentChange"
            :current-page="pageNum"
            :page-sizes="[5, 10, 20]"
            :page-size="pageSize"
            layout="total, prev, pager, next"
            :total="total">
        </el-pagination>
      </div>
    </div>


    <el-dialog title="薪资信息" :visible.sync="fromVisible" width="40%" :close-on-click-modal="false" destroy-on-close>
      <el-form label-width="100px" style="padding-right: 50px" :model="form" :rules="rules" ref="formRef">
        <el-form-item prop="employeeId" label="员工" >
          <el-select v-model="form.employeeId" placeholder="请选择员工 " :disabled="form.id != null" style="width: 100%">
            <el-option
                v-for="item in employeeData"
                :key="item.id"
                :label="item.name"
                :value="item.id">
            </el-option>
          </el-select>
        </el-form-item>

        <el-form-item prop="baseSalary" label="基础薪资">
          <el-input v-model="form.baseSalary" placeholder="请输入基础薪资" @input="calculateNetSalary"></el-input>
        </el-form-item>
        <el-form-item prop="bonus" label="奖金">
          <el-input v-model="form.bonus" placeholder="请输入奖金" @input="calculateNetSalary"></el-input>
        </el-form-item>
        <el-form-item prop="deduction" label="扣除金额">
          <el-input v-model="form.deduction" placeholder="请输入扣除金额" @input="calculateNetSalary"></el-input>
        </el-form-item>
        <el-form-item prop="netSalary" label="净工资">
          <el-input v-model="form.netSalary" placeholder="净工资" disabled></el-input>
        </el-form-item>
        <el-form-item prop="payDate" label="发放时间">
          <el-date-picker
              v-model="form.payDate"
              type="date"
              placeholder="选择发放时间"
              value-format="yyyy-MM-dd">
          </el-date-picker>
        </el-form-item>
        <el-form-item prop="startDate" label="开始时间">
          <el-date-picker
              v-model="form.startDate"
              type="date"
              placeholder="选择开始时间"
              value-format="yyyy-MM-dd">
          </el-date-picker>
        </el-form-item>
        <el-form-item prop="endDate" label="结束时间">
          <el-date-picker
              v-model="form.endDate"
              type="date"
              placeholder="选择结束时间"
              value-format="yyyy-MM-dd">
          </el-date-picker>
        </el-form-item>
        <el-form-item prop="remark" label="备注">
          <el-input v-model="form.remark" placeholder="请输入备注"></el-input>
        </el-form-item>
      </el-form>
      <div slot="footer" class="dialog-footer">
        <el-button @click="fromVisible = false">取消</el-button>
        <el-button type="primary" @click="save">确定</el-button>
      </div>
    </el-dialog>


  </div>
</template>

<script>
export default {
  name: "Notice",
  data() {
    return {
      tableData: [],  // 所有的数据
      pageNum: 1,   // 当前的页码
      pageSize: 10,  // 每页显示的个数
      total: 0,
      title: null,
      fromVisible: false,

      user: JSON.parse(localStorage.getItem('xm-user') || '{}'),

      ids: [],
      employeeData: [],
      searchForm: {
        employeeName: '',
        departmentName: '',
        payDate: ''
      },

      form: {
        id: null,
        employeeId: null,
        departmentId: null,
        baseSalary: '',
        bonus: '',
        deduction: '',
        netSalary: '',
        payDate: '',
        startDate: '',
        endDate: '',
        remark: ''
      },
      rules: {
        employeeId: [{ required: true, message: '请选择员工', trigger: 'change' }],

        baseSalary: [{ required: true, message: '请输入基础薪资', trigger: 'blur' }],
        bonus: [{ required: false, message: '请输入奖金', trigger: 'blur' }],
        deduction: [{ required: false, message: '请输入扣除金额', trigger: 'blur' }],
        netSalary: [{ required: true, message: '请输入净工资', trigger: 'blur' }],
        payDate: [{ required: true, message: '请选择发放时间', trigger: 'change' }],
        startDate: [{ required: true, message: '请选择开始时间', trigger: 'change' }],
        endDate: [{ required: true, message: '请选择结束时间', trigger: 'change' }],
        remark: [{ required: false, message: '请输入备注', trigger: 'blur' }]
      }
    }
  },
  created() {
    this.load(1)
    this.loadEmployeeData()

  },
  methods: {
    handleAdd() {   // 新增数据
      this.form = {}  // 新增数据的时候清空数据
      this.fromVisible = true   // 打开弹窗
    },
    handleEdit(row) {   // 编辑数据
      this.form = JSON.parse(JSON.stringify(row))  // 给form对象赋值  注意要深拷贝数据
      this.fromVisible = true   // 打开弹窗
    },
    save() {   // 保存按钮触发的逻辑  它会触发新增或者更新

      this.$refs.formRef.validate((valid) => {
        if (valid) {
          this.$request({
            url: this.form.id ? '/salary/update' : '/salary/add',
            method: this.form.id ? 'PUT' : 'POST',
            data: this.form
          }).then(res => {
            if (res.code === '200') {  // 表示成功保存
              this.$message.success('保存成功')
              this.load(1)
              this.fromVisible = false
            } else {
              this.$message.error(res.msg)  // 弹出错误的信息
            }
          })
        }
      })
    },
    del(id) {   // 单个删除
      this.$confirm('您确定删除吗？', '确认删除', {type: "warning"}).then(response => {
        this.$request.delete('/salary/delete/' + id).then(res => {
          if (res.code === '200') {   // 表示操作成功
            this.$message.success('操作成功')
            this.load(1)
          } else {
            this.$message.error(res.msg)  // 弹出错误的信息
          }
        })
      }).catch(() => {
      })
    },
    handleSelectionChange(rows) {   // 当前选中的所有的行数据
      this.ids = rows.map(v => v.id)   //  [1,2]
    },
    delBatch() {   // 批量删除
      if (!this.ids.length) {
        this.$message.warning('请选择数据')
        return
      }
      this.$confirm('您确定批量删除这些数据吗？', '确认删除', {type: "warning"}).then(response => {
        this.$request.delete('/salary/delete/batch', {data: this.ids}).then(res => {
          if (res.code === '200') {   // 表示操作成功
            this.$message.success('操作成功')
            this.load(1)
          } else {
            this.$message.error(res.msg)  // 弹出错误的信息
          }
        })
      }).catch(() => {
      })
    },
    load(pageNum) {  // 分页查询
      if (pageNum) this.pageNum = pageNum
      this.$request.get('/salary/selectPage', {
        params: {
          pageNum: this.pageNum,
          pageSize: this.pageSize,
          payDate: this.searchForm.payDate

        }
      }).then(res => {

        this.tableData = res.data?.records
        console.log(this.tableData)
        this.total = res.data?.total
      })
    },
    reset() {
      this.searchForm.payDate = ''
      this.load(1)
    },
    handleCurrentChange(pageNum) {
      this.load(pageNum)
    },
    // 加载员工数据
    loadEmployeeData() {

      this.$request.get('/employee/selectAll').then(res => {
        if (res.code === '200') {
          this.employeeData = res.data
          console.log(this.employeeData)
        } else {
          this.$message.error('获取员工列表失败')
        }
      }).catch(() => {
        this.$message.error('请求失败')
      })
    },
    calculateNetSalary() {
      // 将输入转换为数字，处理空值
      const baseSalary = parseFloat(this.form.baseSalary) || 0
      const bonus = parseFloat(this.form.bonus) || 0
      const deduction = parseFloat(this.form.deduction) || 0
      // 计算净工资
      const netSalary = baseSalary + bonus - deduction
      // 格式化为两位小数字符串
      this.form.netSalary = isNaN(netSalary) ? '' : netSalary.toFixed(2)
    }

  }
}
</script>

<style scoped>

</style>
