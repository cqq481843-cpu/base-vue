<template>
  <div class="home-page">
    <!-- 顶部导航 -->
    <header class="home-header">
      <div class="header-content">
        <div class="header-left">
          <div class="logo">
            <span class="logo-icon">文</span>
            <span class="logo-text">每日一文</span>
          </div>
          <nav class="main-nav">
            <a class="nav-item active" href="#">
              <el-icon><HomeFilled /></el-icon>
              首页
            </a>
            <a class="nav-item" href="#">
              <el-icon><Reading /></el-icon>
              发现
            </a>
            <a class="nav-item" href="#">
              <el-icon><EditPen /></el-icon>
              创作中心
            </a>
            <a class="nav-item" href="#">
              <el-icon><TrendCharts /></el-icon>
              练习计划
            </a>
          </nav>
        </div>

        <div class="header-right">
          <div class="search-box">
            <el-input
              v-model="searchKeyword"
              placeholder="搜索文章、作者、标签..."
              :prefix-icon="Search"
              class="search-input"
              @keyup.enter="handleSearch"
            />
          </div>

          <el-button class="create-btn" type="primary" plain>
            <el-icon><Edit /></el-icon>
            我要创作
          </el-button>

          <el-dropdown trigger="click" @command="handleCommand">
            <div class="user-info">
              <el-avatar :size="36" :src="userStore.userInfo?.avatar || defaultAvatar">
                {{ userStore.userInfo?.nickName?.charAt(0) || '游' }}
              </el-avatar>
              <span class="user-name">{{ userStore.userInfo?.nickName || '游客' }}</span>
              <el-icon class="arrow-icon"><ArrowDown /></el-icon>
            </div>
            <template #dropdown>
              <el-dropdown-menu>
                <el-dropdown-item command="profile">
                  <el-icon><User /></el-icon>
                  个人中心
                </el-dropdown-item>
                <el-dropdown-item command="reading">
                  <el-icon><Headset /></el-icon>
                  我的朗读
                </el-dropdown-item>
                <el-dropdown-item command="collection">
                  <el-icon><Star /></el-icon>
                  我的收藏
                </el-dropdown-item>
                <el-dropdown-item command="badge">
                  <el-icon><Medal /></el-icon>
                  成就徽章
                </el-dropdown-item>
                <el-dropdown-item divided command="logout">
                  <el-icon><SwitchButton /></el-icon>
                  退出登录
                </el-dropdown-item>
              </el-dropdown-menu>
            </template>
          </el-dropdown>
        </div>
      </div>
    </header>

    <main class="home-main">
      <!-- 今日精选横幅 -->
      <section class="hero-section">
        <div class="hero-content">
          <div class="hero-badge">
            <span class="badge-dot"></span>
            今日精选
          </div>
          <h1 class="hero-title">{{ todayArticle?.title || '在忙碌中寻找宁静' }}</h1>
          <p class="hero-meta">
            <span class="author">{{ todayArticle?.author || '林清玄' }}</span>
            <span class="separator">·</span>
            <span class="category">{{ todayArticle?.category || '励志成长' }}</span>
            <span class="separator">·</span>
            <span class="read-time">{{ todayArticle?.wordCount || 386 }}字</span>
          </p>
          <div class="hero-actions">
            <el-button type="primary" size="large" class="read-btn" @click="openArticle">
              <el-icon><Reading /></el-icon>
              开始阅读
            </el-button>
            <el-button size="large" class="listen-btn" @click="openReading">
              <el-icon><VideoPlay /></el-icon>
              听书朗读
            </el-button>
          </div>
        </div>
        <div class="hero-deco">
          <div class="deco-card">
            <div class="deco-quote">
              <p>{{ todayArticle?.summary || '用片刻的宁静，与文字共舞，让心灵在阅读中栖息。' }}</p>
            </div>
            <div class="deco-tags">
              <el-tag v-for="tag in ['坚持', '成长', '心灵']" :key="tag" size="small" effect="plain">
                {{ tag }}
              </el-tag>
            </div>
          </div>
        </div>
      </section>

      <!-- 数据统计 -->
      <section class="stats-section">
        <div class="stats-container">
          <div class="stat-item">
            <div class="stat-icon">
              <el-icon><Reading /></el-icon>
            </div>
            <div class="stat-info">
              <span class="stat-value">{{ statsData.readCount }}</span>
              <span class="stat-label">阅读人次</span>
            </div>
          </div>
          <div class="stat-divider"></div>
          <div class="stat-item">
            <div class="stat-icon accent">
              <el-icon><Microphone /></el-icon>
            </div>
            <div class="stat-info">
              <span class="stat-value">{{ statsData.readingCount }}</span>
              <span class="stat-label">朗读次数</span>
            </div>
          </div>
          <div class="stat-divider"></div>
          <div class="stat-item">
            <div class="stat-icon gold">
              <el-icon><TrendCharts /></el-icon>
            </div>
            <div class="stat-info">
              <span class="stat-value">{{ statsData.articleCount }}</span>
              <span class="stat-label">收录文章</span>
            </div>
          </div>
          <div class="stat-divider"></div>
          <div class="stat-item">
            <div class="stat-icon purple">
              <el-icon><User /></el-icon>
            </div>
            <div class="stat-info">
              <span class="stat-value">{{ statsData.userCount }}</span>
              <span class="stat-label">读书用户</span>
            </div>
          </div>
        </div>
      </section>

      <!-- 快捷入口 -->
      <section class="quick-actions">
        <div class="section-header">
          <h2 class="section-title">快捷入口</h2>
        </div>
        <div class="action-cards">
          <div class="action-card reading-card" @click="$router.push('/article')">
            <div class="card-icon">
              <el-icon><Headset /></el-icon>
            </div>
            <div class="card-content">
              <h3>朗读挑战</h3>
              <p>跟读背诵，AI智能评分</p>
              <div class="card-progress">
                <span>今日进度</span>
                <el-progress :percentage="45" :show-text="false" color="#4A7C59" />
                <span class="progress-text">45%</span>
              </div>
            </div>
            <div class="card-tag">今日热门</div>
          </div>

          <div class="action-card plan-card" @click="$router.push('/plan')">
            <div class="card-icon">
              <el-icon><Calendar /></el-icon>
            </div>
            <div class="card-content">
              <h3>练习计划</h3>
              <p>制定目标，养成习惯</p>
              <div class="plan-stats">
                <div class="plan-stat">
                  <span class="num">7</span>
                  <span class="label">天连续</span>
                </div>
                <div class="plan-stat">
                  <span class="num">30</span>
                  <span class="label">天目标</span>
                </div>
              </div>
            </div>
            <div class="card-tag hot">进行中</div>
          </div>

          <div class="action-card create-card" @click="$router.push('/create')">
            <div class="card-icon">
              <el-icon><EditPen /></el-icon>
            </div>
            <div class="card-content">
              <h3>创作投稿</h3>
              <p>分享你的文字，赢取徽章</p>
              <div class="creator-badge">
                <el-icon><Medal /></el-icon>
                <span>文学达人</span>
              </div>
            </div>
          </div>

          <div class="action-card ai-card" @click="$router.push('/ai')">
            <div class="card-icon">
              <el-icon><ChatDotRound /></el-icon>
            </div>
            <div class="card-content">
              <h3>AI对话练习</h3>
              <p>智能话题引导，口语提升</p>
              <div class="ai-hint">
                <span class="ai-dot"></span>
                AI在线
              </div>
            </div>
            <div class="card-tag new">新功能</div>
          </div>
        </div>
      </section>

      <!-- 文章列表 -->
      <section class="articles-section">
        <div class="articles-layout">
          <!-- 左侧文章列表 -->
          <div class="articles-main">
            <div class="section-header">
              <h2 class="section-title">
                <span class="title-deco"></span>
                今日推荐
              </h2>
              <div class="section-actions">
                <el-tabs v-model="activeCategory" class="category-tabs">
                  <el-tab-pane label="全部" name="all" />
                  <el-tab-pane label="励志成长" name="inspirational" />
                  <el-tab-pane label="诗词歌赋" name="poetry" />
                  <el-tab-pane label="成语典故" name="idiom" />
                  <el-tab-pane label="用户创作" name="user" />
                </el-tabs>
              </div>
            </div>

            <div class="article-list">
              <div
                v-for="article in articleList"
                :key="article.id"
                class="article-card"
                @click="openArticleDetail(article.id)"
              >
                <div class="article-cover" v-if="article.coverImage">
                  <img :src="article.coverImage" :alt="article.title" />
                </div>
                <div class="article-info">
                  <div class="article-header">
                    <el-tag size="small" effect="plain">{{ article.category }}</el-tag>
                    <span class="article-time">{{ article.publishTime }}</span>
                  </div>
                  <h3 class="article-title">{{ article.title }}</h3>
                  <p class="article-summary text-ellipsis-2">{{ article.summary }}</p>
                  <div class="article-footer">
                    <div class="article-author">
                      <el-avatar :size="20">{{ article.author?.charAt(0) }}</el-avatar>
                      <span>{{ article.author }}</span>
                    </div>
                    <div class="article-stats">
                      <span class="stat">
                        <el-icon><View /></el-icon>
                        {{ article.readCount }}
                      </span>
                      <span class="stat">
                        <el-icon><Star /></el-icon>
                        {{ article.likeCount }}
                      </span>
                      <span class="stat">
                        <el-icon><ChatLineSquare /></el-icon>
                        {{ article.commentCount }}
                      </span>
                    </div>
                  </div>
                </div>
              </div>
            </div>

            <div class="load-more">
              <el-button text @click="loadMore">
                加载更多
                <el-icon><ArrowDown /></el-icon>
              </el-button>
            </div>
          </div>

          <!-- 右侧边栏 -->
          <aside class="articles-sidebar">
            <!-- 排行榜 -->
            <div class="sidebar-card ranking-card">
              <div class="card-header">
                <h3>
                  <el-icon><TrendCharts /></el-icon>
                  美文排行榜
                </h3>
                <el-radio-group v-model="rankingPeriod" size="small">
                  <el-radio-button label="day">日</el-radio-button>
                  <el-radio-button label="week">周</el-radio-button>
                  <el-radio-button label="month">月</el-radio-button>
                </el-radio-group>
              </div>
              <div class="ranking-tabs">
                <el-tabs v-model="rankingType">
                  <el-tab-pane label="人气榜" name="popular" />
                  <el-tab-pane label="新秀榜" name="new" />
                  <el-tab-pane label="创作榜" name="creator" />
                </el-tabs>
              </div>
              <div class="ranking-list">
                <div
                  v-for="(item, index) in rankingList"
                  :key="item.id"
                  class="ranking-item"
                  @click="openArticleDetail(item.id)"
                >
                  <div class="rank-num" :class="{ top: index < 3 }">
                    {{ index + 1 }}
                  </div>
                  <div class="rank-info">
                    <span class="rank-title text-ellipsis">{{ item.title }}</span>
                    <div class="rank-meta">
                      <el-icon><View /></el-icon>
                      {{ item.hot }}
                    </div>
                  </div>
                  <div class="rank-tag" v-if="index < 3">
                    <span class="hot-tag" v-if="index === 0">热</span>
                    <span class="new-tag" v-else-if="index === 1">新</span>
                    <span class="top-tag" v-else>TOP</span>
                  </div>
                </div>
              </div>
            </div>

            <!-- 关注动态 -->
            <div class="sidebar-card follow-card">
              <div class="card-header">
                <h3>
                  <el-icon><User /></el-icon>
                  关注动态
                </h3>
                <el-link type="primary" :underline="false">查看全部</el-link>
              </div>
              <div class="follow-list">
                <div v-for="item in followUpdates" :key="item.id" class="follow-item">
                  <el-avatar :size="32">{{ item.nickname?.charAt(0) }}</el-avatar>
                  <div class="follow-info">
                    <span class="follow-name">{{ item.nickname }}</span>
                    <span class="follow-action">发布了文章</span>
                  </div>
                  <el-tag size="small" effect="plain">新</el-tag>
                </div>
              </div>
            </div>

            <!-- 朗读高手 -->
            <div class="sidebar-card top-reader-card">
              <div class="card-header">
                <h3>
                  <el-icon><Microphone /></el-icon>
                  朗读高手
                </h3>
                <el-link type="primary" :underline="false">排行榜</el-link>
              </div>
              <div class="reader-list">
                <div v-for="(reader, index) in topReaders" :key="reader.id" class="reader-item">
                  <div class="reader-rank" :class="{ top: index < 3 }">
                    {{ index + 1 }}
                  </div>
                  <el-avatar :size="36">{{ reader.nickname?.charAt(0) }}</el-avatar>
                  <div class="reader-info">
                    <span class="reader-name">{{ reader.nickname }}</span>
                    <span class="reader-score">
                      <el-icon><Star /></el-icon>
                      最高 {{ reader.bestScore }}分
                    </span>
                  </div>
                </div>
              </div>
            </div>
          </aside>
        </div>
      </section>
    </main>

    <!-- 页脚 -->
    <footer class="home-footer">
      <div class="footer-content">
        <div class="footer-brand">
          <span class="logo-text">每日一文</span>
          <p class="footer-slogan">让阅读成为一种习惯</p>
        </div>
        <div class="footer-links">
          <div class="link-group">
            <h4>产品</h4>
            <a href="#">关于我们</a>
            <a href="#">帮助中心</a>
            <a href="#">意见反馈</a>
          </div>
          <div class="link-group">
            <h4>合作</h4>
            <a href="#">作者入驻</a>
            <a href="#">媒体合作</a>
            <a href="#">企业培训</a>
          </div>
          <div class="link-group">
            <h4>法律</h4>
            <a href="#">用户协议</a>
            <a href="#">隐私政策</a>
            <a href="#">版权声明</a>
          </div>
        </div>
        <div class="footer-qrcode">
          <div class="qrcode-box">
            <div class="qrcode-placeholder"></div>
            <span>扫码下载 App</span>
          </div>
        </div>
      </div>
      <div class="footer-bottom">
        <p>© 2026 每日一文 All Rights Reserved</p>
      </div>
    </footer>
  </div>
</template>

<script setup lang="ts">
import { ref, reactive, onMounted } from 'vue'
import { useRouter } from 'vue-router'
import { ElMessage } from 'element-plus'
import {
  HomeFilled,
  Reading,
  EditPen,
  TrendCharts,
  Search,
  Edit,
  ArrowDown,
  User,
  Headset,
  Star,
  Medal,
  SwitchButton,
  VideoPlay,
  Microphone,
  Calendar,
  ChatDotRound,
  View,
  ChatLineSquare,
} from '@element-plus/icons-vue'
import { useUserStore } from '@/stores/user'

const router = useRouter()
const userStore = useUserStore()

const searchKeyword = ref('')
const activeCategory = ref('all')
const rankingPeriod = ref('day')
const rankingType = ref('popular')
const defaultAvatar = ref('')

const todayArticle = reactive({
  id: 1,
  title: '在忙碌中寻找宁静',
  author: '林清玄',
  category: '励志成长',
  wordCount: 386,
  summary: '用片刻的宁静，与文字共舞，让心灵在阅读中栖息。在忙碌的生活中，我们常常忘记给自己留一点时间...',
})

const statsData = reactive({
  readCount: '128.5万',
  readingCount: '86.2万',
  articleCount: '5,280',
  userCount: '52.8万',
})

const articleList = ref([
  {
    id: 1,
    title: '在忙碌中寻找宁静',
    author: '林清玄',
    category: '励志成长',
    summary: '用片刻的宁静，与文字共舞，让心灵在阅读中栖息。在忙碌的生活中，我们常常忘记给自己留一点时间...',
    readCount: '2.3万',
    likeCount: '1.8万',
    commentCount: '856',
    publishTime: '今天 07:00',
    coverImage: '',
  },
  {
    id: 2,
    title: '静夜思：月色与乡愁',
    author: '李白',
    category: '诗词歌赋',
    summary: '床前明月光，疑是地上霜。举头望明月，低头思故乡。这首千古传诵的诗，用最朴素的语言表达了最深沉的情感...',
    readCount: '3.1万',
    likeCount: '2.5万',
    commentCount: '1,234',
    publishTime: '昨天 07:00',
    coverImage: '',
  },
  {
    id: 3,
    title: '守株待兔的智慧与警示',
    author: '韩非子',
    category: '成语典故',
    summary: '这个古老的寓言故事告诉我们，成功需要主动努力，而不是被动等待。有时候，机会只留给有准备的人...',
    readCount: '1.8万',
    likeCount: '1.2万',
    commentCount: '567',
    publishTime: '昨天 07:00',
    coverImage: '',
  },
  {
    id: 4,
    title: '秋天的第一杯奶茶',
    author: '小明同学',
    category: '用户创作',
    summary: '秋天来了，第一杯奶茶的温暖，不仅仅是味蕾的满足，更是生活的仪式感。每一口都是对美好生活的向往...',
    readCount: '9,800',
    likeCount: '7,600',
    commentCount: '432',
    publishTime: '昨天 12:00',
    coverImage: '',
  },
])

const rankingList = ref([
  { id: 1, title: '在忙碌中寻找宁静', hot: '2.3万' },
  { id: 2, title: '静夜思：月色与乡愁', hot: '1.8万' },
  { id: 3, title: '守株待兔的智慧与警示', hot: '1.5万' },
  { id: 4, title: '读书是最美的姿态', hot: '1.2万' },
  { id: 5, title: '那些年，我们一起读过的书', hot: '9,800' },
])

const followUpdates = ref([
  { id: 1, nickname: '书虫小李', action: '发布了新文章' },
  { id: 2, nickname: '文艺青年', action: '完成了朗读挑战' },
  { id: 3, nickname: '墨香阁主', action: '获得文学达人徽章' },
])

const topReaders = ref([
  { id: 1, nickname: '朗读达人', bestScore: 98 },
  { id: 2, nickname: '声音控', bestScore: 95 },
  { id: 3, nickname: '播音爱好者', bestScore: 93 },
])

const handleSearch = () => {
  if (!searchKeyword.value.trim()) return
  ElMessage.info(`搜索：${searchKeyword.value}`)
}

const handleCommand = (command: string) => {
  switch (command) {
    case 'profile':
      ElMessage.info('个人中心')
      break
    case 'reading':
      ElMessage.info('我的朗读')
      break
    case 'collection':
      ElMessage.info('我的收藏')
      break
    case 'badge':
      ElMessage.info('成就徽章')
      break
    case 'logout':
      userStore.logout()
      break
  }
}

const openArticle = () => {
  router.push('/article/1')
}

const openReading = () => {
  router.push('/article/1/reading')
}

const openArticleDetail = (id: number) => {
  router.push(`/article/${id}`)
}

const loadMore = () => {
  ElMessage.info('加载更多文章')
}

onMounted(() => {
  // 可以在这里请求今日文章等数据
})
</script>

<style lang="scss" scoped>
.home-page {
  min-height: 100vh;
  background: var(--color-bg);
}

/* 顶部导航 */
.home-header {
  position: sticky;
  top: 0;
  z-index: 100;
  background: var(--color-bg-card);
  border-bottom: 1px solid var(--color-border-light);
  box-shadow: var(--shadow-sm);
}

.header-content {
  max-width: var(--content-max-width);
  margin: 0 auto;
  padding: 0 var(--spacing-xl);
  height: var(--header-height);
  display: flex;
  align-items: center;
  justify-content: space-between;
}

.header-left {
  display: flex;
  align-items: center;
  gap: var(--spacing-2xl);
}

.logo {
  display: flex;
  align-items: center;
  gap: var(--spacing-sm);

  .logo-icon {
    width: 36px;
    height: 36px;
    background: linear-gradient(135deg, var(--color-primary) 0%, var(--color-primary-dark) 100%);
    color: white;
    font-size: var(--font-size-lg);
    font-weight: bold;
    border-radius: var(--radius-md);
    display: flex;
    align-items: center;
    justify-content: center;
  }

  .logo-text {
    font-size: var(--font-size-xl);
    font-weight: 600;
    color: var(--color-text-primary);
  }
}

.main-nav {
  display: flex;
  gap: var(--spacing-lg);
}

.nav-item {
  display: flex;
  align-items: center;
  gap: var(--spacing-xs);
  padding: var(--spacing-sm) var(--spacing-md);
  color: var(--color-text-secondary);
  font-size: var(--font-size-base);
  border-radius: var(--radius-md);
  transition: all var(--transition-fast);

  &:hover {
    color: var(--color-primary);
    background: var(--color-primary-bg);
  }

  &.active {
    color: var(--color-primary);
    background: var(--color-primary-bg);
    font-weight: 500;
  }
}

.header-right {
  display: flex;
  align-items: center;
  gap: var(--spacing-md);
}

.search-box {
  :deep(.search-input) {
    width: 240px;

    .el-input__wrapper {
      border-radius: var(--radius-full);
      background: var(--color-bg-secondary);
      box-shadow: none;
      border: 1px solid transparent;
      transition: all var(--transition-fast);

      &:hover,
      &:focus-within {
        border-color: var(--color-primary);
        background: var(--color-bg-card);
      }
    }
  }
}

.create-btn {
  border-radius: var(--radius-full);
}

.user-info {
  display: flex;
  align-items: center;
  gap: var(--spacing-sm);
  cursor: pointer;
  padding: var(--spacing-xs);
  border-radius: var(--radius-full);
  transition: background var(--transition-fast);

  &:hover {
    background: var(--color-bg-secondary);
  }

  .user-name {
    font-size: var(--font-size-sm);
    color: var(--color-text-primary);
  }

  .arrow-icon {
    font-size: 12px;
    color: var(--color-text-muted);
  }
}

/* 主内容区 */
.home-main {
  max-width: var(--content-max-width);
  margin: 0 auto;
  padding: var(--spacing-xl);
}

/* 英雄区域 */
.hero-section {
  display: flex;
  gap: var(--spacing-2xl);
  padding: var(--spacing-2xl);
  background: linear-gradient(135deg, var(--color-primary-bg) 0%, #E8F0EB 100%);
  border-radius: var(--radius-xl);
  margin-bottom: var(--spacing-xl);
  overflow: hidden;
  position: relative;
}

.hero-content {
  flex: 1;
  z-index: 1;
}

.hero-badge {
  display: inline-flex;
  align-items: center;
  gap: var(--spacing-sm);
  padding: var(--spacing-xs) var(--spacing-md);
  background: var(--color-bg-card);
  border-radius: var(--radius-full);
  font-size: var(--font-size-sm);
  color: var(--color-primary);
  margin-bottom: var(--spacing-lg);
  box-shadow: var(--shadow-sm);

  .badge-dot {
    width: 8px;
    height: 8px;
    background: var(--color-primary);
    border-radius: 50%;
    animation: pulse 2s infinite;
  }
}

.hero-title {
  font-size: var(--font-size-4xl);
  font-weight: 700;
  color: var(--color-text-primary);
  margin-bottom: var(--spacing-md);
  line-height: 1.3;
}

.hero-meta {
  display: flex;
  align-items: center;
  gap: var(--spacing-sm);
  color: var(--color-text-secondary);
  font-size: var(--font-size-base);
  margin-bottom: var(--spacing-xl);

  .separator {
    color: var(--color-border);
  }
}

.hero-actions {
  display: flex;
  gap: var(--spacing-md);
}

.read-btn {
  border-radius: var(--radius-full);
  padding: 12px 32px;
  font-weight: 500;

  .el-icon {
    margin-right: var(--spacing-xs);
  }
}

.listen-btn {
  border-radius: var(--radius-full);
  padding: 12px 32px;
  border-color: var(--color-primary);
  color: var(--color-primary);

  .el-icon {
    margin-right: var(--spacing-xs);
  }
}

.hero-deco {
  width: 280px;
  flex-shrink: 0;
}

.deco-card {
  background: var(--color-bg-card);
  border-radius: var(--radius-xl);
  padding: var(--spacing-xl);
  box-shadow: var(--shadow-card);
}

.deco-quote {
  font-size: var(--font-size-base);
  color: var(--color-text-secondary);
  line-height: 1.8;
  margin-bottom: var(--spacing-lg);
  padding-bottom: var(--spacing-lg);
  border-bottom: 1px dashed var(--color-border-light);

  p {
    font-style: italic;
  }
}

.deco-tags {
  display: flex;
  gap: var(--spacing-sm);
  flex-wrap: wrap;
}

/* 数据统计 */
.stats-section {
  margin-bottom: var(--spacing-xl);
}

.stats-container {
  display: flex;
  align-items: center;
  justify-content: space-around;
  padding: var(--spacing-xl);
  background: var(--color-bg-card);
  border-radius: var(--radius-xl);
  box-shadow: var(--shadow-card);
}

.stat-item {
  display: flex;
  align-items: center;
  gap: var(--spacing-md);
}

.stat-icon {
  width: 48px;
  height: 48px;
  display: flex;
  align-items: center;
  justify-content: center;
  background: var(--color-primary-bg);
  color: var(--color-primary);
  border-radius: var(--radius-lg);

  .el-icon {
    font-size: 24px;
  }

  &.accent {
    background: #FFF5E6;
    color: var(--color-accent);
  }

  &.gold {
    background: #FFF9E6;
    color: #D4A017;
  }

  &.purple {
    background: #F0E6FF;
    color: #8B5CF6;
  }
}

.stat-info {
  display: flex;
  flex-direction: column;
}

.stat-value {
  font-size: var(--font-size-2xl);
  font-weight: 700;
  color: var(--color-text-primary);
}

.stat-label {
  font-size: var(--font-size-sm);
  color: var(--color-text-muted);
}

.stat-divider {
  width: 1px;
  height: 40px;
  background: var(--color-border-light);
}

/* 快捷入口 */
.quick-actions {
  margin-bottom: var(--spacing-2xl);
}

.section-header {
  display: flex;
  align-items: center;
  justify-content: space-between;
  margin-bottom: var(--spacing-lg);
}

.section-title {
  display: flex;
  align-items: center;
  gap: var(--spacing-sm);
  font-size: var(--font-size-xl);
  font-weight: 600;
  color: var(--color-text-primary);

  .title-deco {
    width: 4px;
    height: 20px;
    background: linear-gradient(180deg, var(--color-primary) 0%, var(--color-primary-light) 100%);
    border-radius: 2px;
  }
}

.action-cards {
  display: grid;
  grid-template-columns: repeat(4, 1fr);
  gap: var(--spacing-lg);

  @media (max-width: 1024px) {
    grid-template-columns: repeat(2, 1fr);
  }

  @media (max-width: 640px) {
    grid-template-columns: 1fr;
  }
}

.action-card {
  position: relative;
  padding: var(--spacing-xl);
  background: var(--color-bg-card);
  border-radius: var(--radius-xl);
  box-shadow: var(--shadow-card);
  cursor: pointer;
  transition: all var(--transition-normal);
  overflow: hidden;

  &:hover {
    transform: translateY(-4px);
    box-shadow: var(--shadow-lg);
  }
}

.card-icon {
  width: 48px;
  height: 48px;
  display: flex;
  align-items: center;
  justify-content: center;
  background: var(--color-primary-bg);
  color: var(--color-primary);
  border-radius: var(--radius-lg);
  margin-bottom: var(--spacing-md);

  .el-icon {
    font-size: 24px;
  }
}

.card-content {
  h3 {
    font-size: var(--font-size-lg);
    font-weight: 600;
    color: var(--color-text-primary);
    margin-bottom: var(--spacing-xs);
  }

  p {
    font-size: var(--font-size-sm);
    color: var(--color-text-secondary);
    margin-bottom: var(--spacing-md);
  }
}

.card-tag {
  position: absolute;
  top: var(--spacing-md);
  right: var(--spacing-md);
  padding: 2px 8px;
  font-size: var(--font-size-xs);
  border-radius: var(--radius-sm);
  background: var(--color-primary);
  color: white;

  &.hot {
    background: var(--color-accent);
  }

  &.new {
    background: #8B5CF6;
  }
}

/* 朗读卡片特殊样式 */
.reading-card {
  .card-progress {
    display: flex;
    align-items: center;
    gap: var(--spacing-sm);
    font-size: var(--font-size-xs);
    color: var(--color-text-muted);

    :deep(.el-progress) {
      flex: 1;
    }

    .progress-text {
      color: var(--color-primary);
      font-weight: 500;
    }
  }
}

/* 计划卡片特殊样式 */
.plan-card {
  .card-icon {
    background: #FFF5E6;
    color: var(--color-accent);
  }

  .plan-stats {
    display: flex;
    gap: var(--spacing-lg);
  }

  .plan-stat {
    display: flex;
    flex-direction: column;
    align-items: center;

    .num {
      font-size: var(--font-size-2xl);
      font-weight: 700;
      color: var(--color-accent);
    }

    .label {
      font-size: var(--font-size-xs);
      color: var(--color-text-muted);
    }
  }
}

/* 创作卡片特殊样式 */
.create-card {
  .card-icon {
    background: #E6F7FF;
    color: #1890FF;
  }

  .creator-badge {
    display: inline-flex;
    align-items: center;
    gap: var(--spacing-xs);
    padding: var(--spacing-xs) var(--spacing-sm);
    background: #E6F7FF;
    color: #1890FF;
    border-radius: var(--radius-full);
    font-size: var(--font-size-xs);
  }
}

/* AI卡片特殊样式 */
.ai-card {
  .card-icon {
    background: #F0E6FF;
    color: #8B5CF6;
  }

  .ai-hint {
    display: inline-flex;
    align-items: center;
    gap: var(--spacing-xs);
    font-size: var(--font-size-xs);
    color: #8B5CF6;

    .ai-dot {
      width: 6px;
      height: 6px;
      background: #8B5CF6;
      border-radius: 50%;
      animation: pulse 2s infinite;
    }
  }
}

/* 文章列表 */
.articles-section {
  margin-bottom: var(--spacing-2xl);
}

.articles-layout {
  display: flex;
  gap: var(--spacing-xl);
}

.articles-main {
  flex: 1;
  min-width: 0;
}

.category-tabs {
  :deep(.el-tabs__header) {
    margin-bottom: 0;
  }

  :deep(.el-tabs__item) {
    font-size: var(--font-size-sm);
    padding: 0 var(--spacing-md);
    height: 32px;
    line-height: 32px;
  }

  :deep(.el-tabs__nav-wrap::after) {
    display: none;
  }
}

.article-list {
  display: flex;
  flex-direction: column;
  gap: var(--spacing-lg);
}

.article-card {
  display: flex;
  gap: var(--spacing-lg);
  padding: var(--spacing-lg);
  background: var(--color-bg-card);
  border-radius: var(--radius-xl);
  box-shadow: var(--shadow-card);
  cursor: pointer;
  transition: all var(--transition-normal);

  &:hover {
    transform: translateX(4px);
    box-shadow: var(--shadow-md);
  }
}

.article-cover {
  width: 160px;
  height: 120px;
  border-radius: var(--radius-lg);
  overflow: hidden;
  flex-shrink: 0;

  img {
    width: 100%;
    height: 100%;
    object-fit: cover;
  }
}

.article-info {
  flex: 1;
  min-width: 0;
  display: flex;
  flex-direction: column;
}

.article-header {
  display: flex;
  align-items: center;
  gap: var(--spacing-sm);
  margin-bottom: var(--spacing-sm);

  .article-time {
    font-size: var(--font-size-xs);
    color: var(--color-text-muted);
  }
}

.article-title {
  font-size: var(--font-size-lg);
  font-weight: 600;
  color: var(--color-text-primary);
  margin-bottom: var(--spacing-sm);
}

.article-summary {
  font-size: var(--font-size-sm);
  color: var(--color-text-secondary);
  line-height: 1.6;
  flex: 1;
}

.article-footer {
  display: flex;
  align-items: center;
  justify-content: space-between;
  margin-top: var(--spacing-md);
}

.article-author {
  display: flex;
  align-items: center;
  gap: var(--spacing-xs);
  font-size: var(--font-size-sm);
  color: var(--color-text-secondary);
}

.article-stats {
  display: flex;
  gap: var(--spacing-md);

  .stat {
    display: flex;
    align-items: center;
    gap: 4px;
    font-size: var(--font-size-xs);
    color: var(--color-text-muted);

    .el-icon {
      font-size: 14px;
    }
  }
}

.load-more {
  text-align: center;
  margin-top: var(--spacing-xl);
}

/* 侧边栏 */
.articles-sidebar {
  width: 320px;
  flex-shrink: 0;
  display: flex;
  flex-direction: column;
  gap: var(--spacing-lg);
}

.sidebar-card {
  background: var(--color-bg-card);
  border-radius: var(--radius-xl);
  padding: var(--spacing-lg);
  box-shadow: var(--shadow-card);
}

.card-header {
  display: flex;
  align-items: center;
  justify-content: space-between;
  margin-bottom: var(--spacing-md);

  h3 {
    display: flex;
    align-items: center;
    gap: var(--spacing-xs);
    font-size: var(--font-size-base);
    font-weight: 600;
    color: var(--color-text-primary);

    .el-icon {
      color: var(--color-primary);
    }
  }
}

/* 排行榜 */
.ranking-card {
  .card-header {
    flex-wrap: wrap;
    gap: var(--spacing-sm);

    h3 {
      width: 100%;
    }
  }
}

.ranking-tabs {
  :deep(.el-tabs__header) {
    margin-bottom: var(--spacing-md);
  }

  :deep(.el-tabs__item) {
    font-size: var(--font-size-sm);
    padding: 0 var(--spacing-sm);
    height: 28px;
    line-height: 28px;
  }

  :deep(.el-tabs__nav-wrap::after) {
    display: none;
  }
}

.ranking-list {
  display: flex;
  flex-direction: column;
  gap: var(--spacing-sm);
}

.ranking-item {
  display: flex;
  align-items: center;
  gap: var(--spacing-md);
  padding: var(--spacing-sm);
  border-radius: var(--radius-md);
  cursor: pointer;
  transition: background var(--transition-fast);

  &:hover {
    background: var(--color-bg-secondary);
  }
}

.rank-num {
  width: 20px;
  height: 20px;
  display: flex;
  align-items: center;
  justify-content: center;
  font-size: var(--font-size-xs);
  font-weight: 600;
  color: var(--color-text-muted);
  border-radius: var(--radius-sm);

  &.top {
    background: var(--color-primary);
    color: white;
  }
}

.rank-info {
  flex: 1;
  min-width: 0;
}

.rank-title {
  display: block;
  font-size: var(--font-size-sm);
  color: var(--color-text-primary);
}

.rank-meta {
  display: flex;
  align-items: center;
  gap: 4px;
  font-size: var(--font-size-xs);
  color: var(--color-text-muted);

  .el-icon {
    font-size: 12px;
  }
}

.hot-tag,
.new-tag,
.top-tag {
  padding: 2px 6px;
  font-size: 10px;
  border-radius: var(--radius-sm);
}

.hot-tag {
  background: #FF4D4F;
  color: white;
}

.new-tag {
  background: #52C41A;
  color: white;
}

.top-tag {
  background: var(--color-accent);
  color: white;
}

/* 关注动态 */
.follow-list {
  display: flex;
  flex-direction: column;
  gap: var(--spacing-md);
}

.follow-item {
  display: flex;
  align-items: center;
  gap: var(--spacing-sm);
  padding: var(--spacing-xs);
  border-radius: var(--radius-md);

  .follow-info {
    flex: 1;
    min-width: 0;
    display: flex;
    flex-direction: column;
  }

  .follow-name {
    font-size: var(--font-size-sm);
    color: var(--color-text-primary);
    font-weight: 500;
  }

  .follow-action {
    font-size: var(--font-size-xs);
    color: var(--color-text-muted);
  }
}

/* 朗读高手 */
.reader-list {
  display: flex;
  flex-direction: column;
  gap: var(--spacing-md);
}

.reader-item {
  display: flex;
  align-items: center;
  gap: var(--spacing-sm);
}

.reader-rank {
  width: 20px;
  height: 20px;
  display: flex;
  align-items: center;
  justify-content: center;
  font-size: var(--font-size-xs);
  font-weight: 600;
  color: var(--color-text-muted);

  &.top {
    color: var(--color-accent);
    font-weight: 700;
  }
}

.reader-info {
  flex: 1;
  display: flex;
  flex-direction: column;

  .reader-name {
    font-size: var(--font-size-sm);
    color: var(--color-text-primary);
    font-weight: 500;
  }

  .reader-score {
    display: flex;
    align-items: center;
    gap: 4px;
    font-size: var(--font-size-xs);
    color: var(--color-accent);

    .el-icon {
      font-size: 12px;
    }
  }
}

/* 页脚 */
.home-footer {
  background: var(--color-bg-secondary);
  padding: var(--spacing-3xl) var(--spacing-xl) var(--spacing-xl);
  margin-top: var(--spacing-2xl);
}

.footer-content {
  max-width: var(--content-max-width);
  margin: 0 auto;
  display: flex;
  justify-content: space-between;
  padding-bottom: var(--spacing-2xl);
  border-bottom: 1px solid var(--color-border-light);
}

.footer-brand {
  .logo-text {
    font-size: var(--font-size-xl);
    font-weight: 600;
    color: var(--color-text-primary);
  }

  .footer-slogan {
    font-size: var(--font-size-sm);
    color: var(--color-text-muted);
    margin-top: var(--spacing-xs);
  }
}

.footer-links {
  display: flex;
  gap: var(--spacing-3xl);
}

.link-group {
  h4 {
    font-size: var(--font-size-sm);
    font-weight: 600;
    color: var(--color-text-primary);
    margin-bottom: var(--spacing-md);
  }

  a {
    display: block;
    font-size: var(--font-size-sm);
    color: var(--color-text-secondary);
    margin-bottom: var(--spacing-sm);

    &:hover {
      color: var(--color-primary);
    }
  }
}

.footer-qrcode {
  .qrcode-box {
    display: flex;
    flex-direction: column;
    align-items: center;
    gap: var(--spacing-sm);

    .qrcode-placeholder {
      width: 100px;
      height: 100px;
      background: var(--color-border);
      border-radius: var(--radius-md);
    }

    span {
      font-size: var(--font-size-sm);
      color: var(--color-text-muted);
    }
  }
}

.footer-bottom {
  max-width: var(--content-max-width);
  margin: 0 auto;
  padding-top: var(--spacing-lg);
  text-align: center;

  p {
    font-size: var(--font-size-sm);
    color: var(--color-text-muted);
  }
}

/* 动画 */
@keyframes pulse {
  0%, 100% {
    opacity: 1;
  }
  50% {
    opacity: 0.5;
  }
}

/* 响应式 */
@media (max-width: 768px) {
  .hero-section {
    flex-direction: column;
  }

  .hero-deco {
    width: 100%;
  }

  .hero-actions {
    flex-direction: column;
  }

  .articles-layout {
    flex-direction: column;
  }

  .articles-sidebar {
    width: 100%;
  }

  .footer-content {
    flex-direction: column;
    gap: var(--spacing-xl);
  }

  .footer-links {
    flex-wrap: wrap;
    gap: var(--spacing-xl);
  }
}
</style>
