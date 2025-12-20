# 🚀 RuoYi Blog 系统启动指南

基于 RuoYi 框架的博客管理系统，采用前后端分离架构。本指南将帮助您快速启动和运行系统。

## 📋 系统要求

### 后端环境要求
- **Java**: JDK 1.8+
- **Maven**: 3.6+
- **MySQL**: 5.7+ 或 8.0+
- **操作系统**: Windows/Linux/Mac

### 前端环境要求
- **Node.js**: 12+ (推荐 14+)
- **npm**: 6+ 或 yarn 1.16+

---

## 🗄️ 第一步：数据库配置

### 1.1 创建数据库
```sql
CREATE DATABASE blog DEFAULT CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci;
```

### 1.2 导入初始化数据
执行项目根目录下的SQL文件：
```bash
mysql -u root -p blog < sql/ruoyi-vue-blog_20230606.sql
```

### 1.3 修改数据库连接配置
编辑 `ruoyi-admin/src/main/resources/application-druid.yml`：

```yaml
spring:
    datasource:
        druid:
            master:
                url: jdbc:mysql://localhost:3306/blog?useUnicode=true&characterEncoding=utf8&zeroDateTimeBehavior=convertToNull&useSSL=true&serverTimezone=GMT%2B8
                username: root          # 修改为您的数据库用户名
                password: 123456        # 修改为您的数据库密码
```

---

## ⚙️ 第二步：后端启动

### 2.1 安装依赖并编译项目
在项目根目录执行：
```bash
# 清理并编译项目
mvn clean install

# 或者跳过测试
mvn clean install -DskipTests
```

### 2.2 修改文件上传路径（可选）
编辑 `ruoyi-admin/src/main/resources/application.yml`：

```yaml
ruoyi:
  # 文件路径 (根据系统修改)
  # Windows: D:/ruoyi/uploadPath
  # Linux: /home/ruoyi/uploadPath
  # Mac: /Users/yourname/ruoyi/uploadPath
  profile: D:/ruoyi/uploadPath
```

### 2.3 启动后端服务

#### 方式一：使用IDE启动
1. 在IDE中打开项目
2. 找到启动类：`ruoyi-admin/src/main/java/com/ruoyi/RuoYiApplication.java`
3. 右键运行 `main` 方法

#### 方式二：使用命令行启动
```bash
# 进入项目根目录
cd E:\文档\pbl\PBL5 -ruoyi\ruoyi-blog

# 启动服务
mvn spring-boot:run -pl ruoyi-admin
```

#### 方式三：运行jar包启动
```bash
# 先打包
mvn clean package -DskipTests

# 运行jar包
java -jar ruoyi-admin/target/ruoyi-admin.jar
```

### 2.4 验证后端启动
访问以下URL验证：
- **API文档**: http://localhost:8080/swagger-ui.html
- **健康检查**: http://localhost:8080/actuator/health

看到启动成功的ASCII艺术图案表示后端启动成功：
```
(♥◠‿◠)ﾉﾞ  若依启动成功   ლ(´ڡ`ლ)ﾞ
 .-------.       ____     __
 |  _ _   \      \   \   /  /
 | ( ' )  |       \  _. /  '
 |(_ o _) /        _( )_ .'
 | (_,_).' __  ___(_ o _)'
 |  ||\ \  |  ||   |(_,_)'
 |  | \ `'   /|   `-'  /
 |  |  \    /  \      /
 ''-'   `'-'    `-..-'
```

---

## 🎨 第三步：前端启动

### 3.1 安装依赖
进入前端目录：
```bash
cd ruoyi-ui

# 使用npm安装依赖
npm install

# 或者使用yarn安装
yarn install
```

### 3.2 配置API地址
编辑 `ruoyi-ui/.env.development`：
```env
# 开发环境
VUE_APP_TITLE = 若依管理系统
VUE_APP_BASE_API = '/dev-api'
```

前端会自动通过代理转发到后端服务。

### 3.3 启动前端开发服务器
```bash
# 开发模式启动
npm run dev

# 或者使用yarn
yarn dev
```

### 3.4 前端启动验证
- **开发服务器**: http://localhost:80
- **代理配置**: 前端会自动将 `/dev-api/*` 请求代理到 `http://localhost:8080`

---

## 🔧 常见问题解决

### 问题1：端口被占用
```bash
# 查看端口占用
Windows: netstat -ano | findstr 8080
Linux/Mac: lsof -i :8080

# 修改后端端口：编辑 application.yml
server:
  port: 8081  # 修改为其他端口

# 修改前端端口
# 方法1：命令行指定
npm run dev -- --port 81

# 方法2：编辑 vue.config.js
const port = process.env.port || 81
```

### 问题2：数据库连接失败
1. 确认MySQL服务已启动
2. 检查数据库连接信息是否正确
3. 确认数据库`blog`已创建
4. 检查数据库用户权限

### 问题3：前端依赖安装失败
```bash
# 清除npm缓存
npm cache clean --force

# 删除node_modules重新安装
rm -rf node_modules
npm install

# 或使用淘宝镜像
npm config set registry https://registry.npmmirror.com
```

### 问题4：Maven编译失败
```bash
# 检查Java版本
java -version

# 检查Maven版本
mvn -version

# 强制更新依赖
mvn clean install -U
```

---

## 📝 默认账号信息

### 管理员账号
- **用户名**: admin
- **密码**: admin123

### 测试账号
- **用户名**: ry
- **密码**: admin123

---

## 🌐 访问地址

### 开发环境
- **前端访问**: http://localhost:80
- **后端API**: http://localhost:8080
- **API文档**: http://localhost:8080/swagger-ui.html

### 生产部署
- **前端**: 构建后部署到nginx等Web服务器
- **后端**: 部署jar包到服务器运行

---

## 📚 项目结构说明

```
ruoyi-blog/
├── ruoyi-admin/           # 后端启动模块
├── ruoyi-cms/            # 博客CMS模块
├── ruoyi-common/         # 通用工具模块
├── ruoyi-framework/      # 框架核心模块
├── ruoyi-generator/      # 代码生成模块
├── ruoyi-quartz/         # 定时任务模块
├── ruoyi-system/         # 系统管理模块
├── ruoyi-ui/             # 前端Vue项目
├── sql/                  # 数据库初始化脚本
└── pom.xml              # Maven父项目配置
```

---

## 🎯 下一步

启动成功后，您可以：

1. **访问管理后台**: http://localhost:80
2. **查看API文档**: http://localhost:8080/swagger-ui.html
3. **开始博客管理**: 创建分类、标签、发布文章
4. **自定义配置**: 修改数据库连接、文件上传路径等
5. **开发新功能**: 参考现有模块开发新业务功能

## 🤝 获取帮助

如果遇到问题：
1. 检查本指南的常见问题部分
2. 查看控制台错误日志
3. 确认环境配置是否正确
4. 参考RuoYi官方文档

---

**🎉 恭喜！您的RuoYi博客系统已经成功启动！**