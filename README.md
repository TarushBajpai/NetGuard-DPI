# NetGuard-DPI

[Note that the dpi engine is a seperate project which is used as a mavern deoendency in this project , this project just take that dpi output and present on a web dashboard
you can find the dpi engine repo here: https://github.com/TarushBajpai/DPI-Engine-Java]

**A Deep Packet Inspection Engine for Network Traffic Analysis and Security Monitoring**

NetGuard-DPI is a network traffic analysis and security monitoring system that uses Deep Packet Inspection (DPI) to analyze captured network packets, identify communication flows, and detect potentially suspicious network activity.

The system integrates a Java-based DPI Engine with a Spring Boot backend and MySQL database to process uploaded PCAP files, track network flows, generate security alerts, and store analysis results.

## Features

- **PCAP File Upload:** Upload network packet capture files (`.pcap`) for analysis.
- **Deep Packet Inspection:** Parse captured packets and extract relevant network information.
- **Packet Analysis:** Analyze supported network protocols and packet details.
- **Network Flow Tracking:** Group packets into network flows and calculate traffic statistics.
- **Security Monitoring:** Apply predefined security rules to identify potentially suspicious traffic.
- **Alert Generation:** Generate alerts with severity levels when security rules are triggered.
- **Database Persistence:** Store capture sessions, network flows, security rules, and alerts in MySQL.
- **Duplicate Analysis Prevention:** Prevent an already analyzed capture session from being analyzed again.

## Technology Stack

| Component | Technology |
|---|---|
| Programming Language | Java |
| Backend Framework | Spring Boot |
| Build Tool | Maven |
| Database | MySQL |
| Database Integration | Spring Data JPA / Hibernate |
| API Testing | Postman |
| Packet Capture Format | PCAP |
| Version Control | Git and GitHub |

## System Architecture

The application follows this workflow:

```text
          PCAP File Upload
                 |
                 v
        Spring Boot Backend
                 |
                 v
          DPI Engine
                 |
        +--------+--------+
        |                 |
        v                 v
   Packet Parsing    Flow Tracking
        |                 |
        +--------+--------+
                 |
                 v
          Security Rules
                 |
                 v
          Alert Generation
                 |
                 v
          MySQL Database
                 |
                 v
       Analysis Results / APIs
```

## Project Structure

```text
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
│   │           └── application.properties
│   │
│   └── pom.xml
│
├── .gitignore
└── README.md
```

The DPI Engine is maintained as a separate Java project and integrated into the backend as a Maven dependency.

## Security Rules

The current DPI Engine includes predefined rules for detecting:

- **High Traffic:** Detects flows exceeding a configured traffic threshold.
- **High Packet Rate:** Identifies flows with a high packet transmission rate.
- **Suspicious Ports:** Flags traffic involving configured suspicious ports.

Generated alerts contain information such as alert type, severity, source IP, destination IP, protocol, and message.

## Database Design

The application uses MySQL to store the analysis data.

| Table | Purpose |
|---|---|
| `capture_session` | Stores uploaded PCAP file and analysis session information. |
| `network_flow` | Stores network flow details and traffic statistics. |
| `security_rule` | Stores security rules and their configurations. |
| `alert` | Stores security alerts generated during analysis. |

## REST API Endpoints

The backend exposes REST APIs for managing capture sessions, network flows, security rules, and alerts.

| Method | Endpoint | Description |
|---|---|---|
| GET | `/api/sessions` | Retrieve capture sessions |
| POST | `/api/sessions/upload` | Upload a PCAP file |
| POST | `/api/sessions/{id}/analyze` | Analyze an uploaded session |
| GET | `/api/flows` | Retrieve network flows |
| GET | `/api/flows/session/{id}` | Retrieve flows for a session |
| GET | `/api/rules` | Retrieve security rules |
| POST | `/api/rules` | Create a security rule |
| GET | `/api/rules/{id}` | Retrieve a specific rule |
| GET | `/api/alerts` | Retrieve security alerts |
| GET | `/api/alerts/session/{id}` | Retrieve alerts for a session |

## Getting Started

### Prerequisites

Make sure you have the following installed:

- Java Development Kit (JDK)
- Apache Maven
- MySQL Server
- IntelliJ IDEA or another Java IDE
- Postman (optional, for API testing)

### 1. Clone the Repository

```bash
git clone https://github.com/TarushBajpai/NetGuard-DPI.git
```

```bash
cd NetGuard-DPI
```

### 2. Set Up the Database

Create a MySQL database:

```sql
CREATE DATABASE dpi_engine;
```

Configure your database connection in:

`dpi-backend/src/main/resources/application.properties`

Use your own MySQL username and password. Do not commit database credentials to GitHub.

### 3. Set Up the DPI Engine

The DPI Engine is maintained separately from this repository.

Build and install the DPI Engine into your local Maven repository before running the backend. Ensure its Maven dependency is available to the backend project.

### 4. Run the Backend

Navigate to the backend directory:

```bash
cd dpi-backend
```

Build the application:

```bash
mvn clean install
```

Run the Spring Boot application:

```bash
mvn spring-boot:run
```

The backend APIs will be available at:

```text
http://localhost:8080
```

## Testing

You can use Postman to test the REST APIs.

A typical analysis workflow is:

1. Upload a PCAP file using `/api/sessions/upload`.
2. Note the generated capture session ID.
3. Send a POST request to `/api/sessions/{id}/analyze`.
4. Retrieve the generated network flows.
5. Retrieve security alerts associated with the session.

## Future Enhancements

- Interactive web-based monitoring dashboard.
- Real-time network traffic monitoring.
- Additional intrusion detection rules.
- Advanced traffic visualization and reporting.
- Enhanced security analysis and alert management.

## Author

**Tarush Bajpai**

B.Tech Computer Science and Engineering

GitHub: [TarushBajpai](https://github.com/TarushBajpai)

---

*NetGuard-DPI — Deep Packet Inspection for Network Traffic Analysis and Security Monitoring.*
