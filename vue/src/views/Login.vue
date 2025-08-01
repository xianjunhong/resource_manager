<template>
  <div class="container">
    <div style="width: 400px; padding: 50px 30px; background-color: rgba(255,255,255,0.6);; border-radius: 5px;">
      <div style="text-align: center; font-size: 30px; margin-bottom: 20px; color: #333">{{ app_title }}</div>
      <el-form ref="formRef" :model="form" :rules="rules">
        <el-form-item prop="username">
          <el-input v-model="form.username" placeholder="请输入账号" prefix-icon="el-icon-user" size="medium"></el-input>
        </el-form-item>
        <el-form-item prop="password">
          <el-input v-model="form.password" placeholder="请输入密码" prefix-icon="el-icon-lock" show-password
                    size="medium"></el-input>
        </el-form-item>

        <el-form-item prop="role">
          <el-radio-group v-model="form.role">
            <el-radio label="USER">员工</el-radio>
            <el-radio label="ADMIN">管理员</el-radio>

          </el-radio-group>
        </el-form-item>
        <el-form-item prop="code">
          <el-row justify="center" type="flex">
            <el-input v-model="code" :span="12" size="medium"></el-input>
            <el-col :span="12">
              <Identify :identifyCode="identifyCode" @click.native="refreshCode"/>
            </el-col>

          </el-row>

        </el-form-item>
        <el-form-item>
          <el-button size="medium" style="width: 100%; background-color: #2a60c9; border-color: #2a60c9; color: white"
                     @click="login">登 录
          </el-button>
        </el-form-item>
        <div style="display: flex; align-items: center">
          <div style="flex: 1"></div>
          <div style="flex: 1; text-align: right">
            还没有账号？请 <a href="/register">注册</a>
          </div>
        </div>
      </el-form>
    </div>
  </div>
</template>

<script>
import Identify from '@/components/Identify.vue'

export default {
  name: "Login",
  components: {
    Identify
  },
  data() {
    return {
      form: {role: 'USER'},
      rules: {
        username: [
          {required: true, message: '请输入账号', trigger: 'blur'},
        ],
        password: [
          {required: true, message: '请输入密码', trigger: 'blur'},
        ],
        role: [
          {required: true, message: '请选择角色', trigger: 'blur'},
        ]
      },
      code: '',   // 表单绑定的验证码

      // 图片验证码
      identifyCode: '',

      // 验证码规则
      identifyCodes: '123456789ABCDEFGHGKMNPQRSTUVWXY',
      app_title: process.env.VUE_APP_TITLE
    }
  },
  mounted() {
    this.refreshCode()
  },
  methods: {
    refreshCode() {
      this.code = ''
      this.identifyCode = ''
      this.makeCode(this.identifyCodes, 4)
    },
    // 生成随机验证码
    makeCode(o, l) {
      for (let i = 0; i < l; i++) {
        this.identifyCode += this.identifyCodes[Math.floor(Math.random() * (this.identifyCodes.length))]
      }
    },
    login() {
      // if (!this.code) {
      //   this.$message.warning('请输入验证码')
      //   this.refreshCode()
      //   return
      // }
      // console.log(this.code.toUpperCase(),this.identifyCode)
      // if (this.code.toUpperCase() !== this.identifyCode) {
      //   this.$message.warning('验证码错误')
      //   this.refreshCode()
      //   return
      // }

      this.$refs['formRef'].validate((valid) => {
        if (valid) {
          // 验证通过
          this.$request.post('/login', this.form).then(res => {
            if (res.code === '200') {
              localStorage.setItem("xm-user", JSON.stringify(res.data))  // 存储用户数据
              this.$message.success('登录成功')
              setTimeout(() => {
                location.href = '/home'
                if (res.data.role === 'ADMIN') {
                  location.href = '/home'
                }
                // else{
                //   location.href = '/front/home'
                // }
                // this.$router.push('/')  // 跳转主页
              }, 500)

            } else {
              this.refreshCode();
              this.$message.error(res.msg)
            }
          })
        }
      })
    }
  }
}
</script>

<style scoped>
.container {
  height: 100vh;
  overflow: hidden;
  background-image: url("@/assets/imgs/bg.jpg");
  background-size: cover; /* 百分百填充 */
  background-repeat: no-repeat; /* 不重复 */
  background-attachment: fixed; /* 固定背景图像 */
  display: flex;
  align-items: center;
  justify-content: center;
  color: #666;
}

a {
  color: #2a60c9;
}
</style>