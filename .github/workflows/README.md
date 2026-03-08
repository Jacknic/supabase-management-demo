# GitHub Actions CI/CD 工作流

本项目的 CI/CD 工作流使用 GitHub Actions 自动化构建、测试和发布。

## 必需配置

在首次运行工作流之前，需要在 GitHub 仓库中配置以下 Secrets：

### 配置步骤

1. 进入 GitHub 仓库页面
2. 点击 **Settings** → **Secrets and variables** → **Actions**
3. 点击 **New repository secret** 添加以下 secrets：

### 必需的 Secrets

| Secret 名称 | 说明 | 示例 |
|------------|------|------|
| `SUPABASE_URL` | Supabase 项目 URL | `https://your-project.supabase.co` |
| `SUPABASE_PUBLISHABLE_KEY` | Supabase 公开密钥 | `eyJhbGciOiJIUzI1NiIsInR5cCI6IkpXVCJ9...` |

### 如何获取 Supabase 配置

1. 登录 [Supabase Dashboard](https://supabase.com/dashboard)
2. 选择你的项目
3. 进入 **Settings** → **API**
4. 复制以下信息：
   - **Project URL** → 添加为 `SUPABASE_URL`
   - **anon/public key** → 添加为 `SUPABASE_PUBLISHABLE_KEY`

## 工作流文件

### 1. `android-ci.yml` - 持续集成
**触发条件：**
- Push 到 `master` 或 `develop` 分支
- Pull Request 到 `master` 或 `develop` 分支

**执行任务：**
- 运行单元测试
- 运行 Lint 检查
- 构建 Debug APK
- 构建 Release APK
- 上传构建产物
- 上传测试报告和 Lint 报告

**产物：**
- `app-debug`: Debug APK 文件（保留 7 天）
- `app-release`: Release APK 文件（保留 7 天）
- `test-results`: 测试结果 XML（保留 7 天）
- `lint-reports`: Lint 报告 HTML（保留 7 天）

### 2. `android-release.yml` - 发布流程
**触发条件：**
- 推送标签（如 `1.0.0`）

**执行任务：**
- 运行单元测试
- 构建 Release APK
- 创建 GitHub Release
- 上传 APK 到 Release

**使用方法：**
```bash
# 打标签并推送
git tag 1.0.0
git push origin 1.0.0
```

### 3. `android-health.yml` - 健康检查
**触发条件：**
- 每天北京时间凌晨 3 点自动运行
- 手动触发（在 GitHub Actions 界面点击 "Run workflow"）

**执行任务：**
- 代码风格检查（ktlint）
- 运行所有单元测试
- 静态代码分析（Detekt）
- 运行 Android 集成测试（模拟器）

## 本地测试

在推送代码前，可以在本地运行相同的命令来验证：

```bash
# 运行测试
./gradlew test

# 运行 Lint
./gradlew lintDebug

# 构建 Debug APK
./gradlew assembleDebug

# 构建 Release APK
./gradlew assembleRelease
```

## 本地开发配置

在本地开发时，需要在项目根目录创建 `local.properties` 文件并添加 Supabase 配置。

### 快速开始

1. 复制示例配置文件：
   ```bash
   cp local.properties.example local.properties
   ```

2. 编辑 `local.properties` 文件，填入实际的 Supabase 配置：

```properties
# local.properties
SUPABASE_URL=https://your-project.supabase.co
SUPABASE_PUBLISHABLE_KEY=your-anon-public-key
```

**重要提示：**
- `local.properties` 文件已添加到 `.gitignore`，不会被提交到仓库
- 在 CI/CD 环境中，这些配置会自动从 GitHub Secrets 注入
- 请确保本地和 CI 环境使用相同的 Supabase 项目配置
- 不要将包含真实密钥的 `local.properties` 提交到代码仓库

## 环境变量

工作流使用以下环境变量：
- `GITHUB_TOKEN`: 自动提供，用于创建 Release 和上传工件
- `GITHUB_ACTOR`: 自动提供，触发工作流的用户名

## 注意事项

1. **签名配置**：项目使用 `aosp.jks` 进行签名，确保文件已提交到仓库
2. **构建缓存**：工作流使用 Gradle 缓存以加快构建速度
3. **模拟器测试**：健康检查中的 Android 测试可能需要较长时间，如失败会自动继续
4. **产物保留**：构建产物默认保留 7 天，可根据需要调整

## 自定义配置

如需自定义工作流，请编辑相应的 `.yml` 文件：

- 修改触发条件（`on` 部分）
- 添加或移除构建步骤
- 调整产物保留时间
- 添加更多测试类型
