# StudyTimer

集中学習タイマーは、学習するタスクを登録し、タイマーを使って集中して学習できるAndroidアプリです。

## アプリ概要

学習したい内容をタスクとして登録し、完了状態を管理できます。
タスクごとにタイマーを開始でき、学習が終わったタスクは完了として記録できます。

## 主な機能

- 学習タスクの登録
- 学習タスクの一覧表示
- タスクの完了・未完了の切り替え
- タスクの削除
- タスク削除時の確認ダイアログ
- タスクごとの集中学習タイマー
- 完了したタスク数の表示
- 完了項目の一括削除
- Roomによるタスクデータの保存

## 発展課題

### 完了項目の一括削除

発展課題として「完了項目の一括削除」を実装しました。

完了済みのタスクが存在する場合、「完了済みを削除」ボタンを表示します。
ボタンを押すことで、完了済みのタスクをまとめて削除できます。

また、通常のタスク削除では確認ダイアログを表示し、誤操作による削除を防止しています。

## 使用技術

- Kotlin
- Jetpack Compose
- Android SDK
- Room
- KSP
- Navigation Compose
- Material 3
- Gradle

## 開発環境

- Android Studio
- Kotlin 2.2.10
- Android Gradle Plugin 9.3.1
- Compile SDK 37
- Gradle

## プロジェクト構成

```text
StudyTimer/
├── app/
│   └── src/
│       └── main/
│           └── java/com/example/studytimer/
│               ├── MainActivity.kt
│               ├── Screen.kt
│               ├── data/
│               │   ├── AppDatabase.kt
│               │   ├── StudyTask.kt
│               │   └── StudyTaskDao.kt
│               ├── ui/
│               │   ├── TaskListScreen.kt
│               │   ├── TimerScreen.kt
│               │   └── Theme.kt
│               └── viewmodel/
│                   ├── StudyViewModel.kt
│                   └── StudyViewModelFactory.kt
├── build.gradle.kts
├── settings.gradle.kts
└── gradle/
    └── libs.versions.toml
