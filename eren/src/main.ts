import Vue from 'vue'

import App from './App.vue'
import router from './router'
import ElementUI from 'element-ui';
import 'element-ui/lib/theme-chalk/index.css';
import UmyUi from 'umy-ui'
import 'umy-ui/lib/theme-chalk/index.css';
import VueDraggable from 'vuedraggable'


import './assets/main.css'

Vue.use(ElementUI)
Vue.use(UmyUi)
Vue.component('VueDraggable', VueDraggable)

new Vue({
    router,
    render: (h) => h(App)
}).$mount('#app')
