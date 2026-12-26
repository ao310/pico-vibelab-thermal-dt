# 热控元件 · 3D数字孪生车间

**Thermal Digital Twin · Planar Spatial Dashboard**

## 一句话简介

把 48 台热控元件产线设备搬进空间面板：车间 3D 总览、设备状态、派工管理与工单流在同一界面上实时联动，转动视角即可俯视整条产线，点选任一设备查看参数详情。

## 这个作品做了什么

- **3D 车间总览**：48 台设备按真实站位排布，产线走向、工艺流与工单流用动态连线串起
- **设备点击详情**：射线拾取任一设备，弹出实时参数、状态与精益看板
- **运营面板**：KPI、派工管理、工单列表、数据模型总览四个业务视图一键切换
- **完全离线**：单文件 Web 应用内置于 APK，不依赖后端与网络，开箱即用

## 技术实现

| 项 | 说明 |
|---|---|
| 形态 | PICO Spatial SDK 6.3 · Planar 窗口容器（1080×640dp，可自由缩放） |
| 内容层 | 单文件 HTML + WebGL（Three.js r160，全部本地内联，零外链） |
| 外壳 | Kotlin + Android WebView，`assets/vr.html` 离线加载 |
| 构建 | Gradle 8.13 / AGP 8.13.2 / Kotlin 2.1.20 / compileSdk 35 / minSdk 35 |
| 包名 | `com.ao310.thermal.dt` |

## 工程结构

```
app/src/main/
├── assets/vr.html                      # 完整数字孪生页面（1.5MB，单文件离线）
├── java/com/ao310/thermal/dt/
│   └── platform/LaunchActivity.kt      # Planar 窗口 + WebView 外壳
└── res/mipmap-*/ic_spatial_launcher.png# 应用图标
```

## 本地构建

```bash
export JAVA_HOME=<jdk17+>
export ANDROID_HOME=<android-sdk>
./gradlew assembleRelease
```

产物：`app/build/outputs/apk/release/app-release-unsigned.apk`

## 与沉浸版的关系

本仓库为空间面板形态（共享空间内与其它应用并行）。同一份内容另有 WebXR 沉浸版，可在 PICO 浏览器中以全空间方式漫游车间，工程上复用同一份 `vr.html`。
