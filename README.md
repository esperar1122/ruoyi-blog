<p align="center">
	<img alt="logo" src="ruoyi-ui/public/favicon.ico">
</p>
<h1 align="center" style="margin: 30px 0 30px; font-weight: bold;">RuoYi Blog - 无Redis版本</h1>
<h4 align="center">基于RuoYi-Vue平台开发的轻量级博客系统（零Redis依赖）</h4>
<p align="center">
	<a target="_blank" href="https://github.com/esperar1122/ruoyi-blog">
		<img src="https://img.shields.io/badge/platform-Vue-2.6-green" alt="Vue">
	</a>
	<a target="_blank" href="https://github.com/esperar1122/ruoyi-blog">
		<img src="https://img.shields.io/badge/platform-Spring%20Boot-2.5-brightgreen" alt="Spring Boot">
	</a>
	<a target="_blank" href="https://github.com/esperar1122/ruoyi-blog">
		<img src="https://img.shields.io/badge/database-MySQL-5.7+-blue" alt="MySQL">
	</a>
	<a target="_blank" href="https://github.com/esperar1122/ruoyi-blog">
		<img src="https://img.shields.io/badge/license-MIT-yellow" alt="License">
	</a>
</p>

## 🌟 项目特色

### ✨ **零Redis依赖**
- 🚫 **完全移除Redis依赖** - 无需安装和配置Redis服务器
- 💾 **内置缓存替代** - 使用Spring Boot内置缓存和自定义内存缓存
- ⚡ **快速启动** - 大幅简化部署流程和资源需求

### 🎯 **简化认证**
- 📝 **无验证码登录** - 移除验证码功能，简化用户认证流程
- 🔐 **JWT令牌认证** - 使用内存存储用户会话信息
- 🛡️ **安全可靠** - 保留完整的安全校验机制

### 📚 **完整博客功能**
- 📖 **内容管理** - 支持文章、随笔、分类、标签管理
- 💬 **互动功能** - 评论、留言系统完整支持
- 🖋️ **多编辑器** - Markdown、富文本编辑器支持
- 📱 **响应式设计** - 支持移动端访问

## 📋 系统需求

### 后端环境
- **JDK** >= 1.8 (推荐 17+)
- **MySQL** >= 5.7
- **Maven** >= 3.0

### 前端环境
- **Node.js** >= 14
- **npm** >= 6.0

## 🛠️ 技术架构

### 后端技术栈
- **Spring Boot 2.5.6** - 核心框架
- **Spring Security** - 安全认证
- **MyBatis** - 数据持久层
- **Druid** - 数据库连接池
- **JWT** - 无状态认证
- **Spring Cache** - 内置缓存框架

### 前端技术栈
- **Vue 2.6.x** - 渐进式JavaScript框架
- **Element UI 2.15.x** - UI组件库
- **Axios** - HTTP请求库
- **Vuex** - 状态管理

## 🚀 快速开始

### 1. 后端启动
```bash
# 进入后端项目
cd ruoyi-admin

# 修改数据库连接配置 (application-druid.yml)
# 启动应用
mvn spring-boot:run
```

### 2. 前端启动
```bash
# 进入前端项目
cd ruoyi-ui

# 安装依赖
npm install

# 启动开发服务器
npm run dev
```

### 5. 访问系统
- 前端访问地址：http://localhost:80
- 后端API地址：http://localhost:13601

**默认账号**：`admin / admin123`

## 📦 项目结构

```
ruoyi-vue-blog/
├── ruoyi-admin/           # 后端主应用
├── ruoyi-framework/       # 核心框架
├── ruoyi-system/         # 系统模块
├── ruoyi-common/         # 通用模块
├── ruoyi-generator/       # 代码生成器
├── ruoyi-quartz/         # 定时任务
├── ruoyi-cms/            # CMS博客模块
└── ruoyi-ui/             # 前端项目
    ├── src/
    │   ├── api/          # API接口
    │   ├── assets/       # 静态资源
    │   ├── components/   # 公共组件
    │   ├── views/        # 页面组件
    │   ├── store/        # Vuex状态管理
    │   └── utils/        # 工具类
    └── public/           # 公共文件
```

## 🎯 核心功能

### 系统管理
- 👥 **用户管理** - 系统用户管理及角色分配
- 🏢 **部门管理** - 组织架构管理
- 🔑 **权限管理** - 菜单权限和按钮权限控制
- 📊 **字典管理** - 系统字典数据维护

### 博客功能
- 📝 **文章管理** - 博客文章创建、编辑、发布
- ✍️ **随笔管理** - 随笔内容管理
- 🏷️ **分类标签** - 分类和标签管理
- 💬 **评论留言** - 用户评论和留言管理

### 系统监控
- 📈 **操作日志** - 用户操作记录
- 🔍 **登录日志** - 登录历史查询
- ⏰ **定时任务** - 系统定时任务管理
- 📊 **系统监控** - 系统运行状态监控

## 🔧 配置说明

### 数据库配置
修改 `ruoyi-admin/src/main/resources/application-druid.yml`：

```yaml
spring:
  datasource:
    druid:
      master:
        url: jdbc:mysql://localhost:3306/blog?useUnicode=true&characterEncoding=utf8&zeroDateTimeBehavior=convertToNull&useSSL=true&serverTimezone=GMT%2B8
        username: root
        password: your_password
```

### 缓存配置
系统使用Spring Boot内置缓存，无需额外配置。

### 文件存储配置
修改 `ruoyi-admin/src/main/resources/application.yml`：

```yaml
ruoyi:
  # 文件路径 示例
  profile: /data/upload
```

## 📸 界面展示

<table>
    <tr>
        <td><img src="ruoyi-ui/public/systemImg/首页.png" alt="首页"/></td>
        <td><img src="ruoyi-ui/public/systemImg/随笔.png" alt="随笔管理"/></td>
    </tr>
    <tr>
        <td><img src="ruoyi-ui/public/systemImg/留言.jpg" alt="留言管理"/></td>
        <td><img src="ruoyi-ui/public/systemImg/文档首页.png" alt="文档首页"/></td>
    </tr>
    <tr>
        <td><img src="ruoyi-ui/public/systemImg/文档详情.png" alt="文档详情"/></td>
        <td><img src="ruoyi-ui/public/systemImg/博客详情.png" alt="博客详情"/></td>
    </tr>
    <tr>
        <td><img src="ruoyi-ui/public/systemImg/评论.png" alt="评论管理"/></td>
        <td><img src="ruoyi-ui/public/systemImg/文章管理.png" alt="文章管理"/></td>
    </tr>
</table>

## 🚀 部署说明

### 开发环境部署
1. **数据库**：MySQL 5.7+
2. **Java**：JDK 1.8+
3. **构建**：`mvn clean package`
4. **运行**：`java -jar ruoyi-admin.jar`

### 生产环境部署
1. 修改生产环境配置
2. 打包前端：`npm run build:prod`
3. 打包后端：`mvn clean package`
4. 部署到服务器

## 🤝 贡献指南

1. Fork 本仓库
2. 创建特性分支 (`git checkout -b feature/AmazingFeature`)
3. 提交更改 (`git commit -m 'Add some AmazingFeature'`)
4. 推送到分支 (`git push origin feature/AmazingFeature`)
5. 创建 Pull Request

## 📄 开源协议

本项目采用 [MIT License](LICENSE) 开源协议。

## 📝 更新日志

### v3.8.0 (2025-12-20)
- ✅ **修复线程池问题** - 优化AsyncManager线程池关闭机制，解决应用关闭时的任务拒绝异常
- 🔧 **更新端口配置** - 后端端口调整为13601，前端代理配置同步更新
- ⚡ **性能优化** - 改进异步任务管理，提升系统稳定性
- 📦 **依赖更新** - 更新Spring Boot到2.5.6版本

### v3.7.0 (2024-01-01)
- 🚫 **移除Redis依赖** - 完全移除Redis依赖，使用内置缓存替代
- 🔓 **简化认证** - 移除验证码，简化用户登录流程
- 📚 **CMS博客功能** - 完整的博客内容管理系统
- 🛠️ **代码优化** - 优化代码结构，提升可维护性

## 🙏 致谢

- [RuoYi-Vue](https://gitee.com/y_project/RuoYi-Vue) - 优秀的基础框架
- [Spring Boot](https://spring.io/projects/spring-boot) - 强大的Java框架
- [Vue.js](https://vuejs.org/) - 渐进式JavaScript框架
- [Element UI](https://element.eleme.io/) - 优秀的Vue组件库

## 💬 联系方式

- 项目地址：https://github.com/esperar1122/ruoyi-blog
- 问题反馈：[Issues](https://github.com/esperar1122/ruoyi-blog/issues)

---

**🌟 如果这个项目对你有帮助，请给个Star支持一下！**
