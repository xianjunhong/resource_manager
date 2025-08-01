<template>
  <div>
    <div class="search">
      <el-input placeholder="请输入部门查询" style="width: 200px" v-model="searchForm.name"></el-input>
      <el-button type="info" plain style="margin-left: 10px" @click="load(1)">查询</el-button>
      <el-button type="warning" plain style="margin-left: 10px" @click="reset">重置</el-button>
    </div>



    <div class="table">
      <el-table :data="tableData" stripe  @selection-change="handleSelectionChange">
        <el-table-column type="selection" width="55" align="center"></el-table-column>
        <el-table-column prop="id" label="序号" width="80" align="center" sortable></el-table-column>
        <el-table-column label="资产图片">
          <template v-slot="scope">
            <div style="display: flex; align-items: center">
              <el-image style="width: 100px;  border-radius: 5px" v-if="scope.row.image"
                        :src="scope.row.image" :preview-src-list="[scope.row.image]"></el-image>
            </div>
          </template>
        </el-table-column>
        <el-table-column prop="employeeName" label="员工名称" show-overflow-tooltip></el-table-column>
        <el-table-column prop="departmentName" label="所属部门" show-overflow-tooltip></el-table-column>
        <el-table-column prop="assetName" label="资产名称" show-overflow-tooltip></el-table-column>
        <el-table-column prop="applyNum" label="资产数量" show-overflow-tooltip></el-table-column>
        <!--        <el-table-column prop="status" label="资产状态" show-overflow-tooltip></el-table-column>-->


        <el-table-column prop="status"  label="审批状态" ><template v-slot="scope">
          <span style="color: green;font-weight: bold">{{ scope.row.applyStatus }}</span>
        </template></el-table-column>
        <el-table-column prop="note" label="申请说明" show-overflow-tooltip></el-table-column>

        <el-table-column label="操作" width="180" align="center">
          <template v-slot="scope">
            <el-button plain type="primary" @click="handleEdit(scope.row)" size="mini">审批</el-button>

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


    <el-dialog title="审批信息" :visible.sync="fromVisible" width="40%" :close-on-click-modal="false" destroy-on-close>
      <el-form label-width="100px" style="padding-right: 50px" :model="form" :rules="rules" ref="formRef">


        <el-form-item prop="assetName" label="资产名称">
          <el-input v-model="form.name"  disabled></el-input>
        </el-form-item>
        <el-form-item prop="applyNum" label="资产数量">
          <el-input v-model="form.num"  disabled></el-input>
        </el-form-item>
        <el-form-item prop="note" label="申请说明">
          <el-input type="textarea" v-model="form.note" placeholder="请输入审批说明"></el-input>

        </el-form-item>



      </el-form>
      <div slot="footer" class="dialog-footer"  >
        <el-button @click="fromVisible = false">取消</el-button>
        <el-button type="success" @click="approveApply">通过</el-button>
        <el-button type="danger" @click="rejectApply">拒绝</el-button>
      </div>
    </el-dialog>


  </div>
</template>

<script>
export default {
  name: "AssetRecord",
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

      form: {

      },
      rules: {
        name: [{ required: true, message: '请输入请假原因', trigger: 'blur' }],
        startDate: [{ required: true, message: '请选择开始时间', trigger: 'blur' }],
        endDate: [{ required: true, message: '请选择结束时间', trigger: 'blur' }],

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
            url: this.form.id ? '/asset_allocation/update' : '/asset_allocation/add',
            method: this.form.id ? 'PUT' : 'POST',
            data: this.form
          }).then(res => {
            if (res.code === '200') {  // 表示成功保存
              this.$message.success('申请成功')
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
        this.$request.delete('/asset_allocation/delete/' + id).then(res => {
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
        this.$request.delete('/asset_allocation/delete/batch', {data: this.ids}).then(res => {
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
      this.$request.get('/asset_allocation/selectPageWithApply', {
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
    //拒绝请求
    rejectApply(){
      console.log('拒绝')
      this.$request({
        url: '/asset_allocation/rejectApply',
        method: 'PUT',
        data:this.form,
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
    approveApply(){
      console.log(123)
      this.$request({
        url: '/asset_allocation/approveApply',
        method: 'PUT',
        data:this.form,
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
