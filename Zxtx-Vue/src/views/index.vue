<template>
  <div class="app-container home">
    <div class="background-stars"></div>
    <el-row :gutter="20" class="content-section">
      <el-col :sm="24" :lg="12" class="welcome-section">
        <div class="logo-container">
          <div class="earth-globe"></div>
        </div>
        <h2 class="system-title">智游天下管理系统</h2>
        <p class="description">
          基于人工智能与大数据分析的新一代智慧旅游管理平台，致力于为全球旅游行业提供智能化解决方案。
          通过先进的数据分析技术和AI算法，实现旅游资源的智能调度与游客体验的个性化推荐。
        </p>
        <p class="version-info">
          <b>当前版本:</b> <span>v{{ version }}</span>
        </p>
        <p>
          <el-tag type="success" class="status-tag">🚀 智能驱动</el-tag>
          <el-tag type="warning" class="status-tag">🌍 全球覆盖</el-tag>
          <el-tag type="primary" class="status-tag">🔒 安全可靠</el-tag>
        </p>
        <p class="action-buttons">
          <el-button
            type="primary"
            size="medium"
            icon="el-icon-discover"
            plain
            @click="goTarget('https://github.com')"
            class="action-btn"
          >
            访问GitHub
          </el-button>
          <el-button
            type="info"
            size="medium"
            icon="el-icon-monitor"
            plain
            @click="goTarget('http://travelai.vip')"
            class="action-btn"
          >
            官方网站
          </el-button>
        </p>
      </el-col>

      <el-col :sm="24" :lg="12" class="tech-stack">
        <el-row>
          <el-col :span="12">
            <h2 class="section-title">核心技术架构</h2>
          </el-col>
        </el-row>
        <el-row>
          <el-col :span="12">
            <h4 class="tech-category">后端技术</h4>
            <ul class="tech-list">
              <li v-for="(item, index) in backendTech" :key="index" class="tech-item">
                {{ item }}
              </li>
            </ul>
          </el-col>
          <el-col :span="12">
            <h4 class="tech-category">前端技术</h4>
            <ul class="tech-list">
              <li v-for="(item, index) in frontendTech" :key="index" class="tech-item">
                {{ item }}
              </li>
            </ul>
          </el-col>
        </el-row>
      </el-col>
    </el-row>

    <el-divider class="divider-line" />

    <el-row :gutter="20" class="info-section">
      <el-col :xs="24" :sm="24" :md="12" :lg="8">
        <el-card class="info-card contact-card">
          <div slot="header" class="card-header">
            <i class="el-icon-phone-outline contact-icon"></i>
            <span>联系我们</span>
          </div>
          <div class="card-body">
            <p>
              <i class="el-icon-office-building"></i> 官网：
              <el-link href="http://www.travelai.vip" target="_blank">
                www.travelai.vip
              </el-link>
            </p>
            <p>
              <i class="el-icon-chat-dot-round"></i> 微信客服：
              <a href="javascript:;" class="contact-link">@TravelAI_Support</a>
            </p>
            <p>
              <i class="el-icon-message"></i> 邮箱支持：
              <a href="mailto:support@travelai.vip" class="contact-link">
                support@travelai.vip
              </a>
            </p>
            <p>
              <i class="el-icon-service"></i> 技术支持：
              <a href="mailto:tech@travelai.vip" class="contact-link">
                tech@travelai.vip
              </a>
            </p>
          </div>
        </el-card>
      </el-col>

      <el-col :xs="24" :sm="24" :md="12" :lg="8">
        <el-card class="info-card update-card">
          <div slot="header" class="card-header">
            <i class="el-icon-time update-icon"></i>
            <span>版本更新日志</span>
          </div>
          <el-collapse accordion>
            <el-collapse-item title="v3.9.0 - 智慧旅游新时代">
              <ol class="update-list">
                <li>新增AI智能路线规划引擎</li>
                <li>优化景区人流预测算法</li>
                <li>集成AR实景导航功能</li>
                <li>支持多语言智能翻译</li>
                <li>新增游客行为分析模块</li>
                <li>升级大数据处理能力</li>
                <li>优化移动端用户体验</li>
              </ol>
            </el-collapse-item>
            <el-collapse-item title="v3.8.0 - 全球化布局">
              <ol class="update-list">
                <li>支持全球200+国家地区数据接入</li>
                <li>新增实时汇率转换功能</li>
                <li>优化多时区处理机制</li>
                <li>增强跨境支付集成</li>
                <li>完善签证政策数据库</li>
                <li>新增疫情安全等级评估</li>
              </ol>
            </el-collapse-item>
            <el-collapse-item title="v3.7.0 - 初代版本发布">
              <ol class="update-list">
                <li>智游天下管理系统正式上线</li>
                <li>核心旅游数据管理功能</li>
                <li>基础用户权限控制系统</li>
                <li>初步集成第三方API接口</li>
                <li>基础数据分析报表功能</li>
              </ol>
            </el-collapse-item>
          </el-collapse>
        </el-card>
      </el-col>

      <el-col :xs="24" :sm="24" :md="12" :lg="8">
        <el-card class="info-card feature-card">
          <div slot="header" class="card-header">
            <i class="el-icon-star-off feature-icon"></i>
            <span>核心功能特色</span>
          </div>
          <div class="card-body features">
            <div class="feature-item">
              <i class="el-icon-magic-stick"></i>
              <div>
                <h4>智能推荐</h4>
                <p>基于AI算法的个性化旅游路线推荐</p>
              </div>
            </div>
            <div class="feature-item">
              <i class="el-icon-data-analysis"></i>
              <div>
                <h4>数据分析</h4>
                <p>深度挖掘旅游数据价值</p>
              </div>
            </div>
            <div class="feature-item">
              <i class="el-icon-mobile"></i>
              <div>
                <h4>移动互联</h4>
                <p>全平台无缝衔接体验</p>
              </div>
            </div>
            <div class="feature-item">
              <i class="el-icon-lock"></i>
              <div>
                <h4>安全保障</h4>
                <p>全方位数据保护机制</p>
              </div>
            </div>
          </div>
        </el-card>
      </el-col>
    </el-row>
  </div>
</template>

<script>
export default {
  name: "Index",
  data() {
    return {
      // 版本号
      version: "3.9.0",
      // 后端技术栈
      backendTech: [
        "SpringBoot",
        "Spring Security",
        "JWT",
        "MyBatis Plus",
        "Redis",
        "Elasticsearch",
        "Kafka",
        "AI Recommendation Engine"
      ],
      // 前端技术栈
      frontendTech: [
        "Vue",
        "Vuex",
        "Element-ui",
        "ECharts",
        "Three.js",
        "WebGL",
        "AR.js",
        "Axios"
      ]
    }
  },
  methods: {
    goTarget(href) {
      window.open(href, "_blank")
    }
  }
}
</script>

<style scoped lang="scss">
.home {
  position: relative;
  min-height: 100vh;
  background: linear-gradient(135deg, #0f2027, #203a43, #2c5364);
  color: #e0e0ff;
  overflow-x: hidden;
  font-family: 'Segoe UI', Tahoma, Geneva, Verdana, sans-serif;

  // 星空背景动画
  .background-stars {
    position: absolute;
    top: 0;
    left: 0;
    width: 100%;
    height: 100%;
    background-image:
      radial-gradient(2px 2px at 25px 50px, #fff, transparent),
      radial-gradient(2px 2px at 75px 25px, rgba(255,255,255,0.8), transparent),
      radial-gradient(1px 1px at 125px 75px, #aef, transparent),
      radial-gradient(1px 1px at 175px 30px, rgba(170, 238, 255, 0.6), transparent),
      radial-gradient(2px 2px at 225px 80px, #ddf, transparent);
    background-repeat: repeat;
    background-size: 250px 150px;
    animation: sparkle 4s linear infinite;
    opacity: 0.4;
    z-index: 0;
  }

  @keyframes sparkle {
    from { transform: translateY(0); }
    to { transform: translateY(-100px); }
  }

  // 内容区域
  .content-section {
    position: relative;
    z-index: 1;
    padding: 40px 20px;
  }

  // 欢迎区域
  .welcome-section {
    padding: 20px 40px;

    .logo-container {
      display: flex;
      justify-content: center;
      margin-bottom: 20px;

      .earth-globe {
        width: 120px;
        height: 120px;
        border-radius: 50%;
        background: radial-gradient(circle at 30% 30%, #4facfe, #00f2fe);
        box-shadow: 0 0 40px rgba(79, 172, 254, 0.6);
        animation: earthRotate 20s linear infinite, float 4s ease-in-out infinite;
        position: relative;
        overflow: hidden;

        &::before {
          content: "";
          position: absolute;
          top: 20%;
          left: 15%;
          width: 40%;
          height: 30%;
          background: rgba(30, 80, 50, 0.7);
          border-radius: 50%;
          transform: rotate(30deg);
        }

        &::after {
          content: "";
          position: absolute;
          top: 50%;
          left: 60%;
          width: 25%;
          height: 20%;
          background: rgba(30, 80, 50, 0.7);
          border-radius: 50%;
          transform: rotate(-20deg);
        }
      }
    }

    @keyframes earthRotate {
      0% { background: radial-gradient(circle at 30% 30%, #4facfe, #00f2fe); }
      25% { background: radial-gradient(circle at 40% 40%, #4facfe, #00f2fe); }
      50% { background: radial-gradient(circle at 50% 50%, #4facfe, #00f2fe); }
      75% { background: radial-gradient(circle at 40% 40%, #4facfe, #00f2fe); }
      100% { background: radial-gradient(circle at 30% 30%, #4facfe, #00f2fe); }
    }

    @keyframes float {
      0% { transform: translateY(0px); }
      50% { transform: translateY(-15px); }
      100% { transform: translateY(0px); }
    }

    .system-title {
      font-size: 32px;
      font-weight: 700;
      color: #00f2fe;
      text-align: center;
      margin: 20px 0;
      text-shadow: 0 0 15px rgba(0, 242, 254, 0.7);
      font-family: 'Orbitron', sans-serif;
    }

    .description {
      font-size: 16px;
      line-height: 1.6;
      color: #c0c0ff;
      text-align: center;
      max-width: 600px;
      margin: 0 auto 25px;
    }

    .version-info {
      text-align: center;
      font-size: 18px;
      margin: 20px 0;

      b {
        color: #4facfe;
      }

      span {
        color: #00f2fe;
        font-weight: bold;
      }
    }

    .status-tag {
      margin: 5px 8px;
      font-weight: bold;
    }

    .action-buttons {
      text-align: center;
      margin-top: 30px;

      .action-btn {
        margin: 0 10px;
        background: rgba(0, 0, 0, 0.3);
        border: 1px solid #00f2fe;
        color: #00f2fe;

        &:hover {
          background: rgba(0, 242, 254, 0.2);
          box-shadow: 0 0 15px rgba(0, 242, 254, 0.5);
        }
      }
    }
  }

  // 技术栈区域
  .tech-stack {
    padding: 20px 40px;

    .section-title {
      font-size: 26px;
      color: #00f2fe;
      margin-bottom: 25px;
      text-shadow: 0 0 10px rgba(0, 242, 254, 0.5);
      font-family: 'Orbitron', sans-serif;
    }

    .tech-category {
      color: #4facfe;
      font-size: 20px;
      margin-bottom: 15px;
      border-bottom: 1px solid rgba(79, 172, 254, 0.3);
      padding-bottom: 8px;
    }

    .tech-list {
      list-style: none;
      padding: 0;

      .tech-item {
        padding: 8px 0;
        color: #c0c0ff;
        position: relative;
        padding-left: 20px;

        &::before {
          content: "▹";
          color: #00f2fe;
          position: absolute;
          left: 0;
          top: 8px;
        }
      }
    }
  }

  // 分割线
  .divider-line {
    background: linear-gradient(to right, transparent, #00f2fe, transparent);
    height: 2px;
    margin: 30px 0;
    border: none;
  }

  // 信息区域
  .info-section {
    position: relative;
    z-index: 1;
    padding: 0 20px 40px;

    .info-card {
      background: rgba(15, 32, 39, 0.7);
      border: 1px solid rgba(0, 242, 254, 0.3);
      border-radius: 10px;
      backdrop-filter: blur(10px);
      color: #e0e0ff;
      box-shadow: 0 8px 32px rgba(0, 242, 254, 0.1);

      &:hover {
        border-color: rgba(0, 242, 254, 0.6);
        box-shadow: 0 0 20px rgba(0, 242, 254, 0.3);
      }

      .card-header {
        background: rgba(0, 242, 254, 0.1);
        border-bottom: 1px solid rgba(0, 242, 254, 0.2);
        color: #00f2fe;
        font-weight: bold;
        font-size: 18px;
        padding: 15px;

        i {
          margin-right: 10px;
        }
      }

      .card-body {
        padding: 20px;

        p {
          margin: 12px 0;
          display: flex;
          align-items: center;

          i {
            color: #4facfe;
            margin-right: 10px;
            width: 20px;
          }

          .contact-link {
            color: #00f2fe;
            text-decoration: none;

            &:hover {
              text-decoration: underline;
              text-shadow: 0 0 8px rgba(0, 242, 254, 0.7);
            }
          }
        }
      }
    }

    // 联系卡片
    .contact-card {
      .contact-icon {
        color: #4facfe;
      }
    }

    // 更新卡片
    .update-card {
      .update-icon {
        color: #ff6b6b;
      }

      .update-list {
        padding-left: 20px;

        li {
          margin: 8px 0;
          color: #c0c0ff;

          &::marker {
            color: #00f2fe;
          }
        }
      }
    }

    // 功能卡片
    .feature-card {
      .feature-icon {
        color: #ffd166;
      }

      .features {
        .feature-item {
          display: flex;
          align-items: flex-start;
          margin-bottom: 20px;
          padding: 15px;
          border-radius: 8px;
          background: rgba(0, 242, 254, 0.05);
          transition: all 0.3s ease;

          &:hover {
            background: rgba(0, 242, 254, 0.1);
            transform: translateY(-3px);
            box-shadow: 0 5px 15px rgba(0, 242, 254, 0.2);
          }

          i {
            font-size: 24px;
            color: #00f2fe;
            margin-right: 15px;
            margin-top: 5px;
          }

          h4 {
            color: #00f2fe;
            margin: 0 0 5px 0;
            font-size: 18px;
          }

          p {
            color: #c0c0ff;
            margin: 0;
            font-size: 14px;
            line-height: 1.4;
          }
        }
      }
    }
  }

  // 响应式设计
  @media (max-width: 768px) {
    .welcome-section, .tech-stack {
      padding: 20px;
    }

    .system-title {
      font-size: 26px;
    }

    .description {
      font-size: 14px;
    }

    .tech-stack {
      .tech-category {
        font-size: 18px;
      }
    }
  }
}
</style>
