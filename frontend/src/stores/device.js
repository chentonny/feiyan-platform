import { defineStore } from 'pinia'
import { ref, computed } from 'vue'

export const useDeviceStore = defineStore('device', () => {
  const width = ref(window.innerWidth)
  const height = ref(window.innerHeight)
  const userAgent = ref(navigator.userAgent)

  const isMobile = computed(() => width.value < 768)
  const isTablet = computed(() => width.value >= 768 && width.value < 1024)
  const isDesktop = computed(() => width.value >= 1024)
  const isTouchDevice = computed(() => {
    return 'ontouchstart' in window || navigator.maxTouchPoints > 0
  })
  const deviceType = computed(() => {
    if (isMobile.value) return 'mobile'
    if (isTablet.value) return 'tablet'
    return 'desktop'
  })

  function updateDimensions() {
    width.value = window.innerWidth
    height.value = window.innerHeight
  }

  if (typeof window !== 'undefined') {
    window.addEventListener('resize', updateDimensions)
  }

  return {
    width,
    height,
    userAgent,
    isMobile,
    isTablet,
    isDesktop,
    isTouchDevice,
    deviceType
  }
})
