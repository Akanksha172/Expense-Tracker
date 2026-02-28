# Setup Guide — Expense Tracker (Step by Step)

Follow these steps in order to run this project on any PC.

---

## Step 1 → Send the Project Folder to the Other PC

First, delete the `target/` folder from the project — it's just build output and gets regenerated. This saves ~50 MB.

Pick one method below:

---

### Method A: USB Drive
1. Plug in a USB drive
2. Open `C:\Projects\` in File Explorer
3. Right-click the `expense-tracker` folder → **Copy**
4. Open the USB drive → **Paste**
5. Wait for it to finish
6. Eject the USB → plug it into the other PC
7. Copy the folder from USB to the other PC (e.g. `C:\Projects\expense-tracker`)

---

### Method B: ZIP + Email / WhatsApp / Google Drive
1. Open `C:\Projects\` in File Explorer
2. Right-click the `expense-tracker` folder → **Send to** → **Compressed (zipped) folder**
3. This creates `expense-tracker.zip` (~2-5 MB)
4. Send the ZIP file via:
   - **Email:** Attach `expense-tracker.zip` and send to yourself
   - **WhatsApp:** Send as a document
   - **Google Drive:** Upload to https://drive.google.com → Share the link
   - **OneDrive:** Upload to https://onedrive.live.com → Share the link
   - **WeTransfer:** Go to https://wetransfer.com → upload → get download link
5. On the other PC: download the ZIP → right-click → **Extract All** → choose `C:\Projects\`

---

### Method C: Google Drive (step by step)
1. Open https://drive.google.com in a browser
2. Click **+ New** → **File upload**
3. Select the `expense-tracker.zip` file → wait for upload
4. Right-click the uploaded file → **Share** → **Copy link**
5. On the other PC: open the link → **Download**
6. Right-click the downloaded ZIP → **Extract All** → choose `C:\Projects\`

---

### Method D: Git + GitHub (using terminal)

**On this PC (one time):**
1. Install Git if not installed: https://git-scm.com/downloads
2. Open a terminal in the project folder:
   ```cmd
   cd C:\Projects\expense-tracker
   ```
3. Initialize Git and push:
   ```cmd
   git init
   git add .
   git commit -m "Initial commit"
   ```
4. Go to https://github.com → Sign in → click **+** → **New repository**
5. Name it `expense-tracker` → click **Create repository**
6. Copy the URL (e.g. `https://github.com/yourname/expense-tracker.git`)
7. Back in the terminal:
   ```cmd
   git remote add origin https://github.com/yourname/expense-tracker.git
   git branch -M main
   git push -u origin main
   ```

**On the other PC:**
1. Install Git: https://git-scm.com/downloads
2. Open a terminal:
   ```cmd
   cd C:\Projects
   git clone https://github.com/yourname/expense-tracker.git
   cd expense-tracker
   ```

---

### Method E: GitHub Drag & Drop (no terminal needed)

This is the **easiest GitHub method** — no Git commands required.

**Step 1 — Prepare the project folder:**
1. Open `C:\Projects\expense-tracker` in File Explorer
2. Delete the `target/` folder (right-click → Delete)

**Step 2 — Create a GitHub repo (WITH a README):**
1. Go to https://github.com → Sign in (or create a free account at https://github.com/signup)
2. Click the **+** button (top right) → **New repository**
3. Repository name: `expense-tracker`
4. Keep it **Public** (or Private if you want)
5. ✅ Check **"Add a README file"** ← this is important! Without it, you won't see the upload button
6. Click **Create repository**
7. You'll see a page showing your repo with a `README.md` file — this is correct

**Step 3 — Upload files by drag & drop:**
1. On the repo page, click **Add file** → **Upload files**
2. You'll see a page with a large area saying **"Drag files here"**
3. Open a **separate** File Explorer window → go to `C:\Projects\expense-tracker`
4. Select **all files and folders inside** the folder:
   - Click on any file → press **Ctrl+A** to select everything
   - ⚠️ Make sure `target/` folder is already deleted
   - ⚠️ Select the **contents inside** the folder, NOT the `expense-tracker` folder itself
5. **Drag** all the selected files from File Explorer **into** the browser upload area
6. Wait — you'll see file names appearing one by one (this may take 30-60 seconds)
7. Scroll down to the bottom of the page
8. In the commit message box, type: `Upload project files`
9. Make sure **"Commit directly to the main branch"** is selected
10. Click the green **Commit changes** button
11. Done! Your project is now on GitHub

> 💡 The README.md from your project will replace the auto-generated one — that's fine.

**Step 4 — Download on the other PC:**
1. Open a browser on the other PC
2. Go to `https://github.com/yourname/expense-tracker` (replace `yourname` with your GitHub username)
3. Click the green **Code** button
4. Click **Download ZIP**
5. Save the ZIP file
6. Right-click the ZIP → **Extract All** → choose `C:\Projects\`
7. You'll get a folder like `expense-tracker-main` — rename it to `expense-tracker`

> 💡 GitHub allows max 100 files per drag-and-drop upload. This project has ~40 files so you'll be fine in one go.

---

### Method F: Shared Network Folder (same WiFi)
1. On this PC: right-click `expense-tracker` folder → **Properties** → **Sharing** → **Share**
2. Add **Everyone** → click **Share**
3. Note the network path shown (e.g. `\\YOUR-PC-NAME\expense-tracker`)
4. On the other PC: open File Explorer → type the network path in the address bar → **Enter**
5. Copy the folder to `C:\Projects\`

---

> ✅ After transferring, go to **Step 2** below to install Java and MySQL on the other PC.

---

## Step 2 → Install Java 17

You need Java JDK 17 or newer.

### Download (pick any one — all free):
- **Eclipse Temurin (recommended):** https://adoptium.net/
- **Amazon Corretto:** https://aws.amazon.com/corretto/
- **Oracle JDK:** https://www.oracle.com/java/technologies/downloads/

### Install on Windows:
1. Run the installer
2. ✅ Check **"Add to PATH"** and **"Set JAVA_HOME"** during installation
3. Finish the installer

### Install on Linux:
```bash
sudo apt update && sudo apt install openjdk-17-jdk
```

### Install on macOS:
```bash
brew install openjdk@17
```

### Verify it works:
Open a **new** terminal/command prompt and run:
```bash
java -version
```
You should see something like: `openjdk version "17.x.x"`

> ❌ If you see `"java is not recognized"`, the PATH is not set. On Windows: go to **System Properties → Environment Variables → System Variables → Path → Edit → Add** the path to your JDK's `bin` folder (e.g. `C:\Program Files\Eclipse Adoptium\jdk-17.0.x\bin`). Then open a **new** terminal.

---

## Step 3 → Install MySQL 8

You need MySQL Community Server (free).

### Download:
https://dev.mysql.com/downloads/mysql/

### Install on Windows:
1. Download the **MySQL Installer**: https://dev.mysql.com/downloads/installer/
2. Run it → choose **"MySQL Server"** (you don't need other tools)
3. Set a **root password** — **remember it!** (e.g. `MyPass123`)
4. ✅ Check **"Start MySQL Server at System Startup"**
5. Finish

### Install on Linux:
```bash
sudo apt update
sudo apt install mysql-server
sudo systemctl start mysql
sudo mysql_secure_installation
```

### Install on macOS:
```bash
brew install mysql
brew services start mysql
mysql_secure_installation
```

### Verify it works:
```bash
mysql -u root -p
```
Type your password. If you see the `mysql>` prompt, it's working. Type `exit` to quit.

> ❌ If you see `"mysql is not recognized"`, add MySQL's `bin` folder to your PATH (e.g. `C:\Program Files\MySQL\MySQL Server 8.0\bin`).

---

## Step 4 → Update Your Database Password in the Project

Open the file `src/main/resources/application.yml` in any text editor (Notepad, VS Code, etc.).

Find these lines:
```yaml
spring:
  datasource:
    url: jdbc:mysql://localhost:3306/expense_tracker?createDatabaseIfNotExist=true&useSSL=false&serverTimezone=UTC
    username: root
    password: root
```

Change `username` and `password` to match **your** MySQL credentials:
```yaml
    username: root            # your MySQL username
    password: MyPass123       # the password you set during MySQL installation
```

Save the file.

> 📝 The database `expense_tracker` and all tables are created **automatically** when the app starts — you don't need to run any SQL manually.

---

## Step 5 → Build the Project

Open a terminal/command prompt and navigate to the project folder:
```cmd
cd C:\Projects\expense-tracker
```

Run the build (Maven is **included** in the project — no need to install it):

**Windows:**
```cmd
mvnw.cmd clean install -DskipTests
```

**Linux/macOS:**
```bash
chmod +x mvnw
./mvnw clean install -DskipTests
```

Wait for it to finish. You should see:
```
BUILD SUCCESS
```

> ❌ If the build fails with download errors, check your **internet connection**. All dependencies are downloaded from Maven Central (public, free).

---

## Step 6 → Start the Application

**Windows:**
```cmd
mvnw.cmd spring-boot:run
```

**Linux/macOS:**
```bash
./mvnw spring-boot:run
```

Wait until you see:
```
Started ExpenseTrackerApplication in X.XX seconds
```

The app is now running at: **http://localhost:8080**

> ❌ If you see `"Port 8080 already in use"`, another app is using that port. Change the port in `src/main/resources/application.yml`:
> ```yaml
> server:
>   port: 9090
> ```

---

## Step 7 → Test the API

Open another terminal (keep the app running in the first one).

### 7a. Register a user
```bash
curl -X POST http://localhost:8080/api/auth/register -H "Content-Type: application/json" -d "{\"username\":\"john\",\"email\":\"john@example.com\",\"password\":\"secret123\",\"firstName\":\"John\",\"lastName\":\"Doe\"}"
```

You'll get a response like:
```json
{
  "token": "eyJhbGciOiJIUzM4NCJ9...",
  "username": "john",
  "email": "john@example.com"
}
```

### 7b. Copy the token
Copy the long `token` value from the response above. You'll use it in every request below.

### 7c. Create a category
Replace `YOUR_TOKEN` with the token you copied:
```bash
curl -X POST http://localhost:8080/api/categories -H "Authorization: Bearer YOUR_TOKEN" -H "Content-Type: application/json" -d "{\"name\":\"Food\",\"description\":\"Food and dining\"}"
```

### 7d. Create an expense
```bash
curl -X POST http://localhost:8080/api/expenses -H "Authorization: Bearer YOUR_TOKEN" -H "Content-Type: application/json" -d "{\"amount\":25.50,\"description\":\"Lunch\",\"expenseDate\":\"2026-02-28\",\"categoryId\":1}"
```

### 7e. View all expenses
```bash
curl http://localhost:8080/api/expenses -H "Authorization: Bearer YOUR_TOKEN"
```

### 7f. View expense summary
```bash
curl "http://localhost:8080/api/expenses/summary" -H "Authorization: Bearer YOUR_TOKEN"
```

### 7g. Stop the application
Go back to the first terminal and press `Ctrl + C`.

---

## Step 8 → Run Tests (Optional)

Tests use an in-memory database — MySQL is NOT needed for tests.

**Windows:**
```cmd
mvnw.cmd test
```

**Linux/macOS:**
```bash
./mvnw test
```

---

## Step 9 → Install IntelliJ IDEA (Optional but Recommended)

IntelliJ IDEA is the best IDE for Java/Spring Boot projects.

### Download:
https://www.jetbrains.com/idea/download/

Pick one:
| Edition | Price | Good for |
|---------|-------|----------|
| **Community Edition** | Free | Java, Maven — enough for this project |
| **Ultimate Edition** | Paid (30-day free trial) | Spring Boot support, database tools, REST client |

### Install on Windows:
1. Download the `.exe` installer from the link above
2. Run the installer
3. ✅ Check **"Add launchers dir to the PATH"**
4. ✅ Check **"Add 'Open Folder as Project'"**
5. ✅ Check **".java"** under file associations
6. Click **Install** → Finish
7. Restart your PC if prompted

### Install on Linux:
```bash
sudo snap install intellij-idea-community --classic
```

### Install on macOS:
```bash
brew install --cask intellij-idea-ce
```
Or download the `.dmg` from the website.

### Open the Project in IntelliJ:
1. Open IntelliJ IDEA
2. Click **Open** (not "New Project")
3. Browse to the `expense-tracker` folder → select it → click **OK**
4. IntelliJ will detect `pom.xml` and ask **"Trust and Open Maven Project?"** → click **Trust Project**
5. Wait for IntelliJ to download all dependencies (progress bar at the bottom — may take a few minutes on first load)
6. Once done, all red underlines in the code should disappear

### Run the App from IntelliJ:
1. Open `src/main/java/com/expense/tracker/ExpenseTrackerApplication.java`
2. Click the green ▶ button next to `public static void main`
3. Select **Run 'ExpenseTrackerApplication'**
4. The app starts — check the **Run** panel at the bottom for logs

### Run Tests from IntelliJ:
1. Right-click the `src/test` folder in the Project panel
2. Click **Run 'All Tests'**

### Useful IntelliJ Settings:
- **Enable Lombok:** Go to **File → Settings → Plugins** → search **Lombok** → Install → Restart
- **Auto-import:** **File → Settings → Editor → General → Auto Import** → ✅ check both options
- **Reload Maven:** Right-click `pom.xml` in Project panel → **Maven → Reload Project**

> 💡 If you see red errors everywhere after opening the project, right-click `pom.xml` → **Maven → Reload Project** and wait for it to finish.

---

## Quick Reference

### What you need to install

| # | What | Where to Download | Required? |
|---|------|-------------------|-----------|
| 1 | Java JDK 17+ | https://adoptium.net/ | ✅ Yes |
| 2 | MySQL 8.0+ | https://dev.mysql.com/downloads/mysql/ | ✅ Yes |
| 3 | Maven | — | ❌ Included in project |
| 4 | IntelliJ IDEA | https://www.jetbrains.com/idea/download/ | ❌ Optional (Community Edition is free) |

### What you need to configure

| # | What | Where |
|---|------|-------|
| 1 | MySQL password | `src/main/resources/application.yml` → `spring.datasource.password` |

### Commands cheat sheet

| Action | Windows | Linux/macOS |
|--------|---------|-------------|
| Build | `mvnw.cmd clean install -DskipTests` | `./mvnw clean install -DskipTests` |
| Run | `mvnw.cmd spring-boot:run` | `./mvnw spring-boot:run` |
| Test | `mvnw.cmd test` | `./mvnw test` |
| Stop | `Ctrl + C` | `Ctrl + C` |

---

## Troubleshooting

| Problem | Fix |
|---------|-----|
| `"java is not recognized"` | Java is not installed or not in PATH. Reinstall and check **"Add to PATH"**. Open a **new** terminal after installing. |
| `"mvnw.cmd is not recognized"` | You're not in the project folder. Run `cd C:\Projects\expense-tracker` first. |
| `"Access denied for user 'root'"` | Wrong MySQL password in `application.yml`. Update `password` to match your MySQL password. |
| `"Can't connect to MySQL server"` | MySQL is not running. **Windows:** open `services.msc` → find MySQL → Start. **Linux:** `sudo systemctl start mysql`. **macOS:** `brew services start mysql`. |
| `"Port 8080 already in use"` | Change port in `application.yml` → `server: port: 9090`. |
| Build fails downloading jars | Check internet connection. All jars come from https://repo.maven.apache.org (public, free). |

