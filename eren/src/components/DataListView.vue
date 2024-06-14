<template>
  <div>
    <div ref="externalColumnArea" class="external-column-area">
      <div
          v-for="(item, index) in externalColumns"
          :key="item.columnName"
          class="external-column"
          :data-id="item.columnName"
      >
        {{ item.columnComment || item.columnName }}
      </div>
    </div>
    <div class="sortable-column-demo">
      <VueDraggable target="th" v-model="columnList" :animation="150">
      <ux-grid
          border
          column-key
          ref="plxTable"
          :data="tableData"
          @header-dragend="changeColumnWidth"
          v-loading="loading"
      >
        <ux-table-column
            v-for="(item, index) in columnList"
            :key="item.columnName"
            :resizable="true"
            :title="(item.repeat ? item.tableComment || item.database + '.' : '') + (item.columnComment || item.columnName)"
            :width="item.width"
            :field="item.columnName"
            :data-id="item.columnName"
        />
      </ux-grid>
      </VueDraggable>
    </div>
  </div>
</template>

<script>
import {defineComponent} from 'vue'
import {queryData, queryTableInformation} from "@/api";
import Sortable from 'sortablejs'
import {VueDraggable} from "vue-draggable-plus";


export default defineComponent({
  name: 'DataListView',
  data() {
    return {
      // 数据
      tableData: [],
      // 列信息
      columnList: [],
      // 外部列
      externalColumns: [],
      database: '',
      datasource: '',
      tableName: '',
      loading: false,
    }
  },

  watch: {
    '$route': {
      handler() {
        if (this.$route.query.tableName) {
          this.database = this.$route.query.database
          this.datasource = this.$route.query.datasource
          this.tableName = this.$route.query.tableName
          this.init()
        }
      },
      deep: true, // 深度观察监听
      immediate: true, // 第一次初始化渲染就可以监听到
    }
  },

  beforeDestroy() {
    if (this.tableSortable) {
      this.tableSortable.destroy()
    }
    if (this.externalSortable) {
      this.externalSortable.destroy()
    }
  },

  mounted() {
    this.columnDrop()
  },

  methods: {
    init() {
      const data = {
        tableName: this.tableName,
        datasource: this.datasource,
        database: this.database
      }
      queryTableInformation(data).then(response => {
        if (response.data.rel) {
          this.columnList = response.data.data
        }
      })
      queryData(data).then(response => {
        if (response.data.rel) {
          this.tableData = response.data.data
        }
      })
    },

    changeColumnWidth({column, columnIndex}) {
      const currentColumn = this.columnList[columnIndex]
      if (currentColumn) {
        currentColumn.width = column.renderWidth
      }
    },

    columnDrop() {
      this.$nextTick(() => {
        const externalColumnArea = this.$refs.externalColumnArea

        this.externalSortable = Sortable.create(externalColumnArea, {
          group: 'columns',
          animation: 150,
          sort: false,
          onAdd: (evt) => {
            const {newIndex} = evt
            const draggedItem = this.columnList.splice(evt.oldIndex, 1)[0]
            this.externalColumns.splice(newIndex, 0, draggedItem)
          }
        })

        let plxTable = this.$refs.plxTable
        this.tableSortable = Sortable.create(plxTable.$el.querySelector('tr'), {
          group: 'columns',
          animation: 150,
          onEnd: (evt) => {
          },
          onUpdate: (evt) => {
            const {oldIndex, newIndex} = evt
            if (oldIndex === newIndex) return

            const currentColumn = this.columnList.splice(oldIndex, 1)[0]
            this.columnList.splice(newIndex, 0, currentColumn)

            let {fullColumn, tableColumn} = plxTable.getTableColumn()
            let oldColumnIndex = plxTable.getColumnIndex(tableColumn[oldIndex])
            let newColumnIndex = plxTable.getColumnIndex(tableColumn[newIndex])
            let currRow = fullColumn.splice(oldColumnIndex, 1)[0]
            fullColumn.splice(newColumnIndex, 0, currRow)
            plxTable.loadColumn(fullColumn)
          },
          onRemove: (evt) => {
            const {oldIndex} = evt
            let {fullColumn} = plxTable.getTableColumn()
            fullColumn.splice(oldIndex, 1)
            plxTable.loadColumn(fullColumn)
          },
          onAdd: (evt) => {
            const {newIndex} = evt
            const draggedItem = this.externalColumns.splice(evt.oldIndex, 1)[0]
            this.columnList.splice(newIndex, 0, draggedItem)
            plxTable.refreshColumn()
          }
        })
      })
    }
  }

})
</script>

<style scoped>
.sortable-column-demo .plx-header--row .plx-header--column.col--fixed {
  cursor: no-drop;
}

.external-column-area {
  border: 1px solid #d3dce6;
  padding: 10px;
  min-height: 100px;
  display: flex;
  flex-wrap: wrap;
}

.external-column {
  border: 1px solid #d3dce6;
  padding: 5px;
  margin: 5px;
  background-color: #f9f9f9;
  cursor: move;
}
</style>
