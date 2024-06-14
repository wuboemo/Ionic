<template>
  <div>
    <el-card>
      <el-form :inline="true" class="demo-form-inline">
        <el-form-item label="数据源">
          <el-select
              v-model="datasource"
              placeholder="Select"
              @change="datasourceChange"
          >
            <el-option
                v-for="item in datasourceList"
                :key="item.value"
                :label="item.label"
                :value="item.value"
            />
          </el-select>
        </el-form-item>
        <el-form-item label="数据库">
          <el-select
              v-model="database"
              placeholder="Select"
              @change="databaseChange"
          >
            <el-option
                v-for="item in databaseList"
                :key="item"
                :label="item"
                :value="item"
            />
          </el-select>
        </el-form-item>
        <el-form-item>
          <el-button type="primary" @click="search">查询</el-button>
        </el-form-item>
      </el-form>
    </el-card>
    <el-table :data="tableData" border table-layout='auto' v-loading="loading">
      <el-table-column prop="tableName" label="表名"/>
      <el-table-column prop="tableComment" label="注释"/>
      <el-table-column fixed="right" label="操作" width="120">
        <template v-slot="scope">
          <el-button link size="small">
            <RouterLink
                :to="{ path: '/management/DataListView', query: { tableName: scope.row.tableName, datasource: datasource,  database: database} }"
                active-class="active">
              查看详情
            </RouterLink>
          </el-button>
        </template>
      </el-table-column>
    </el-table>
  </div>
</template>


<script lang="ts">
import {defineComponent, onMounted, reactive, toRefs} from 'vue'
import {queryDatabaseList, queryDatabaseTable} from '@/api'

export default defineComponent({
  name: 'TableListView',
  setup() {

    const state = reactive({
      tableData: [],
      // 数据源
      datasource: '',
      // 数据库
      database: '',
      datasourceList: [
        {
          value: 'master',
          label: 'master'
        },
        {
          value: 'slave1',
          label: 'slave'
        }
      ],
      databaseList: [],
      loading: true
    })

    const datasourceChange = () => {
      state.database = ''
      queryDatabaseList({datasource: state.datasource}).then((response: any) => {
        if (response.data.rel) {
          state.databaseList = response.data.data
        }
      })
    }

    const databaseChange = () => {
      search()
    }

    const search = () => {
      if (!state.datasource || !state.database) {
        // ElMessage({
        //   message: '请选择要查询的数据库',
        //   type: 'warning'
        // })
        // this.$message('这是一条消息提示');
        return
      }
      state.loading = true
      const data = {
        datasource: state.datasource,
        database: state.database
      }
      init(data)
    }

    const init = (data: any) => {
      queryDatabaseTable(data).then((response: any) => {
        if (response.data.rel) {
          state.tableData = response.data.data
          state.loading = false
        }
      })
    }

    onMounted(() => {
      init({})
    })

    return {
      ...toRefs(state),
      search,
      datasourceChange,
      databaseChange
    }
  }
})
</script>

<style scoped>
</style>