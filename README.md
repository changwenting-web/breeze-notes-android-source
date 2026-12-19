# 微风便签 · Android 纯源码工程

原生 Android 离线便签应用，支持输入、保存、读取及清空便签。只提供工程源码和 Gradle 构建配置，**本仓库不包含 APK / AAB，不创建 GitHub Release，也没有自动打包上传流程**。

- 仓库名称：breeze-notes-android-source
- 应用名称：微风便签
- 包名 / namespace：com.changwenting.breezenotes
- 技术：Android 原生，Java（不是 Godot / Unity / Android Spatial）
- versionName：1.0.0；versionCode：1
- minSdk：26；compileSdk / targetSdk：35
- JDK 17、Gradle 8.9、Android Gradle Plugin 8.7.3
- 无账号登录、网络权限或远端数据收集；便签仅保存在应用本地

## 导入工程

用 Android Studio 打开仓库目录，安装 Android SDK Platform 35 和 Build Tools 35.0.0，配置 JDK 17。通过 ANDROID_HOME 或不提交的 local.properties 指定 SDK。

## 不生成 APK 的验证

```sh
./gradlew :app:compileDebugJavaWithJavac :app:testDebugUnitTest
```

上述命令只编译与测试，不运行 assemble、package 或 APK 导出任务。生成的临时 build 目录不会提交。

单元测试覆盖空输入、首尾空白、中文、长度限制及 Unicode 字符边界。设备安装与界面验证未执行，因为本次明确不生成 APK。

## 文件安全

.gitignore 排除 APK、AAB、build 目录、签名文件、本地 SDK 配置及环境凭据。未提交任何签名密钥，也不修改已有仓库和 Release。
