import Vue from 'vue'
import VueRouter from 'vue-router'
import HomeView from '../components/HomeView.vue'
import TableListView from "@/components/TableListView.vue";
import DataListView from "@/components/DataListView.vue";

Vue.use(VueRouter)

const router = new VueRouter({
    mode: 'history',
    base: import.meta.env.BASE_URL,
    routes: [
        {
            path: '/',
            name: 'home',
            component: HomeView
        },
        {
            path: '/',
            //默认页直接重定向到你要显示的默认页
            redirect: '/management/TableListView'
        },
        {
            path: '/management',
            name: 'management',
            component: HomeView,
            children: [
                {
                    path: 'TableListView',
                    name: 'TableListView',
                    component: TableListView,
                },
                {
                    path: 'DataListView',
                    name: 'DataListView',
                    component: DataListView
                },
            ]
        }
    ]
})

export default router
