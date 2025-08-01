<template>
  <div>
    <div class="card" style="padding: 15px">
      您好，{{ user?.name }}！欢迎使用本系统
    </div>

    <!-- 第一行：公告列表 -->
    <div style=" display: flex">
      <div class="card" style="width: 50%">
        <div style="margin-bottom: 30px; font-size: 20px; font-weight: bold">公告列表</div>
        <div>
          <el-timeline reverse>
            <el-timeline-item v-for="item in notices" :key="item.id" :timestamp="item.time">
              <el-popover :content="item.content" placement="right" trigger="hover" width="200">
                <span slot="reference">{{ item.title }}</span>
              </el-popover>
            </el-timeline-item>
          </el-timeline>
        </div>
      </div>
      <div class="card" style="width: 50%; ">
        <div style="margin-bottom: 10px; font-size: 18px; font-weight: bold">资产申请记录</div>
        <div ref="assetWordCloudChart" style="width: 100%; height: 250px;"></div>
      </div>
    </div>


    <!-- 第二行：图表区域 -->
    <div style="display: flex; margin: 0px 0; ">
      <!-- 饼图：部门财务支出 -->
      <div class="card" style="width: 50%; height: 400px;">
        <div style="margin-bottom: 10px; font-size: 18px; font-weight: bold">各个部门财务支出</div>
        <div ref="deptExpenseChart" style="width: 100%; height: 400px;"></div>
      </div>
      <!-- 柱状图：部门人员数量 -->
      <div class="card" style="width: 50%; height: 400px;">
        <div style="margin-bottom: 10px; font-size: 18px; font-weight: bold">部门人员数量</div>
        <div ref="deptEmployeeChart" style="width: 100%; height: 350px;"></div>
      </div>
    </div>

  </div>
</template>
<script>
import * as echarts from 'echarts'
import 'echarts-wordcloud'

export default {
  name: 'Home',
  data() {
    return {
      user: JSON.parse(localStorage.getItem('xm-user') || '{}'),
      notices: [],
      deptExpenseChart: null,
      deptEmployeeChart: null,
      assetWordCloudChart: null,
      deptExpenseData: [], // [{ name: '技术部', value: 1500.00 }, ...]
      deptEmployeeData: [], // [{ name: '技术部', count: 20 }, ...]
      assetWordCloudData: [] // [{ name: '笔记本', value: 10 }, ...]
    }
  },
  created() {
    this.loadNotices()
    this.loadChartData()
  },
  mounted() {
    this.initCharts()
    window.addEventListener('resize', this.handleResize)
  },
  beforeDestroy() {
    window.removeEventListener('resize', this.handleResize)
    if (this.deptExpenseChart) {
      this.deptExpenseChart.dispose()
    }
    if (this.deptEmployeeChart) {
      this.deptEmployeeChart.dispose()
    }
    if (this.assetWordCloudChart) {
      this.assetWordCloudChart.dispose()
    }
  },
  methods: {
    loadNotices() {
      this.$request.get('/notice/selectAll').then(res => {
        if (res.code === '200') {
          this.notices = res.data || []
        } else {
          this.$message.error('获取公告失败')
        }
      }).catch(() => {
        this.$message.error('请求失败')
      })
    },
    loadChartData() {
      // 部门财务支出
      this.$request.get('/financial/departmentStats').then(res => {
        if (res.code === '200') {
          this.deptExpenseData = res.data || []
          this.updateDeptExpenseChart()
        } else {
          this.$message.error('获取部门财务数据失败')
        }
      }).catch(() => {
        this.$message.error('请求失败')
      })

      // 部门人员数量
      this.$request.get('/employee/departmentStats').then(res => {
        if (res.code === '200') {
          this.deptEmployeeData = res.data || []
          this.updateDeptEmployeeChart()
        } else {
          this.$message.error('获取部门人员数据失败')
        }
      }).catch(() => {
        this.$message.error('请求失败')
      })

      // 资产申请词云
      this.$request.get('/asset_allocation/wordCloudStats').then(res => {
        if (res.code === '200') {
          this.assetWordCloudData = res.data || []
          this.updateAssetWordCloudChart()
          console.log(this.assetWordCloudData)
        } else {
          this.$message.error('获取资产申请数据失败')
        }
      }).catch(() => {
        this.$message.error('请求失败')
      })
    },
    initCharts() {
      this.deptExpenseChart = echarts.init(this.$refs.deptExpenseChart)
      this.updateDeptExpenseChart()
      this.deptEmployeeChart = echarts.init(this.$refs.deptEmployeeChart)
      this.updateDeptEmployeeChart()
      this.assetWordCloudChart = echarts.init(this.$refs.assetWordCloudChart)
      this.updateAssetWordCloudChart()
    },
    updateDeptExpenseChart() {
      if (!this.deptExpenseChart) return
      const option = {
        title: {text: '部门财务支出', left: 'center'},
        tooltip: {trigger: 'item', formatter: '{b}: {c} ({d}%)'},
        legend: {orient: 'vertical', left: 'left'},
        series: [
          {
            name: '财务支出',
            type: 'pie',
            radius: '50%',
            data: this.deptExpenseData,
            emphasis: {
              itemStyle: {
                shadowBlur: 10,
                shadowOffsetX: 0,
                shadowColor: 'rgba(0, 0, 0, 0.5)'
              }
            }
          }
        ]
      }
      this.deptExpenseChart.setOption(option)
    },
    updateDeptEmployeeChart() {
      if (!this.deptEmployeeChart) return
      const option = {
        title: {text: '部门人员数量', left: 'center'},
        tooltip: {trigger: 'axis', axisPointer: {type: 'shadow'}},
        xAxis: {type: 'category', data: this.deptEmployeeData.map(item => item.name)},
        yAxis: {type: 'value'},
        series: [
          {
            name: '人员数量',
            type: 'bar',
            barWidth: '60%',
            data: this.deptEmployeeData.map(item => item.count),
            label: {show: true, position: 'top'}
          }
        ]
      }
      this.deptEmployeeChart.setOption(option)
    },
    updateAssetWordCloudChart() {
      if (!this.assetWordCloudChart) return
      const option = {
        title: {text: '资产申请记录', left: 'center'},
        tooltip: {trigger: 'item', formatter: '{b}: {c} 次'},
        series: [
          {
            type: 'wordCloud',
            gridSize: 10,
            sizeRange: [30, 100],
            rotationRange: [0, 9], // 水平显示，适合中文
            shape: 'circle',
            width: '100%',
            height: '100%',
            drawOutOfBound: false,
            shrinkToFit: true,
            textStyle: {
              fontFamily: 'sans-serif',
              fontWeight: 'bold',
              color: function () {
                return 'rgb(' + [
                  Math.round(Math.random() * 60),
                  Math.round(Math.random() * 160),
                  Math.round(Math.random() * 160)
                ].join(',') + ')'
              }
            },
            emphasis: {
              focus: 'self',
              textStyle: {
                textShadowBlur: 10,
                textShadowColor: '#333'
              }
            },
            data: this.assetWordCloudData
          }
        ]
      }
      this.assetWordCloudChart.setOption(option)
    },
    handleResize() {
      if (this.deptExpenseChart) this.deptExpenseChart.resize()
      if (this.deptEmployeeChart) this.deptEmployeeChart.resize()
      if (this.assetWordCloudChart) this.assetWordCloudChart.resize()
    }
  }
}
</script>

<style scoped>
.card {
  background: #fff;
  border-radius: 8px;
  box-shadow: 0 2px 12px 0 rgba(0, 0, 0, 0.1);
  padding: 20px;
  margin: 10px;
}
</style>