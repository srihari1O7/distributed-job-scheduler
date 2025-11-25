# Distributed Job Scheduler

A high-performance Job Scheduler built with **Java Spring Boot** and **Quartz**.  
It supports **Distributed Locking (Clustering)**, allowing multiple servers to run in parallel **without executing the same job twice**.

---

## Features
* **Dynamic Scheduling:** Create jobs using Cron expressions via REST API.
* **Distributed Locking:** Uses MySQL row-level locking to coordinate multiple nodes.
* **Persistent Jobs:** Jobs survive restarts because Quartz stores them in the database.
* **Execution History:** Stores each job run (success/failure) in a history table.

---

## Tech Stack
* Java 17  
* Spring Boot 3  
* MySQL Database  
* Quartz Scheduler (Clustered Mode)

---

## Quick Start

### 1. Database Setup

Run this inside MySQL:

```sql
CREATE DATABASE job_scheduler_db;
```

Quartz will auto-create all `QRTZ_` tables on startup.

---

### 2. Configuration

Ensure your database credentials in  
`src/main/resources/application.yml` are correct:

```yaml
spring:
  datasource:
    username: root
    password: root   # Change this if needed
```

---

### 3. Run the Application

1. Open Eclipse  
2. Right-click `JobSchedulerApplication.java`  
3. Click **Run As → Java Application**

---

## How to Use (API)

### 1. Schedule a New Job

**POST**  
`http://localhost:8080/api/jobs/schedule`

**Body (JSON):**

```json
{
  "jobName": "ReportGeneration",
  "groupName": "Reports",
  "cronExpression": "0/10 * * * * ?"
}
```

**Result:**  
`Job scheduled successfully!`

---

### 2. View Execution History

Run this in MySQL Workbench:

```sql
SELECT * FROM job_history;
```

**Result:**  
Shows job name, status, timestamp, etc.

---

## Testing Distributed Locking

1. Run instance 1 on port 8080  
2. Run instance 2 on port 8081  
   (set `server.port=8081` in `application.yml`)  
3. Schedule a job  
4. Observe:

- Only ONE server executes each job
- Even though multiple instances are running

This confirms **Quartz Clustering** is working properly.

