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
        <el-table-column label="资产图片">
          <template v-slot="scope">
            <div style="display: flex; align-items: center">
              <el-image v-if="scope.row.image" :preview-src-list="[scope.row.image]"
                        :src="scope.row.image" style="width: 100px;  border-radius: 5px"></el-image>
            </div>
          </template>
        </el-table-column>
        <el-table-column label="员工名称" prop="employeeName" show-overflow-tooltip></el-table-column>
        <el-table-column label="所属部门" prop="departmentName" show-overflow-tooltip></el-table-column>
        <el-table-column label="资产名称" prop="assetName" show-overflow-tooltip></el-table-column>
        <el-table-column label="申请数量" prop="applyNum" show-overflow-tooltip></el-table-column>
        <!--        <el-table-column prop="status" label="资产状态" show-overflow-tooltip></el-table-column>-->


        <el-table-column label="审批状态">
          <template v-slot="scope">
            <span style="color: green;font-weight: bold">{{ scope.row.applyStatus }}</span>
          </template>
        </el-table-column>
        <el-table-column label="审批说明" prop="note" show-overflow-tooltip></el-table-column>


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


    <el-dialog :close-on-click-modal="false" :visible.sync="fromVisible" destroy-on-close title="薪资信息" width="40%">
      <el-form ref="formRef" :model="form" :rules="rules" label-width="100px" style="padding-right: 50px">


        <el-form-item label="请假原因" prop="name">
          <el-input v-model="form.name" placeholder="请输入请假原因"></el-input>
        </el-form-item>


        <el-form-item label="开始时间" prop="startDate">
          <el-date-picker
              v-model="form.startDate"
              placeholder="选择开始时间"
              style="width: 100%"
              type="date"
              value-format="yyyy-MM-dd">
          </el-date-picker>
        </el-form-item>
        <el-form-item label="结束时间" prop="endDate">
          <el-date-picker
              v-model="form.endDate"
              placeholder="选择结束时间"
              style="width: 100%"
              type="date"
              value-format="yyyy-MM-dd">
          </el-date-picker>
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

      form: {},
      rules: {
        name: [{required: true, message: '请输入请假原因', trigger: 'blur'}],
        startDate: [{required: true, message: '请选择开始时间', trigger: 'blur'}],
        endDate: [{required: true, message: '请选择结束时间', trigger: 'blur'}],

      }
    }
  },
  created() {
    this.load(1)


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
            url: this.form.id ? '/asset_allocation/update' : '/asset/info/add',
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
      this.$request.get('/asset_allocation/selectPageWithRecord', {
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


  }
}
</script>

<style scoped>

</style>
