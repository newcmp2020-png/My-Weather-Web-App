\# 🌦️ My Weather Web App



A responsive Weather Forecast Web Application built using HTML, CSS, JavaScript, Java Servlet, JSP and OpenWeatherMap API.



This application allows users to search for weather information of different cities and displays real-time weather details such as temperature, humidity, wind speed and weather conditions.


## 🌐 Live Demo

**Try the application here:** [My Weather Web App](https://my-weather-web-app-n48c.onrender.com/)

The application is deployed on Render using Docker and Apache Tomcat.


\## ✨ Features



\- Search weather by city name.

\- Display real-time temperature.

\- Show humidity and wind speed.

\- Display current weather conditions.

\- Show local date and time of the searched city.

\- Dynamic weather icons based on weather conditions.

\- Responsive and user-friendly interface.



## 📸 Screenshots

### 🏠 Homepage

![Weather App Homepage](screenshots/home.webp)

### 🌤️ Weather Result

![Weather Result - Surat](screenshots/weather-result.webp)

## 👨‍💻 Author & Team Lead

**RK** — Team Lead



\## 🛠️ Technologies Used



| Technology | Purpose |

|---|---|

| HTML5 | Web page structure |

| CSS3 | Styling and layout |

| JavaScript | Frontend functionality |

| Java | Backend logic |

| Java Servlet | Handle HTTP requests |

| JSP | Display dynamic weather data |

| Gson | Parse JSON weather response |

| OpenWeatherMap API | Fetch weather information |

| Apache Tomcat | 10.1.x – Web server |

| Docker | Containerization |

| Render | Cloud deployment |

| Git & GitHub | Version control |

| Eclipse IDE | Development environment |


### Deployment & DevOps
- Docker – Containerization
- Render – Cloud Deployment
- Git & GitHub – Version Control and Source Code Management



\## 📂 Project Structure



```text

MyWeatherApp/

│

├── src/

│   └── main/

│       ├── java/

│       │   └── MyPackage/

│       │       └── MyServlet.java

│       │

│       └── webapp/

│           ├── index.html

│           ├── index.jsp

│           ├── style.css

│           ├── myScript.js

│           ├── images/

│           ├── META-INF/

│           └── WEB-INF/

│               └── lib/

│                   └── gson-2.8.5.jar

│
├── .env.example
├── .gitignore
└── README.md
├── .dockerignore
├── Dockerfile
├── MyWeatherApp.war
├── .env.example
├── .gitignore
└── README.md

```



\## ⚙️ Requirements



Before running this project, make sure you have:



\- Java JDK installed.

\- Eclipse IDE (Enterprise Java and Web Developers).

\- Apache Tomcat 10.1.36.

\- OpenWeatherMap API key.



\## 🚀 How to Run



1\. Clone this repository:



```bash

git clone https://github.com/newcmp2020-png/My-Weather-Web-App.git

```



2\. Open Eclipse IDE.



3\. Import the project into Eclipse as an existing project.



4\. Configure Apache Tomcat 10.1.36 in Eclipse.



5\. Set the `OPENWEATHER\_API\_KEY` environment variable in the Tomcat server's Run Configuration.



6\. Run the project on the Tomcat server.



7\. Open the application in your browser:



```text

http://localhost:8080/MyWeatherApp/

```



\## 🔐 API Key Configuration



This project uses the OpenWeatherMap API to fetch weather information.



For security reasons, the API key is not included in this repository.



Set your API key as an environment variable:



```text

OPENWEATHER\_API\_KEY=your\_api\_key\_here

```



Note :- Never upload your actual API key or `.env` file to GitHub.


## 🚀 Deployment

This application is deployed on **Render** using **Docker** and **Apache Tomcat 10.1**.

- Runtime: Java 21
- Application Server: Apache Tomcat 10.1
- Containerization: Docker
- Hosting Platform: Render
- Deployment Source: GitHub (`main` branch)
- Application Package: `MyWeatherApp.war`

**Live URL:** https://my-weather-web-app-n48c.onrender.com/





Developed as a Java Web Development project to practice frontend development, Java Servlet, JSP, API integration and backend fundamentals.

