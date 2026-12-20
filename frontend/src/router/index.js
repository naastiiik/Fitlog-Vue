import { createRouter, createWebHashHistory } from 'vue-router'

const routes = [
    {
        path: '/',
        name: 'dashboard',
        component: () => import('../pages/DashboardPage.vue')
    },
    {
        path: '/workouts',
        name: 'workouts',
        component: () => import('../pages/WorkoutsPage.vue')
    },
    {
        path: '/plan',
        name: 'plan',
        component: () => import('../pages/PlanPage.vue')
    },
    {
        path: '/:pathMatch(.*)*',
        name: 'not-found',
        component: () => import('../pages/NotFoundPage.vue')
    }
]

const router = createRouter({
    history: createWebHashHistory(),
    routes
})

export default router
