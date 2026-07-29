# 花生画板

面向安卓平板的本地绘画 App：自由画画、多层画板、本地保存/导出，以及涂色、描摹、分步教学。

## 环境要求

- Android Studio Ladybug 或更新版本
- JDK 17+
- Android SDK 35
- 建议真机/平板调试（手写笔压感）

## 打开与运行

1. 用 Android Studio 打开本目录 `E:\mygame\drawing`
2. 等待 Gradle Sync 完成
3. 选择平板设备或模拟器，运行 `app`

命令行（需已配置 `ANDROID_HOME` 与 JDK 17）：

```bash
./gradlew :app:assembleDebug
```

Windows:

```bat
gradlew.bat :app:assembleDebug
```

## 功能概览

- **画廊**：新建 / 打开 / 重命名 / 删除作品
- **编辑器**：铅笔、马克笔、水彩、橡皮、填充、取色；粗细与透明度；双指缩放平移；撤销重做
- **图层**：最多 5 层，显隐 / 锁定 / 排序
- **保存**：项目本地目录 + 自动保存；导出 PNG 到系统相册 `Pictures/花生画板`
- **学堂**：8 课（涂色本 / 描摹 / 分步示范）

## 技术栈

Kotlin · Jetpack Compose · Room · Coroutines · Coil

## 工程结构

```
app/src/main/java/com/inkboard/app/
  feature/          # 界面：画廊、编辑器、学堂、设置、主题、导航
  engine/           # 画布触控与笔迹渲染
  domain/           # 笔刷、图层、课程模型
  data/             # 本地项目存储、课程数据、设置
```

Debug APK 构建产物：`app/build/outputs/apk/debug/app-debug.apk`
