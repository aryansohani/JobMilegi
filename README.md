# 🚀 JobMilegi – Full Stack Job Portal

A full-stack job portal web application where users can browse jobs, apply with resumes, and admins can manage job listings and applications.

---

## 🛠️ Tech Stack

### 🔹 Backend
- Java (Spring Boot)
- Spring Data JPA
- MySQL
- JavaMailSender

### 🔹 Frontend
- React.js
- Axios
- Tailwind CSS

### 🔹 Tools & Deployment
- Docker
- Render (Backend)
- Railway (Database)
- Netlify (Frontend)

---

## ✨ Features

### 👤 User
- Register & Login
- View all jobs
- Search jobs (title/skills)
- Apply with resume upload
- Email notification on selection

### 🧑‍💼 Admin
- Add job
- Delete job
- View applicants
- Accept / Reject applications

---

## 📁 Project Structure

JobMilegi
│
├── backend
│ ├── controller
│ ├── service
│ ├── model
│ ├── repository
│ └── config
│
├── frontend
│ ├── components
│ ├── pages
│ └── services

---

## ⚙️ Local Setup

### 1️⃣ Clone Repo

git clone https://github.com/your-username/jobmilegi.git

cd jobmilegi


---

### 2️⃣ Backend Setup

#### Create MySQL DB

CREATE DATABASE jobportal_db;


#### Update `application.properties`

spring.datasource.url=jdbc:mysql://localhost:3306/jobportal_db
spring.datasource.username=root
spring.datasource.password=root


#### Run Backend

mvn spring-boot:run


👉 Runs on: `http://localhost:8080`

---

### 3️⃣ Frontend Setup

cd frontend
npm install
npm start


👉 Runs on: `http://localhost:3000`

---

### 4️⃣ Axios Config

import axios from "axios";

const API = axios.create({
baseURL: "http://localhost:8080
"
});

export default API;


---

## 🌐 API Endpoints

### Users
- `POST /api/users/register`
- `POST /api/users/login`

### Jobs
- `GET /api/jobs/all`
- `POST /api/jobs/add`
- `DELETE /api/jobs/delete/{id}`
- `GET /api/jobs/search/title`
- `GET /api/jobs/search/skills`

### Applications
- `POST /api/applications/apply`
- `GET /api/applications/job/{jobId}`
- `PUT /api/applications/status/{id}`

---

## 📧 Email Feature

- Sends email when application is **ACCEPTED**
- Uses Gmail SMTP (works locally)

⚠️ Note:
- Gmail SMTP may fail on cloud platforms (Render)
- Recommended: SendGrid / Mailgun for production

---

## 🐳 Docker

### Build Image

docker build -t jobmilegi .


### Run Container

docker run -p 8080:8080 jobmilegi


---

## 🚀 Deployment

### Backend (Render)
- Deploy Docker image
- Add env variables

### Database (Railway)
- Use provided JDBC URL

### Frontend (Netlify)
- Deploy build folder

---

## ⚠️ Common Issues

### ❌ `/api/api` error
Fix Axios baseURL or API path

### ❌ CORS Error
Add:

@CrossOrigin(origins = "http://localhost:3000
")


### ❌ Email not sending
- Works locally
- Use SendGrid for production

---

## 📌 Future Improvements
- JWT Authentication
- Role-based access
- Better UI
- Email templates

---

## 👨‍💻 Author
Aryan Sohani

---

## 📜 License
For educational use
