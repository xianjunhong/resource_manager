<template>
  <div>
    <div class="search">
      <el-input v-model="searchForm.name" placeholder="请输入请假原因查询" style="width: 200px"></el-input>
      <el-button plain style="margin-left: 10px" type="info" @click="load(1)">查询</el-button>
      <el-button plain style="margin-left: 10px" type="warning" @click="reset">重置</el-button>
    </div>


    <div class="table">
      <el-table :data="tableData" stripe @selection-change="handleSelectionChange">
        <el-table-column align="center" type="selection" width="55"></el-table-column>
        <el-table-column align="center" label="序号" prop="id" sortable width="80"></el-table-column>
        <el-table-column label="员工名称" prop="employeeName" show-overflow-tooltip></el-table-column>
        <el-table-column label="所属部门" prop="departmentName" show-overflow-tooltip></el-table-column>
        <el-table-column label="请假原因" prop="reason" show-overflow-tooltip></el-table-column>
        <el-table-column label="开始时间" prop="startDate" show-overflow-tooltip></el-table-column>
        <el-table-column label="结束时间" prop="endDate" show-overflow-tooltip></el-table-column>
        <!--        <el-table-column prop="process" label="当前进度" show-overflow-tooltip></el-table-column>-->
        <el-table-column label="审批状态" prop="status" show-overflow-tooltip></el-table-column>
        <el-table-column label="审批说明" prop="note" show-overflow-tooltip></el-table-column>

        <el-table-column align="center" label="操作" width="180">
          <template v-slot="scope">
            <el-button plain size="mini" type="primary" @click="handleEdit(scope.row)">审批</el-button>

          </template>
        </el-table-column>
      </el-table>

      <div class="pagination">
        <el-pagination
            :current-page="pageNum"
            :page-size="pageSize"
            :page-sizes="[5, 10, 20]"
            :total="total"
            background
            layout="total, prev, pager, next"
            @current-change="handleCurrentChange">
        </el-pagination>
      </div>
    </div>


    <el-dialog :close-on-click-modal="false" :visible.sync="fromVisible" destroy-on-close title="审批信息" width="40%">
      <el-form ref="formRef" :model="form" :rules="rules" label-width="100px" style="padding-right: 50px">


        <el-form-item label="请假原因" prop="reason">
          <el-input v-model="form.reason" disabled placeholder="请输入请假原因"></el-input>
        </el-form-item>

        <el-form-item label="开始时间" prop="startDate">
          <el-date-picker
              v-model="form.startDate"
              disabled
              placeholder="选择开始时间"
              style="width: 100%"
              type="date"
              value-format="yyyy-MM-dd">
          </el-date-picker>
        </el-form-item>
        <el-form-item label="结束时间" prop="endDate">
          <el-date-picker
              v-model="form.endDate"
              disabled
              placeholder="选择结束时间"
              style="width: 100%"
              type="date"
              value-format="yyyy-MM-dd">
          </el-date-picker>
        </el-form-item>
        <el-form-item label="审批说明" prop="note">
          <el-input v-model="form.note" placeholder="请输入审批说明" type="textarea"></el-input>
        </el-form-item>

      </el-form>
      <div slot="footer" class="dialog-footer">
        <el-button @click="fromVisible = false">取消</el-button>
        <el-button type="success" @click="approveApply">申请通过</el-button>
        <el-button type="danger" @click="rejectApply">拒绝通过</el-button>
      </div>
    </el-dialog>


  </div>
</template>

<script>
export default {
  name: "HolidayRecord",
  data() {
    return {
      tableData: [],  // 所有的数据
      pageNum: 1,   // 当前的页码
      pageSize: 10,  // 每页显示的个数
      total: 0,

      fromVisible: false,

      user: JSON.parse(localStorage.getItem('xm-user') || '{}'),

      ids: [],
      departmentData: [],
      searchForm: {
        employeeName: '',
        departmentName: '',
        name: ''
      },

      form: {},
      rules: {
        reason: [{required: true, message: '请输入请假原因', trigger: 'blur'}],
        startDate: [{required: true, message: '请选择开始时间', trigger: 'change'}],
        endDate: [{required: true, message: '请选择结束时间', trigger: 'change'}],

      }
    }
  },
  created() {
    this.load(1)
    this.loadDepartmentData()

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
            url: this.form.id ? '/holiday/update' : '/holiday/add',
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
        this.$request.delete('/holiday/delete/' + id).then(res => {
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
        this.$request.delete('/holiday/delete/batch', {data: this.ids}).then(res => {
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
      this.$request.get('/holiday/selectPageWithApply', {
        params: {
          pageNum: this.pageNum,
          pageSize: this.pageSize,
          name: this.searchForm.name

        }
      }).then(res => {

        this.tableData = res.data?.records
        console.log(this.tableData)
        this.total = res.data?.total
      })
    },
    reset() {
      this.searchForm.name = ''
      this.load(1)
    },
    handleCurrentChange(pageNum) {
      this.load(pageNum)
    },
    // 加载部门数据
    loadDepartmentData() {

      this.$request.get('/department/selectAll').then(res => {
        if (res.code === '200') {
          this.departmentData = res.data
          console.log(this.departmentData)
        } else {
          this.$message.error('获取部门列表失败')
        }
      }).catch(() => {
        this.$message.error('请求失败')
      })
    },
    //拒绝请求
    rejectApply() {
      console.log('拒绝')
      this.$request({
        url: '/holiday/rejectApply',
        method: 'PUT',
        data: this.form,
      }).then(res => {
        if (res.code === '200') {
          this.$message.success('已提交')
          this.load(1)
          this.fromVisible = false
        } else {
          this.$message.error(res.msg || '拒绝失败')
        }
      })
    },
    //  同意请求
    approveApply() {
      console.log(123)
      this.$request({
        url: '/holiday/approveApply',
        method: 'PUT',
        data: this.form,
      }).then(res => {
        if (res.code === '200') {
          this.$message.success('已提交')
          this.load(1)
          this.fromVisible = false
        } else {
          this.$message.error(res.msg || '拒绝失败')
        }
      })
    }

  }
}
</script>

<style scoped>

</style>
