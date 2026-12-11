<div align="center">

<img src="https://capsule-render.vercel.app/api?type=waving&color=0:0f2027,50:203a43,100:2c5364&height=200&section=header&text=CampusLift&fontSize=70&fontColor=ffffff&fontAlignY=38&desc=Student%20Ride%20Sharing%20System&descSize=22&descAlignY=60&animation=fadeIn" alt="CampusLift banner" width="100%"/>

### 🚗 Share the ride. Split the journey. Connect the campus.

A **Java Swing** desktop application that helps university students find rides, share journeys, and connect with others travelling to similar destinations.

<br/>

![Java](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Swing](https://img.shields.io/badge/Java%20Swing-1f6feb?style=for-the-badge&logo=coffeescript&logoColor=white)
![Desktop](https://img.shields.io/badge/Platform-Desktop-6e7681?style=for-the-badge&logo=windows11&logoColor=white)
![IntelliJ](https://img.shields.io/badge/IntelliJ%20IDEA-000000?style=for-the-badge&logo=intellijidea&logoColor=white)
![Git](https://img.shields.io/badge/Git-F05032?style=for-the-badge&logo=git&logoColor=white)
![Status](https://img.shields.io/badge/Status-Academic%20Project-2ea043?style=for-the-badge)

<br/>

[**Overview**](#-overview) •
[**Features**](#-features) •
[**Workflow**](#-system-workflow) •
[**Architecture**](#-architecture) •
[**Getting Started**](#-getting-started) •
[**Roadmap**](#-roadmap) •
[**Team**](#-meet-the-team)

</div>

---

## 📌 Overview

**CampusLift** replaces scattered group chats and word-of-mouth arrangements with one dedicated, structured platform for campus travel.

A student **registers**, **logs in**, manages a **profile**, and then either:

- 🚗 **offers a ride** by publishing trip details, or
- 🔎 **finds a ride** by browsing what others posted and sending a **join request**.

Everything happens inside a clean **Java Swing GUI** (windows, forms and buttons), so it is approachable for everyday use with no command line needed.

<table>
<tr>
<td align="center" width="25%">🎓<br/><b>Built for students</b><br/><sub>Campus, hostel and nearby trips</sub></td>
<td align="center" width="25%">🖥️<br/><b>Desktop app</b><br/><sub>Pure Java Swing interface</sub></td>
<td align="center" width="25%">🤝<br/><b>Connects riders</b><br/><sub>Drivers and passengers in one place</sub></td>
<td align="center" width="25%">💸<br/><b>Affordable</b><br/><sub>Share journeys, share costs</sub></td>
</tr>
</table>

---

## 🧩 Problem & Solution

<table>
<tr>
<th width="50%">😕 The problem</th>
<th width="50%">✅ The CampusLift solution</th>
</tr>
<tr>
<td>

- Students don't know who is travelling the same way
- Arrangements are informal and scattered across chats
- Overlapping routes go unnoticed
- No single place to track offers, requests and trip details

</td>
<td>

- One dedicated platform for posting and discovering rides
- Structured ride details instead of lost chat messages
- Basic matching to surface relevant rides
- Rider and passenger information kept organized per trip

</td>
</tr>
</table>

---

## 🎯 Objectives

| # | Objective |
|:-:|---|
| 1 | Provide a dedicated ride-sharing platform for university students |
| 2 | Let students post rides and discover rides posted by others |
| 3 | Simplify requesting and joining a ride |
| 4 | Maintain organized records of riders and passengers per trip |
| 5 | Deliver a user-friendly desktop experience through Java Swing |
| 6 | Demonstrate practical OOP and event-driven GUI programming |

---

## ✨ Features

| | Feature | What it does |
|:-:|---|---|
| 🔐 | **Registration & Login** | Students create an account and log in to reach their dashboard |
| 👤 | **Profile Management** | View and update basic profile information |
| 🚗 | **Ride Posting** | Create and publish a ride with its details |
| 🔎 | **Ride Browsing** | Explore the list of currently available rides |
| 📩 | **Join Requests** | Send a request to join a ride that fits your plan |
| 👥 | **Rider & Passenger Management** | Track who offers each ride and who has joined |
| 🔄 | **Basic Ride Matching** | Connect students with rides relevant to their travel details |
| 💾 | **Data Management** | Store and retrieve user and ride data (see `data/`) |

### 🖼️ Application Screens

```text
┌─────────────────────┐      ┌─────────────────────────────────────────┐
│  Login / Register   │ ───▶ │               Dashboard                 │
└─────────────────────┘      └───────┬─────────────┬─────────────┬─────┘
                                     │             │             │
                              ┌──────▼─────┐ ┌─────▼──────┐ ┌────▼───────────┐
                              │  Profile   │ │ Create Ride│ │ Available Rides│
                              └────────────┘ └────────────┘ └────┬───────────┘
                                                                  │
                                                       ┌──────────▼──────────┐
                                                       │    Ride Details     │
                                                       └──────────┬──────────┘
                                                                  │
                                                       ┌──────────▼──────────┐
                                                       │  Ride Request/Join  │
                                                       └─────────────────────┘
```

> 👤 **User role:** a single role, the **Student / User**. There is no separate admin role in the current system.

### 📸 Screenshots

<!--
Add your screenshots to a folder (for example docs/screenshots/) and uncomment this table.

| Login | Dashboard | Create Ride |
|:-:|:-:|:-:|
| ![Login](docs/screenshots/login.png) | ![Dashboard](docs/screenshots/dashboard.png) | ![Create Ride](docs/screenshots/create-ride.png) |

| Available Rides | Ride Details | Join Request |
|:-:|:-:|:-:|
| ![Rides](docs/screenshots/rides.png) | ![Details](docs/screenshots/details.png) | ![Request](docs/screenshots/request.png) |
-->

*Screenshots will be added soon.*

---

## 🔄 System Workflow

```mermaid
flowchart TD
    A([🚀 Start]) --> B[Open CampusLift]
    B --> C{Registered?}
    C -- No --> D[📝 Register]
    D --> E[🔐 Login]
    C -- Yes --> E
    E --> F[🏠 Dashboard]
    F --> G[👤 Manage Profile]
    G --> H{Choose an action}

    H -- Offer a ride --> I[Enter ride details]
    I --> J[Publish ride]
    J --> M[👥 Ride & passenger management]

    H -- Find a ride --> K[Browse available rides]
    K --> L[Select a suitable ride]
    L --> N[📩 Send join request]
    N --> M

    M --> O[Logout]
    O --> P([🏁 End])

    style A fill:#2ea043,color:#fff,stroke:none
    style P fill:#da3633,color:#fff,stroke:none
    style H fill:#1f6feb,color:#fff,stroke:none
    style C fill:#1f6feb,color:#fff,stroke:none
```

### 🔁 Ride Request Sequence

```mermaid
sequenceDiagram
    autonumber
    actor P as Passenger
    participant UI as Swing GUI
    participant L as Application Logic
    participant D as Data Storage
    actor R as Rider

    R->>UI: Post a ride
    UI->>L: Validate and create ride
    L->>D: Save ride
    P->>UI: Browse available rides
    UI->>L: Request ride list
    L->>D: Load rides
    D-->>UI: Ride list
    P->>UI: Select ride and send join request
    UI->>L: Create join request
    L->>D: Save request
    D-->>UI: Confirmation
    UI-->>P: Request sent
```

---

## 🏗️ Architecture

```mermaid
flowchart LR
    U([👤 User]) --> G[🖥️ Java Swing GUI]
    G --> L[⚙️ Application Logic]
    L --> R[🚗 Ride / User Management]
    R --> D[(💾 Data Management)]

    style G fill:#1f6feb,color:#fff,stroke:none
    style L fill:#8957e5,color:#fff,stroke:none
    style R fill:#ED8B00,color:#fff,stroke:none
    style D fill:#2ea043,color:#fff,stroke:none
```

| Layer | Responsibility |
|---|---|
| 🖥️ **Java Swing GUI** | Captures user input and displays the application screens |
| ⚙️ **Application Logic** | Processes registration, ride posting and ride requests |
| 🚗 **Ride / User Management** | Maintains links between students, rides and participants |
| 💾 **Data Management** | Handles storage and retrieval of application data |

---

## 🛠️ Tech Stack

| Technology | Purpose |
|---|---|
| ![Java](https://img.shields.io/badge/Java-ED8B00?style=flat-square&logo=openjdk&logoColor=white) | Core programming language |
| ![Swing](https://img.shields.io/badge/Java%20Swing-1f6feb?style=flat-square) | Desktop graphical user interface |
| ![OOP](https://img.shields.io/badge/OOP-8957e5?style=flat-square) | Organizing code with classes and objects |
| ![Events](https://img.shields.io/badge/Event--Driven-2ea043?style=flat-square) | Handling clicks and form submissions |
| ![Git](https://img.shields.io/badge/Git%20%26%20GitHub-F05032?style=flat-square&logo=github&logoColor=white) | Version control and hosting |

---

## 📁 Project Structure

```text
69_I-Campus-Lift/
├── 📂 data/                    # Text-file storage
│   ├── history.txt
│   ├── requests.txt
│   ├── rides.txt
│   └── users.txt
├── 📂 src/
│   ├── 📂 model/               # Data classes
│   │   ├── Ride.java
│   │   ├── RideRequest.java
│   │   └── User.java
│   ├── 📂 service/             # Application logic
│   │   └── RideService.java
│   ├── 📂 storage/             # File read/write
│   │   └── FileManager.java
│   ├── 📂 ui/                  # Swing screens
│   │   ├── MainFrame.java
│   │   ├── LoginPanel.java
│   │   ├── RegisterPanel.java
│   │   ├── DashboardPanel.java
│   │   ├── ProfilePanel.java
│   │   ├── OfferRidePanel.java
│   │   ├── FindRidesPanel.java
│   │   ├── MyRidesPanel.java
│   │   ├── HistoryPanel.java
│   │   └── UIHelper.java
│   ├── 📂 utils/               # Helpers
│   │   ├── PasswordUtil.java
│   │   └── Validation.java
│   └── Main.java               # Entry point
├── 📄 CampusLift 2.iml         # IntelliJ IDEA module file
└── 📄 README.md
```

| Path | Description |
|---|---|
| `src/` | Java source code of the desktop application |
| `data/` | Data used by the application (users, rides and related records) |
| `CampusLift 2.iml` | IntelliJ IDEA module configuration |

---

## ⚙️ Getting Started

### 📋 Requirements

| Requirement | Version |
|---|---|
| ☕ Java JDK | 17 or newer (LTS recommended) |
| 💻 IDE | IntelliJ IDEA (recommended), Eclipse or VS Code |
| 🔧 Git | Any recent version |

### 🚀 Installation

```bash
# 1. Clone the repository
git clone https://github.com/mostakahmmedratul/69_I-Campus-Lift.git

# 2. Move into the project folder
cd 69_I-Campus-Lift
```

1. Open the folder in your IDE.
2. Set the project SDK to your installed JDK.
3. Make sure `src` is marked as the **Sources Root**.
4. Run the main class (the one containing `public static void main`).
5. The CampusLift window opens, so register or log in and start sharing rides.

> [!TIP]
> Keep the `data/` folder next to `src/` so the application can find its data files.

<details>
<summary><b>🧪 Running from the terminal (optional)</b></summary>

```bash
mkdir -p out
javac -d out $(find src -name "*.java")
java -cp out <MainClassName>
```

Replace `<MainClassName>` with the fully qualified name of the main class.

</details>

---

## 🗺️ Roadmap

| Status | Item |
|:-:|---|
| ✅ | Registration, login and profile management |
| ✅ | Ride posting, browsing and join requests |
| ✅ | Basic ride matching and participant management |
| 🔜 | 💳 Online payment integration |
| 🔜 | 🔔 Push notifications for requests, confirmations and cancellations |
| 🔜 | 📱 Android / iOS mobile application |
| 🔜 | 🤖 AI-based route and ride optimization |

> Items marked 🔜 are future ideas and are **not** part of the current implementation.

---

## 🎓 Academic Context

CampusLift is an academic software project demonstrating:

- ☕ Java programming fundamentals
- 🧱 Object-Oriented Programming principles
- 🖥️ GUI development with Java Swing
- ⚡ Event-driven programming
- 🗂️ Application design and organization
- 🚗 Basic ride-sharing system logic

> This project is developed as part of an academic curriculum and is not intended for commercial or production use.

---

## 👨‍💻 Meet the Team

<div align="center">

<table>
<tr>
<td align="center" width="20%">
<a href="https://github.com/mostakahmmedratul">
<img src="https://github.com/mostakahmmedratul.png" width="90" style="border-radius:50%" alt="Ratul"/><br/>
<b>Md Mostak Ahmmed Ratul</b>
</a><br/>👑 Team Leader
</td>
<td align="center" width="20%">
<a href="https://github.com/nirakhiyam38-svg">
<img src="https://github.com/nirakhiyam38-svg.png" width="90" style="border-radius:50%" alt="Nira"/><br/>
<b>Umaiya Khiyam Nira</b>
</a><br/>💻 Developer
</td>
<td align="center" width="20%">
<a href="https://github.com/Riduanansababa">
<img src="https://github.com/Riduanansababa.png" width="90" style="border-radius:50%" alt="Suchi"/><br/>
<b>Riduana Sababa Suchi</b>
</a><br/>💻 Developer
</td>
<td align="center" width="20%">
<a href="https://github.com/rifaaah-tashu">
<img src="https://github.com/rifaaah-tashu.png" width="90" style="border-radius:50%" alt="Rifa"/><br/>
<b>Tasfia Amin Rifa</b>
</a><br/>💻 Developer
</td>
<td align="center" width="20%">
<a href="https://github.com/jannatulniymtisha-blip">
<img src="https://github.com/jannatulniymtisha-blip.png" width="90" style="border-radius:50%" alt="Tisha"/><br/>
<b>Jannatul Niyam Tisha</b>
</a><br/>💻 Developer
</td>
</tr>
</table>

</div>

---

<div align="center">

**Made with ☕ and Java Swing for the university community**

⭐ If you like this project, consider giving it a star!

<img src="https://capsule-render.vercel.app/api?type=waving&color=0:2c5364,50:203a43,100:0f2027&height=100&section=footer" width="100%" alt="footer"/>

</div>
