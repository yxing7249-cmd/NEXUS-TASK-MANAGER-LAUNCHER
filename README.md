# NEXUS TASK MANAGER LAUNCHER
点击桌面图标后显式启动 `com.tianci.taskmanager/com.tianci.taskmanager.MainActivity`。

- Android 5.0+；面向 Android 9（API 28）
- 不需要 Root、网络或额外权限
- GitHub Actions 自动构建 Debug APK

## 获取 APK
打开仓库 Actions，进入最新的 **Build APK** 运行记录，在 Artifacts 下载 `NEXUS-TASK-MANAGER-LAUNCHER`，解压安装 `app-debug.apk`。

注意：目标 Activity 必须允许外部应用启动。若目标组件未导出或受权限保护，普通启动器无法绕过系统限制。
