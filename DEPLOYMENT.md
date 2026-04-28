# Smart City Backend - Deployment Guide

## 🚀 Deploy to Railway (Recommended - 5 Minutes)

### Step 1: Connect GitHub Repository
1. Go to [Railway.app](https://railway.app)
2. Click **"Start a New Project"**
3. Select **"Deploy from GitHub repo"**
4. Authorize Railway to access your GitHub account
5. Select repo: `Mbhagyaratnasiri/smartcity-backend`

### Step 2: Configure Deployment
1. Railway detects `Dockerfile` automatically ✓
2. Click **"Deploy Now"**
3. Wait 2-3 minutes for build and deployment

### Step 3: Get Your Live URL
Once deployed:
- Go to **"Settings"** tab
- Under **"Domains"**, copy your deployment URL
- Format: `https://smartcity-backend-[random].railway.app`

**Example URL**: `https://smartcity-backend-production.railway.app`

---

## 📋 Quick Start Commands

### Test Locally with Docker
```bash
cd c:\Users\SIRI\Downloads\projects\smartcity-backend
docker-compose up --build
# Backend runs on http://localhost:8080
```

### Build Docker Image Manually
```bash
docker build -t smartcity-backend:latest .
docker run -p 8080:8080 smartcity-backend:latest
```

---

## 🔗 Environment Variables (if needed)
Create a `.env.production` file:
```
SPRING_PROFILES_ACTIVE=prod
SERVER_PORT=8080
```

---

## ✅ Deployment Checklist

- [x] Dockerfile created ✓
- [x] Procfile created ✓
- [x] GitHub Actions workflow ready ✓
- [x] Docker Compose for local testing ✓
- [ ] Push code to GitHub
- [ ] Connect to Railway.app
- [ ] Deploy

---

## 🎯 Your Deployment URLs (once live)

| Environment | URL |
|-------------|-----|
| Local Development | http://localhost:8080 |
| Railway Production | `https://smartcity-backend-[projectid].railway.app` |
| Frontend | http://localhost:3000 |

---

## 📞 Need Help?
- Railway Docs: https://docs.railway.app
- GitHub Actions: https://github.blog/changelog/2022-11-09-faster-deployments-with-github-actions-environments/
