import router from './router'
import { useUserStore } from './store/modules/user'
import { ElMessage } from 'element-plus'

const whiteList = ['/login'] // no redirect whitelist

router.beforeEach(async (to, from, next) => {
  const userStore = useUserStore()
  const hasToken = userStore.token

  if (hasToken) {
    if (to.path === '/login') {
      // if is logged in, redirect to the home page
      next({ path: '/' })
    } else {
      const hasGetUserInfo = userStore.name
      if (hasGetUserInfo) {
        next()
      } else {
        try {
          // get user info
          await userStore.getInfo()
          next()
        } catch (error) {
          // remove token and go to login page to re-login
          await userStore.resetToken()
          ElMessage.error(error || 'Has Error')
          next(`/login?redirect=${to.path}`)
        }
      }
    }
  } else {
    /* has no token*/
    if (whiteList.indexOf(to.path) !== -1) {
      // in the free login whitelist, go directly
      next()
    } else {
      // other pages that do not have permission to access are redirected to the login page.
      next(`/login?redirect=${to.path}`)
    }
  }
})
