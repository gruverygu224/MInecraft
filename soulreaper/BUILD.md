# ビルド方法

## A. ローカル(JDK 21 + Gradle 8.12 が必要)
    gradle wrapper --gradle-version 8.12   # 初回のみ
    ./gradlew build                         # Windowsは gradlew.bat build
完成品: build/libs/soulreaper-1.0.0.jar (-sources.jar は不要)

## B. GitHub Actions(何もインストール不要)
1. このフォルダをGitHubのリポジトリにpush
2. Actionsタブ > build > Artifacts の soulreaper-jar をダウンロード

## 導入
jar と Fabric API(1.21.4用)を .minecraft/mods に入れる。Fabric Loader 0.16.10以上。
