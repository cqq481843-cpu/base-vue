<template>
  <router-view />
</template>

<script setup lang="ts">
import { onMounted } from 'vue'
import { useUserStore } from '@/stores/user'

const userStore = useUserStore()

onMounted(() => {
  // 应用启动时检查深色模式
  if (userStore.userInfo?.themeMode === '2') {
    document.documentElement.classList.add('dark')
  } else if (userStore.userInfo?.themeMode === '0') {
    const prefersDark = window.matchMedia('(prefers-color-scheme: dark)').matches
    if (prefersDark) {
      document.documentElement.classList.add('dark')
    }
  }
})
</script>

<style lang="scss">
#app {
  min-height: 100vh;
}
</style>
