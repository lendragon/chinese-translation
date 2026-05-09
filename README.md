# Chinese Translation Plugin for IntelliJ IDEA

IntelliJ IDEA 简繁中文翻译插件，支持简体中文、繁体中文、香港繁体、台湾繁体之间的互相转换。

## Features | 功能特性

- 10 种中文转换类型：
  - 简体 ↔ 繁体
  - 简体 ↔ 香港繁体
  - 简体 ↔ 台湾繁体
  - 简体 → 台湾繁体（含词汇）
  - 台湾繁体 → 简体（含词汇）
- 支持选中文本或当前行转换
- 菜单集成（Edit 菜单和编辑器右键菜单）
- 快捷键支持（可在 Settings → Keymap 中自定义）

## Installation | 安装

### Install from Disk | 从磁盘安装

1. Download `chinese-translation-<version>.jar` from [Releases](https://github.com/lendragon/chinese-translation/releases)
2. In IntelliJ IDEA, open **Settings/Preferences** → **Plugins**
3. Click the gear icon → **Install Plugin from Disk**
4. Select the JAR file
5. Restart IDEA

### Build from Source | 从源码构建

```bash
# Prerequisites: Java 17 and Gradle 8.1+

# Build the plugin
./gradlew buildPlugin

# The plugin JAR will be in build/libs/
```

## Usage | 使用方法

### Menu | 菜单方式

1. Select text in the editor, or place the cursor on the line to translate
2. Click **Edit** → **Chinese Translation**, or right-click the editor
3. Choose the desired translation option

### Keyboard Shortcuts | 快捷键

- `Ctrl+Shift+T, T`: Simplified → Traditional | 简体 → 繁体
- `Ctrl+Shift+T, H`: Hong Kong → Simplified | 香港 → 简体
- `Ctrl+Shift+T, K`: Simplified → Hong Kong | 简体 → 香港
- `Ctrl+Shift+T, W`: Simplified → Taiwan | 简体 → 台湾
- `Ctrl+Shift+T, P`: Simplified → Taiwan with Phrases | 简体 → 台湾（含词汇）

Customize shortcuts in **Settings → Keymap** under "Chinese Translation" node.

## Tech Stack | 技术栈

- Java 17
- Gradle 8.1
- IntelliJ Platform SDK 2024.1.4
- OpenCC4J 1.8.1

## Compatibility | 兼容性

- Supports IntelliJ IDEA 2023.2 to 2025.1
- Build range: 232 to 251.*

## Project Structure | 项目结构

```
chinese-translation/
├── build.gradle.kts          # Gradle build config
├── settings.gradle.kts       # Gradle project settings
├── src/
│   ├── main/
│   │   ├── java/com/legon/chinesetranslation/
│   │   │   ├── OpenCCService.java           # Translation service
│   │   │   └── actions/                     # 10 Action classes
│   │   └── resources/
│   │       └── META-INF/plugin.xml         # Plugin configuration
│   └── test/
│       └── java/com/legon/chinesetranslation/
│           └── OpenCCServiceTest.java      # Unit tests
```

## Development | 开发说明

### Run Tests | 运行测试

```bash
./gradlew test
```

### Run in Sandbox | 在沙箱中运行

```bash
./gradlew runIde
```

## Credits | 致谢

This project is migrated from the VS Code extension "vscode-chinese-translation".

## License | 许可证

Please refer to the original project for license information.
