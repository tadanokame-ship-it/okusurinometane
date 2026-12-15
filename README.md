# 💊 おくすりのめたね

薬の服用を朝・昼・夜で記録し、「今日は飲んだかどうか」を一目で確認できるアプリです。

<br>

## アプリケーションの概要

服用したタイミングをチェックして登録すると、記録が一覧に表示されます。飲んだ場合は赤い「◎」、飲んでいない場合は青い「×」で表示されるため、後から見返しても服用状況が一目で分かります。記録の削除や、夜の服用状態の変更もできます。ログイン認証を実装しており、ログインしたユーザーのみが記録を管理できます。

<br>

## 開発した背景や理由

私は1日3回、漢方薬を服用していますが、飲んだかどうかを忘れてしまうことがありました。そこで、朝・昼・夜の服用状況を記録できるアプリを開発しました。

<br>

### ＜工夫した点＞
- 記録を「◎（赤）／×（青）」の記号と色で表し、一覧を開いた瞬間に状態が分かるようにしました。
- 最新の記録カードに色を付け、今日の記録を見つけやすくしました。

<br>

### ＜苦労した点＞
- 画面の見やすさを考えながら、カラーコードを調整しました。
- 開発中に発生したエラーの原因を調べ、修正しました。

<br>

## アプリケーションのデモ画像

<br>

### ＜ログイン画面＞

<img width="1919" height="1199" alt="ログイン画面" src="https://github.com/user-attachments/assets/8d358c62-cb2b-4a4f-8ba7-94952e7d81d6" />

ログインIDとパスワードによる認証機能を実装しました。

<br>

### ＜一覧画面＞

<img width="1919" height="1199" alt="一覧画面" src="https://github.com/user-attachments/assets/485f6049-fc17-4de3-8c20-538dc273bdf2" />

朝・昼・夜の服用状況を「◎／×」で一覧表示しています。

<br>

### ＜登録画面＞

<img width="1919" height="1199" alt="登録画面" src="https://github.com/user-attachments/assets/f2567ca6-3c52-42f4-9320-9b1362d351ef" />

日付、朝・昼・夜の服用状況、メモを登録できます。

<br>

### ＜記録管理画面＞

<img width="1919" height="1199" alt="記録管理画面" src="https://github.com/user-attachments/assets/c2f20a4f-f895-4192-8a2a-751be24fd4ac" />

夜の服用状態の変更や、登録した記録の削除ができます。

<br>

## 主な使用技術

| Category | Technology Stack |
|---|---|
| Frontend | JavaScript, React, Vite |
| Backend | Java 21, Spring Boot |
| Authentication | Spring Security |
| Database | MySQL（Docker） |
| Design | draw.io |
| Version Control | Git, GitHub |

<br>

## ER図

```mermaid
erDiagram
    MEDICATION_RECORDS {
        bigint id PK
        date record_date
        boolean morning_taken
        boolean noon_taken
        boolean night_taken
        varchar memo
    }
```

記録は1つのテーブルで管理しています。1行が1日分の記録で、朝・昼・夜の服用状態とメモを持ちます。

<br>

## ローカル環境での起動方法

<br>

### ＜必要環境＞
- Java 21
- Node.js
- Docker（MySQL用）
- Git

<br>

### ＜起動手順＞
1. Docker Desktopを起動し、MySQLコンテナを起動します。
2. IntelliJ IDEAでSpring Boot（バックエンド）を起動します。
3. `productform-react` フォルダで `npm run dev` を実行します。
4. ブラウザで `http://localhost:5173/` を開きます。
5. ログインします。

   - ID：`admin`
   - パスワード：`password`

   ※ ローカル環境での動作確認用アカウントです。
