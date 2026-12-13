NetGuard-DPI

Deep Packet Inspection Engine for Network Traffic Analysis and Security Monitoring

NetGuard-DPI is a network traffic analysis and security monitoring system that uses Deep Packet Inspection (DPI) to analyze captured network packets, identify communication flows, and detect potentially suspicious network activity.

The project integrates a separately developed Java-based DPI Engine with a Spring Boot backend and MySQL database. It allows users to upload PCAP files, process network traffic, track communication flows, generate security alerts, and visualize analysis results through a web-based dashboard.

The DPI Engine is maintained as an independent project and integrated into NetGuard-DPI as a Maven dependency.

DPI Engine Repository: "DPI-Engine-Java" (https://github.com/TarushBajpai/DPI-Engine-Java)

Features

- PCAP File Upload: Upload network packet capture files (".pcap") for analysis.
- Deep Packet Inspection: Parse captured packets and extract relevant network information.
- Packet Analysis: Analyze supported network protocols and packet details.
- Network Flow Tracking: Group packets into network flows and calculate traffic statistics.
- Security Monitoring: Apply predefined security rules to identify potentially suspicious traffic.
- Alert Generation: Generate security alerts with severity levels when configured rules are triggered.
- Database Persistence: Store capture sessions, network flows, security rules, and alerts in MySQL.
- Web-Based Dashboard: Monitor network traffic, capture sessions, network flows, and security alerts through an interactive dashboard.
- Traffic Analytics: Visualize network traffic statistics and protocol distribution using charts.
- Automatic Dashboard Refresh: Periodically refresh dashboard data to display updated analysis results.
- Duplicate Analysis Prevention: Prevent an already analyzed capture session from being analyzed again.

Technology Stack

Component| Technology
Programming Language| Java
Backend Framework| Spring Boot
Build Tool| Maven
Database| MySQL
Database Integration| Spring Data JPA / Hibernate
Frontend| HTML, CSS, JavaScript
UI Framework| Bootstrap 5
Data Visualization| Chart.js
API Testing| Postman
Packet Capture Format| PCAP
Version Control| Git and GitHub

System Architecture

NetGuard-DPI follows a layered architecture in which the DPI Engine handles packet inspection, the Spring Boot backend manages application logic and database operations, and the frontend dashboard presents the analysis results.

Architecture Workflow

             User
              |
              v
       Web Dashboard
       HTML / CSS / JS
              |
              v
       Spring Boot Backend
              |
       PCAP File Upload
              |
              v
          DPI Engine
        (Maven Dependency)
              |
       +------+------+
       |             |
       v             v
  Packet Parsing  Flow Tracking
       |             |
       +------+------+
              |
              v
       Security Analysis
              |
              v
       Alert Generation
              |
              v
         MySQL Database
              |
              v
        REST API Layer
              |
              v
       Web Dashboard

Project Structure

NetGuard-DPI/
│
├── dpi-backend/
│   ├── src/
│   │   └── main/
│   │       ├── java/
│   │       │   └── com/tarush/dpi_backend/
│   │       │       ├── controller/
│   │       │       ├── entity/
│   │       │       ├── repository/
│   │       │       └── service/
│   │       │
│   │       └── resources/
│   │           ├── application.properties
│   │           └── static/
│   │               ├── index.html
│   │               ├── css/
│   │               │   └── style.css
│   │               └── js/
│   │                   └── dashboard.js
│   │
│   └── pom.xml
│
├── .gitignore
└── README.md

Note: The DPI Engine is maintained in a separate repository and included in the backend as a Maven dependency. Its source code is not duplicated inside this repository.

DPI Engine and Security Rules

The DPI Engine is responsible for inspecting captured network packets, extracting packet information, and tracking network flows.

The integrated system supports the following security rules:

- High Traffic: Detects network flows exceeding a configured traffic threshold.
- High Packet Rate: Identifies flows with a high packet transmission rate.
- Suspicious Ports: Flags traffic involving configured suspicious ports.

When a security rule is triggered, an alert is generated with information such as alert type, severity, source IP, destination IP, protocol, and message.

Database Design

The application uses MySQL to persist network analysis information.

Table| Purpose
"capture_session"| Stores uploaded PCAP file and analysis session information.
"network_flow"| Stores network flow details and traffic statistics.
"security_rule"| Stores security rules and their configurations.
"alert"| Stores security alerts generated during analysis.

Web Dashboard

NetGuard-DPI provides a web-based dashboard served directly by the Spring Boot application.

The dashboard includes:

- Overview: Displays key network monitoring statistics.
- Traffic Analytics: Visualizes network traffic and protocol distribution.
- Capture Sessions: Displays uploaded PCAP files and their analysis status.
- Network Flows: Displays identified network communication flows.
- Security Alerts: Displays alerts generated by security rules.
- Security Rules: Displays configured security monitoring rules.

Dashboard data is retrieved through backend REST APIs and periodically refreshed.

REST API Endpoints

The Spring Boot backend exposes REST APIs for managing capture sessions, network flows, security rules, and alerts.

Method| Endpoint| Description
GET| "/api/sessions"| Retrieve capture sessions
POST| "/api/sessions/upload"| Upload a PCAP file
POST| "/api/sessions/{id}/analyze"| Analyze an uploaded session
GET| "/api/flows"| Retrieve network flows
GET| "/api/flows/session/{id}"| Retrieve flows for a session
GET| "/api/rules"| Retrieve security rules
POST| "/api/rules"| Create a security rule
GET| "/api/rules/{id}"| Retrieve a specific rule
GET| "/api/alerts"| Retrieve security alerts
GET| "/api/alerts/session/{id}"| Retrieve alerts for a session

Getting Started

Prerequisites

Make sure you have the following installed:

- Java Development Kit (JDK)
- Apache Maven
- MySQL Server
- IntelliJ IDEA or another Java IDE
- Postman (optional, for API testing)

1. Clone the Repository

git clone https://github.com/TarushBajpai/NetGuard-DPI.git

cd NetGuard-DPI

2. Set Up the Database

Create a MySQL database:

CREATE DATABASE dpi_engine;

Configure the database connection in:

"dpi-backend/src/main/resources/application.properties"

Provide your own database username and password through the environment variables:

- "DB_USERNAME"
- "DB_PASSWORD"

Do not commit database credentials to GitHub.

3. Set Up the DPI Engine

The DPI Engine is maintained separately:

"https://github.com/TarushBajpai/DPI-Engine-Java" (https://github.com/TarushBajpai/DPI-Engine-Java)

Clone the DPI Engine repository and build and install it into your local Maven repository:

git clone https://github.com/TarushBajpai/DPI-Engine-Java.git
cd DPI-Engine-Java
mvn clean install

Ensure that the engine's Maven coordinates match the dependency declared in the backend's "pom.xml".

4. Run the Backend

Navigate to the backend directory:

cd NetGuard-DPI/dpi-backend

Build the application:

mvn clean install

Run the Spring Boot application:

mvn spring-boot:run

The application will be available at:

Web Dashboard:

http://localhost:8080/

Backend APIs:

http://localhost:8080/api

Testing

Postman can be used to test the backend REST APIs.

A typical PCAP analysis workflow is:

1. Upload a PCAP file using "/api/sessions/upload".
2. Note the generated capture session ID.
3. Send a POST request to "/api/sessions/{id}/analyze".
4. Retrieve the generated network flows.
5. Retrieve the security alerts associated with the session.
6. Open the web dashboard to visualize the analysis results.

Future Enhancements

- Real-time network traffic monitoring.
- Additional intrusion detection and security rules.
- Advanced traffic visualization and reporting.
- Enhanced security analysis and alert management.

Author

Tarush Bajpai

B.Tech Computer Science and Engineering

GitHub: "TarushBajpai" (https://github.com/TarushBajpai)

DPI Engine: "DPI-Engine-Java" (https://github.com/TarushBajpai/DPI-Engine-Java)

---

NetGuard-DPI — Deep Packet Inspection for Network Traffic Analysis and Security Monitoring.