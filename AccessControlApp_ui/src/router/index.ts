import { createRouter, createWebHashHistory } from 'vue-router';
import { useAuth } from '../stores/auth';
import SignIn from '../components/SignIn.vue';
import Settings from '../components/Settings.vue';
import MyDashboard from '../components/MyDashboard.vue';

// Dynamic imports for module components
import AccessBadges from '../components/AccessBadges.vue';
import AccessBadgeDetail from '../components/AccessBadgeDetail.vue';
import AccessZones from '../components/AccessZones.vue';
import AccessZoneDetail from '../components/AccessZoneDetail.vue';
import AccessPermissions from '../components/AccessPermissions.vue';
import AccessPermissionDetail from '../components/AccessPermissionDetail.vue';
import AccessEvents from '../components/AccessEvents.vue';
import AccessEventDetail from '../components/AccessEventDetail.vue';

const routes = [
  {
    path: '/',
    name: 'home',
    redirect: '/dashboard'
  },
  {
    path: '/dashboard',
    name: 'Dashboard',
    component: MyDashboard
  },
  
  // Dynamic module routes
  {
    path: '/accessBadges',
    name: 'AccessBadges',
    component: AccessBadges
  },
  {
    path: '/accessBadge/:id',
    name: 'AccessBadgeDetail',
    component: AccessBadgeDetail,
    props: true
  },
  {
    path: '/accessZones',
    name: 'AccessZones',
    component: AccessZones
  },
  {
    path: '/accessZone/:id',
    name: 'AccessZoneDetail',
    component: AccessZoneDetail,
    props: true
  },
  {
    path: '/accessPermissions',
    name: 'AccessPermissions',
    component: AccessPermissions
  },
  {
    path: '/accessPermission/:id',
    name: 'AccessPermissionDetail',
    component: AccessPermissionDetail,
    props: true
  },
  {
    path: '/accessEvents',
    name: 'AccessEvents',
    component: AccessEvents
  },
  {
    path: '/accessEvent/:id',
    name: 'AccessEventDetail',
    component: AccessEventDetail,
    props: true
  },

  // Core application routes
  {
    path: '/signin',
    name: 'SignIn',
    component: SignIn
  },
//  {
//    path: '/users',
//    name: 'Users',
//    component: Users,
//    meta: { requiresAuth: true }
//  },
  {
    path: '/settings',
    name: 'Settings',
    component: Settings,
    meta: { requiresAuth: true }
  },
  {
    path: '/:pathMatch(.*)*',
    redirect: '/dashboard'
  }
];

const router = createRouter({
  history: createWebHashHistory(import.meta.env.BASE_URL),
  routes,
  scrollBehavior(to, from, savedPosition) {
    return savedPosition || { top: 0 };
  }
});

// Navigation guard for authentication
router.beforeEach((to, from, next) => {
  const auth = useAuth();
  
  if (to.meta.requiresAuth && !auth.isAuthenticated) {
    next({ name: 'SignIn', query: { redirect: to.fullPath } });
  } else if (to.name === 'SignIn' && auth.isAuthenticated) {
    next({ name: 'Dashboard' });
  } else {
    next();
  }
});

export default router;
