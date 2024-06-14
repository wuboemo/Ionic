<template>
  <el-container class="container">
    <el-aside width="200px">
      <el-row class="tac">
        <el-col :span="24">
          <el-menu
              class="el-menu-vertical-demo"
              :router="true"
              :default-active="currentRoute.path"
              @open="handleOpen"
              @close="handleClose"
          >
            <el-menu-item index="/management/TableListView">
              <el-icon>
                <House/>
              </el-icon>
              <span>数据库表</span>
            </el-menu-item>
          </el-menu>
        </el-col>
      </el-row>
    </el-aside>

    <el-main class="el-main">
      <router-view/>
    </el-main>

  </el-container>
</template>

<script lang="ts">
import {defineComponent, watch} from 'vue'
import {useRoute} from "vue-router/composables";

export default defineComponent({
  name: 'HomeView',
  components: {Location},
  setup() {
    const handleOpen = (key: any, keyPath: any) => {
      console.log(key, keyPath);
    };

    const handleClose = (key: any, keyPath: any) => {
      console.log(key, keyPath);
    };

    const currentRoute = useRoute();

    watch(currentRoute, () => {
      console.log("Route changed:", currentRoute.path);
    });

    return {
      handleOpen,
      handleClose,
      currentRoute,
    };
  },
});
</script>

<style scoped>
.container {
  height: 100vh;
  width: 100vw;
}

.el-main {
  header {
    background: #E9EEF3;
    color: #333;
  }
}
</style>
