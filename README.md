# 🏀 SportHub－籃球場地預約與揪團管理系統

> **Java Swing｜MVC｜MySQL｜Basketball Court Booking System**

![Java](https://img.shields.io/badge/Java-JDK11-orange)
![Swing](https://img.shields.io/badge/GUI-Java%20Swing-blue)
![MySQL](https://img.shields.io/badge/Database-MySQL-4479A1)
![Architecture](https://img.shields.io/badge/Architecture-MVC-success)
![License](https://img.shields.io/badge/License-MIT-green)

---

# 📖 專案介紹

**SportHub** 是一套以 **Java Swing** 開發的桌面應用程式，採用 **MVC（Model–View–Controller）架構**，並搭配 **MySQL** 資料庫，提供籃球愛好者一個整合式的平台，包含球場查詢、場地預約、揪團報名、通知管理及個人資料管理等功能。

系統希望透過數位化方式，讓使用者能快速找到球場、建立球局、邀請其他球友參與，提升運動交流與場地管理效率。

---

# 🎯 開發目的

SportHub 致力於解決以下問題：

* 球場資訊分散、不易查詢
* 揪團資訊難以集中管理
* 報名流程不夠便利
* 缺乏通知與活動管理
* 球友互動管道不足

透過整合式平台，提供更便利的籃球活動管理體驗。

---

# ✨ 系統特色

* 👤 會員登入／註冊
* 🏀 球場資訊管理
* 📅 場地預約
* 👥 揪團發文
* ✅ 活動報名
* ❤️ 收藏功能
* 💬 即時聊天室
* 🔔 通知中心
* 📊 個人活動管理
* 🛠️ 管理者後台
* 🗄️ MySQL 資料庫
* 🏗️ MVC 三層式架構

---

# 📋 系統功能

## 👤 會員系統

提供：

* 使用者註冊
* 使用者登入
* 個人資料管理

---

## 🏀 球場資訊

可查看：

* 球場名稱
* 地點
* 場地介紹
* 開放時間
* 場地資訊

---

## 📅 場地預約

功能包含：

* 查詢球場
* 建立預約
* 查看預約紀錄

---

## 👥 揪團功能

可建立：

* 球局活動
* 活動時間
* 地點
* 人數限制
* 活動內容

---

## ✅ 活動報名

支援：

* 報名參加
* 取消報名
* 查看參加名單

---

## ❤️ 我的收藏

收藏：

* 常用球場
* 喜愛活動

---

## 🔔 通知中心

整合：

* 活動通知
* 報名通知
* 系統公告

---

## 💬 聊天室

提供球友交流：

* 訊息互動
* 活動討論

---

## 🛠️ 管理者後台

管理：

* 使用者
* 球場
* 活動
* 通知

---

# 🏗️ 系統架構

本專案採用 MVC 設計模式。

```text
SportHub
│
├── Controller
├── Service
├── DAO
├── Model
├── Util
├── Exception
└── MySQL Database
```

---

# 📂 專案結構

```text
src
│
├── controller
├── service
│   └── impl
├── dao
│   └── impl
├── model
├── util
└── exception
```

---

# 💻 使用技術

| 技術         | 說明          |
| ---------- | ----------- |
| Java       | JDK 11      |
| Java Swing | GUI 使用者介面   |
| MVC        | 系統架構        |
| JDBC       | MySQL 資料庫連線 |
| MySQL      | 關聯式資料庫      |
| Eclipse    | 開發工具        |
| Git        | 版本控制        |
| GitHub     | 專案管理        |

---

# 🗃️ 資料庫

主要資料表：

* Member（會員）
* Court（球場）
* GamePost（揪團活動）
* GameApplication（活動報名）
* Notification（通知）

---

# 🚀 執行方式

## 1️⃣ Clone 專案

```bash
git clone https://github.com/你的GitHub帳號/SportHub.git
```

---

## 2️⃣ 建立 MySQL 資料庫

```sql
CREATE DATABASE sporthub;
```

---

## 3️⃣ 修改資料庫設定

請修改 `DBUtil.java` 中的資料庫連線資訊。

```properties
db.url=jdbc:mysql://localhost:3306/sporthub
db.user=root
db.password=你的密碼
```

---

## 4️⃣ 執行專案

執行：

```text
Main.java
```

即可啟動系統。

---


# 🔮 未來規劃

* Google Maps 球場定位
* 天氣資訊整合
* QR Code 活動報到
* LINE Login
* Firebase 推播通知
* Android App
* iOS App
* 球員評價系統
* 活動排行榜
* AI 球局推薦

---

# 👨‍💻 作者

**甘少棠**

UI / UX Designer｜Java Developer

**SportHub－籃球場地預約與揪團管理系統**

---

# 📄 License

MIT License

Copyright © 2026 KST Studio

