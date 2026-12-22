import { createRouter, createWebHistory } from 'vue-router'
import LoginView from '../views/LoginView.vue'
import Layout from '../layout/index.vue'
import AboutView from '../views/AboutView.vue'
import NewView from '../views/NewView.vue'
import RegisterView from '../views/RegisterView.vue'

const routes = [
  {
    path: '/',
    name: 'Login',
    component: LoginView
  },
  {
    path: '/home',
    name: 'home',
    component: Layout,
    redirect: '/main',
    children: [
      {
        path: '/main',
        name: 'main',
        component: () => import('../views/manager/main.vue')
      },
      {
        path: '/stationIndex',
        name: 'stationIndex',
        component: () => import('../views/station/index.vue')
      },
      {
        path: '/stationAdd',
        name: 'stationAdd',
        component: () => import('../views/station/add.vue')
      },
      {
        path: '/stationUpdate/:id',
        name: 'stationUpdate',
        component: () => import('../views/station/update.vue')
      },
      {
        path: '/pileIndex/:id',
        name: 'pileIndex',
        component: () => import('../views/pile/index.vue')
      },
      {
        path: '/pileAdd/:id',
        name: 'pileAdd',
        component: () => import('../views/pile/add.vue')
      },
      {
        path: '/pileUpdate/:id',
        name: 'pileUpdate',
        component: () => import('../views/pile/update.vue')
      }
    ]
  },
  {
    path: '/about',
    name: 'about',
    component: AboutView
  },
  {
    path: '/new',
    name: 'new',
    component: NewView
  },
  {
    path: '/register',
    name: 'register',
    component: RegisterView
  }
]

const router = createRouter({
  history: createWebHistory(process.env.BASE_URL),
  routes
})

export default router
