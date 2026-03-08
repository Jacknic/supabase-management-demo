# Android 产品管理应用

一个基于 Jetpack Compose 构建的现代化 Android 产品管理应用，使用 Supabase 作为后端服务。

## 功能特性

- 📱 **产品管理**
  - 产品列表展示
  - 添加新产品
  - 编辑产品信息
  - 删除产品（滑动删除）
  - 产品图片上传和管理

- 🔐 **用户认证**
  - 邮箱密码登录
  - 邮箱密码注册
  - Google 第三方登录
  - 魔法链接登录（OAuth）

- 🎨 **现代化 UI**
  - Material Design 3 设计风格
  - Jetpack Compose 声明式 UI
  - 流畅的页面导航
  - 响应式布局

- 💾 **数据存储**
  - Supabase PostgreSQL 数据库
  - Supabase Storage 图片存储
  - 行级安全（RLS）保护

## 技术栈

### 前端
- **Kotlin** - 主要开发语言
- **Jetpack Compose** - 现代化 UI 框架
- **Material Design 3** - 设计系统
- **Hilt** - 依赖注入框架
- **Navigation Compose** - 页面导航
- **Coil** - 图片加载库

### 后端
- **Supabase Database** - PostgreSQL 数据库
- **Supabase Auth** - 身份验证服务
- **Supabase Storage** - 文件存储服务

### 架构
- MVVM 架构
- Repository 模式
- Clean Architecture 原则

## 项目结构

```
management/
├── app/                          # 主应用模块
│   └── src/main/
│       └── java/com/jacknic/android/management/
│           ├── ui/               # UI 层
│           │   ├── add/          # 添加产品
│           │   ├── details/      # 产品详情
│           │   ├── list/         # 产品列表
│           │   ├── signin/       # 登录
│           │   ├── signup/       # 注册
│           │   └── theme/        # 主题
│           ├── MainActivity.kt   # 主 Activity
│           └── Destination.kt    # 路由定义
├── data/                         # 数据层模块
│   └── src/main/
│       └── java/com/jacknic/android/management/data/
│           ├── di/               # 依赖注入
│           │   └── SupabaseModule.kt
│           ├── dto/              # 数据传输对象
│           │   └── ProductDto.kt
│           ├── model/            # 领域模型
│           │   └── Product.kt
│           └── repository/       # 数据仓库
│               ├── ProductRepository.kt
│               ├── ProductRepositoryImpl.kt
│               ├── AuthenticationRepository.kt
│               └── AuthenticationRepositoryImpl.kt
├── build.gradle.kts              # 根级构建配置
├── gradle.properties             # Gradle 属性
└── local.properties              # 本地配置（不提交）
```

## 安装配置

### 前置要求

- Android Studio Hedgehog (2023.1.1) 或更高版本
- JDK 17 或更高版本
- Android SDK API 35 (BAKLAVA)
- Supabase 账号

### 配置 Supabase

1. 创建 Supabase 项目
2. 执行 `supabase-schema.sql` 创建数据库表
3. 创建 Storage bucket（命名为 "Product Image"）
4. 在 `local.properties` 中配置：

```properties
SUPABASE_URL=你的_supabase_url
SUPABASE_PUBLISHABLE_KEY=你的_supabase_anon_key
```

### 构建项目

```bash
# 克隆项目
git clone <repository-url>
cd management

# 构建 APK
./gradlew assembleDebug

# 安装到设备
./gradlew installDebug
```

## 主要功能演示

### 产品列表
- 显示所有产品
- 下拉刷新
- 滑动删除产品
- 点击查看详情

### 产品详情
- 查看产品信息
- 编辑产品名称和价格
- 更新产品图片
- 保存更改

### 添加产品
- 输入产品名称
- 输入产品价格
- 提交保存

### 用户认证
- 邮箱密码登录/注册
- Google 登录
- 自动登录保持会话

## 数据库架构

### Products 表
```sql
CREATE TABLE products (
  id UUID PRIMARY KEY DEFAULT uuid_generate_v4(),
  name TEXT NOT NULL,
  price DECIMAL NOT NULL,
  image TEXT,
  user_id UUID REFERENCES auth.users(id),
  created_at TIMESTAMP WITH TIME ZONE DEFAULT NOW(),
  updated_at TIMESTAMP WITH TIME ZONE DEFAULT NOW()
);
```

### RLS 策略
- 用户只能查看和编辑自己的产品
- 认证用户才能创建产品

## 开发规范

### 代码风格
- 遵循 Kotlin 官方编码规范
- 使用 Jetpack Compose 最佳实践
- MVVM 架构模式

### 提交规范
```
feat: 新功能
fix: 修复问题
docs: 文档更新
style: 代码格式调整
refactor: 重构
test: 测试相关
chore: 构建/工具相关
```

## 常见问题

### Q: 如何配置 Supabase？
A: 在项目根目录的 `local.properties` 文件中添加 Supabase URL 和 Publishable Key。

### Q: 图片上传失败怎么办？
A: 检查 Supabase Storage bucket 是否创建成功，并确保 bucket 命名为 "Product Image"。

### Q: 如何切换到生产环境？
A: 在 `local.properties` 中使用 Supabase 的生产环境 URL 和 Key。


## 贡献指南

欢迎提交 Issue 和 Pull Request！

1. Fork 本项目
2. 创建特性分支 (`git checkout -b feature/AmazingFeature`)
3. 提交更改 (`git commit -m 'feat: Add some AmazingFeature'`)
4. 推送到分支 (`git push origin feature/AmazingFeature`)
5. 开启 Pull Request

## 许可证

本项目采用 MIT 许可证 - 查看 LICENSE 文件了解详情。

## 联系方式

- 作者：Jacknic
- 项目链接：[GitHub Repository](https://github.com/Jacknic/supabase-management-demo)
- 问题反馈：[Issues](https://github.com/Jacknic/supabase-management-demo/issues)

## 致谢

- [Supabase](https://supabase.com/) - 后端即服务
- [Jetpack Compose](https://developer.android.com/jetpack/compose) - 现代化 UI 框架
- [Hilt](https://dagger.dev/hilt/) - 依赖注入框架
- [docs](https://supabase.com/docs/guides/getting-started/tutorials/with-kotlin) - 官方文档
- [product-sample-supabase-kt](https://github.com/hieuwu/product-sample-supabase-kt) - 参考例子
