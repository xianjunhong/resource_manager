<template>
  <div>
    <div class="search">
      <el-input v-model="searchForm.name" placeholder="请输入请假原因查询" style="width: 200px"></el-input>
      <el-button plain style="margin-left: 10px" type="info" @click="load(1)">查询</el-button>
      <el-button plain style="margin-left: 10px" type="warning" @click="reset">重置</el-button>
    </div>

    <div class="operation">
      <el-button plain type="primary" @click="handleAdd">新增资产</el-button>
      <el-button plain type="danger" @click="delBatch">删除资产</el-button>
    </div>

    <div class="table">
      <el-table :data="tableData" stripe @selection-change="handleSelectionChange">
        <el-table-column align="center" type="selection" width="55"></el-table-column>
        <el-table-column align="center" label="序号" prop="id" sortable width="80"></el-table-column>

        <el-table-column label="资产图片">
          <template v-slot="scope">
            <div style="display: flex; align-items: center">
              <el-image v-if="scope.row.image" :preview-src-list="[scope.row.image]"
                        :src="scope.row.image" style="width: 100px;  border-radius: 5px">{{ scope.row.image }}
              </el-image>
            </div>
          </template>
        </el-table-column>

        <el-table-column label="资产名称" prop="name" show-overflow-tooltip></el-table-column>
        <el-table-column label="资产价格" prop="price" show-overflow-tooltip></el-table-column>
        <el-table-column label="剩余数量" prop="num" show-overflow-tooltip></el-table-column>


        <el-table-column align="center" label="操作" width="180">
          <template v-if="user.role==='USER'" v-slot="scope">
            <el-button size="mini" type="success" @click="applyEdit(scope.row)">申请</el-button>

          </template>
          <template v-else v-slot="scope">
            <el-button plain size="mini" type="primary" @click="handleEdit(scope.row)">编辑</el-button>
            <el-button plain size="mini" type="danger" @click="del(scope.row.id)">删除</el-button>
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


    <el-dialog :close-on-click-modal="false" :visible.sync="fromVisible" destroy-on-close title="添加资产" width="40%">
      <el-form ref="formRef" :model="form" :rules="rules" label-width="100px" style="padding-right: 50px">
        <el-form-item label="名称" prop="name">
          <el-input v-model="form.name" placeholder="资产名称"></el-input>
        </el-form-item>
        <el-form-item label="价格" prop="price">
          <el-input v-model="form.price" placeholder="价格"></el-input>
        </el-form-item>
        <el-form-item label="数量" prop="num">
          <el-input v-model="form.num" placeholder="数量"></el-input>
        </el-form-item>
        <el-form-item label="资产图片">
          <el-upload
              :action="$baseUrl + '/files/upload'"
              :headers="{ token: user.token }"
              :on-success="handleAvatarSuccess"
              class="avatar-uploader"
              list-type="picture"
          >
            <el-button type="primary">上传图片</el-button>
          </el-upload>
        </el-form-item>

      </el-form>
      <div slot="footer" class="dialog-footer">
        <el-button @click="fromVisible = false">取消</el-button>
        <el-button type="primary" @click="save">确定</el-button>
      </div>
    </el-dialog>

    <el-dialog :close-on-click-modal="false" :visible.sync="fromVisible" destroy-on-close title="编辑资产" width="40%">
      <el-form ref="formRef" :model="form" label-width="100px" style="padding-right: 50px">

        <el-form-item label="名称" prop="name">
          <el-input v-model="form.name" placeholder="资产名称"></el-input>
        </el-form-item>
        <el-form-item label="价格" prop="price">
          <el-input v-model="form.price" placeholder="价格"></el-input>
        </el-form-item>
        <el-form-item label="数量" prop="num">
          <el-input v-model="form.num" placeholder="数量"></el-input>
        </el-form-item>
        <el-form-item label="资产图片">
          <el-upload
              :action="$baseUrl + '/files/upload'"
              :headers="{ token: user.token }"
              :on-success="handleAvatarSuccess"
              class="avatar-uploader"
              list-type="picture"
          >
            <el-button type="primary">上传图片</el-button>
          </el-upload>
        </el-form-item>
      </el-form>
      <div slot="footer" class="dialog-footer">
        <el-button @click="fromVisible = false">取消</el-button>
        <el-button type="primary" @click="save">确定</el-button>
      </div>
    </el-dialog>


    <!--    下面是员工看到的-->
    <el-dialog :close-on-click-modal="false" :visible.sync="applyVisible" destroy-on-close title="申请资产" width="40%">
      <el-form ref="formRef" :model="form" :rules="rules" label-width="100px" style="padding-right: 50px">

        <el-form-item label="数量" prop="num">
          <el-input v-model="form.num" placeholder="申请数量" type="number"></el-input>
        </el-form-item>

      </el-form>
      <div slot="footer" class="dialog-footer">
        <el-button @click="applyVisible = false">取消</el-button>
        <el-button type="primary" @click="applySave">申请</el-button>
      </div>
    </el-dialog>


  </div>
</template>

<script>
export default {
  name: "AssetCatalog",
  data() {
    return {
      tableData: [],  // 所有的数据
      pageNum: 1,   // 当前的页码
      pageSize: 10,  // 每页显示的个数
      total: 0,

      fromVisible: false,
      applyVisible: false,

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
        name: [{required: true, message: '请输入资产名称', trigger: 'blur'}],
        num: [
          {required: true, message: '请输入申请数量', trigger: 'blur'},

        ]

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
    applyEdit(row) {   // 编辑数据
      this.form = JSON.parse(JSON.stringify(row))  // 给form对象赋值  注意要深拷贝数据
      this.form.num = 1
      this.applyVisible = true   // 打开弹窗
    },
    save() {   // 保存按钮触发的逻辑  它会触发新增或者更新

      this.$refs.formRef.validate((valid) => {
        if (valid) {

          this.$request({
            url: this.form.id ? '/asset_catalog/update' : '/asset_catalog/add',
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

    applySave() {   // 保存按钮触发的逻辑  它会触发新增或者更新
      console.log(this.form)
      this.$refs.formRef.validate((valid) => {
        if (valid) {
          this.$request({
            url: '/asset_catalog/applyAssetNum',
            method: 'PUT',
            data: this.form
          }).then(res => {
            if (res.code === '200') {  // 表示成功保存
              this.$message.success('申请成功')
              this.load(1)
              this.applyVisible = false
            } else {
              this.$message.error(res.msg)  // 弹出错误的信息
            }
          })
        }
      })
    },
    del(id) {   // 单个删除
      this.$confirm('您确定删除吗？', '确认删除', {type: "warning"}).then(response => {
        this.$request.delete('/asset_catalog/delete/' + id).then(res => {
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
    handleAvatarSuccess(response, file, fileList) {
      // 把头像属性换成上传的图片的链接
      this.form.image = response.data
    },
    delBatch() {   // 批量删除
      if (!this.ids.length) {
        this.$message.warning('请选择数据')
        return
      }
      this.$confirm('您确定批量删除这些数据吗？', '确认删除', {type: "warning"}).then(response => {
        this.$request.delete('/asset_catalog/delete/batch', {data: this.ids}).then(res => {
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
      this.$request.get('/asset_catalog/selectPage', {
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

  }
}
</script>

<style scoped>

</style>
