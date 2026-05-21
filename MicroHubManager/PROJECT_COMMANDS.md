# MicroHubManager - Project Commands

## 🚀 Running the Project

### Backend Only
```bash
cd Backend/coreservices/coreservice
$env:JAVA_HOME='C:\Users\HP\AppData\Local\Programs\Eclipse Adoptium\jdk-21.0.7.6-hotspot'
mvn.cmd spring-boot:run
```
**Access:** http://localhost:8081

---

### Frontend Only
```bash
cd frontend
npm install
npm start
```
**Access:** http://localhost:3000

---

### Run Both Services (Recommended)

**Terminal 1 - Backend:**
```bash
cd Backend/coreservices/coreservice
$env:JAVA_HOME='C:\Users\HP\AppData\Local\Programs\Eclipse Adoptium\jdk-21.0.7.6-hotspot'
mvn.cmd spring-boot:run
```

**Terminal 2 - Frontend:**
```bash
cd frontend
npm install
npm start
```

---

## 📤 Git Push Commands

### Step 1: Check Status
```bash
git status
```

### Step 2: Add All Changes
```bash
git add .
```

### Step 3: Commit Changes
```bash
git commit -m "Add Dashboard with menu items (My Tasks, Task Manager, User Manager, My Profile)"
```

### Step 4: Push to Repository
```bash
git push origin main
```
*(Replace 'main' with your branch name if different)*

---

## 📱 Access Points

| Service | URL | Purpose |
|---------|-----|---------|
| Frontend | http://localhost:3000 | Sign In/Sign Up & Dashboard |
| Backend API | http://localhost:8081 | REST API endpoints |
| API Documentation | http://localhost:8081/swagger-ui.html | Swagger UI docs |
| Database | localhost:5432 | PostgreSQL (mth database) |

---

## 🔑 Database Credentials
- **URL:** jdbc:postgresql://localhost:5432/mth
- **Username:** postgres
- **Password:** aaryan

---

## 📝 Recently Added Features
✅ Dashboard with responsive sidebar menu
✅ 5 Menu Items:
  - 🏠 Dashboard
  - ✓ My Tasks
  - 📋 Task Manager
  - 👥 User Manager
  - 👤 My Profile

✅ JWT Authentication with Sign In/Sign Up
✅ Role-based access control ready

---

## 🐛 Troubleshooting

**If port 8081 is already in use:**
```bash
Get-NetTCPConnection -LocalPort 8081
Stop-Process -Id <PID> -Force
```

**If npm install fails:**
```bash
npm cache clean --force
npm install
```

**If Maven build fails:**
```bash
mvn clean install
```

---

Last Updated: May 20, 2026
