
# ✨ AI Writing Coach

An **AI-powered web application** that analyzes written text and provides **grammar feedback, writing insights, and improvement suggestions** using **Natural Language Processing (NLP)**.
This project demonstrates **full-stack development** and **Java–Python integration**.

---

## 📌 Project Overview

**AI Writing Coach** helps users improve their writing by identifying grammar issues and suggesting improvements in real time.
It combines the robustness of **Spring Boot** with the AI capabilities of **Python NLP**, connected through a REST-based architecture.

---

## 🎯 Key Features

* ✍️ Analyze user-written text
* 🧠 AI-based grammar and language analysis
* 🔍 Highlight grammar issues with explanations
* 🔗 Seamless Java ↔ Python integration
* 🌐 REST API-based architecture
* ⚠️ Input validation and error handling
* 🎨 Simple and interactive UI

---

## 🧩 System Architecture

```
Frontend (HTML + CSS + JavaScript)
        |
        |  POST /api/analyze
        v
Spring Boot Backend (Java)
        |
        |  ProcessBuilder
        v
Python NLP Module
        |
        v
JSON Analysis Result
        |
        v
Frontend Display
```

---

## 🛠️ Tech Stack

### 🔹 Frontend

* HTML5
* CSS3
* JavaScript (Fetch API)

### 🔹 Backend

* Java
* Spring Boot
* REST APIs
* Maven

### 🔹 AI / NLP

* Python
* NLP grammar analysis library
* JSON processing

### 🔹 Integration

* Java `ProcessBuilder`
* Python Virtual Environment (venv)

### 🔹 Tools

* VS Code
* Git & GitHub
* Postman
* Chrome DevTools

---

## 🔁 Application Workflow

1. User enters text in the frontend
2. JavaScript sends a POST request to Spring Boot API
3. Spring Boot invokes Python NLP script using `ProcessBuilder`
4. Python analyzes the text and generates a JSON response
5. Java returns the response to the frontend
6. Frontend displays grammar issues and suggestions

---

## 🧠 NLP Logic Used

* Tokenization (splitting text into words)
* Rule-based grammar checking
* Pattern matching for grammatical errors
* Offset-based error highlighting
* Structured JSON response generation

---

## ⚙️ Installation & Setup

### ✅ Prerequisites

* Java 8 or higher
* Python 3.x
* Maven
* Git

---

### 🔹 Backend Setup (Spring Boot)

```bash
git clone https://github.com/your-username/ai-writing-coach.git
cd ai-writing-coach
mvn clean install
mvn spring-boot:run
```

Backend runs at:

```
http://127.0.0.1:8080
```

---

### 🔹 Python Setup

```bash
cd ai_module_python
python -m venv venv
venv\Scripts\activate
pip install -r requirements.txt
```

---

### 🔹 Frontend Setup

Open:

```
frontend_web/index.html
```

using **Live Server** or directly in the browser.

---

## ⭐ Acknowledgements

* Spring Boot Documentation
* Python NLP community
* Open-source grammar analysis tools

---

## 📜 License

This project is for **educational and academic purposes**.

---

