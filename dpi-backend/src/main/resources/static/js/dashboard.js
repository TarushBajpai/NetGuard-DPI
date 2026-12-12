console.log("NetGuard-DPI dashboard initialized");

// ==========================================
// 1. CHART CONFIGURATION
// ==========================================

const trafficCanvas = document.getElementById("trafficChart");
const protocolCanvas = document.getElementById("protocolChart");

const chartTextColor = "#94a3b8";
const chartGridColor = "#263244";

const trafficChart = new Chart(trafficCanvas, {
  type: "bar",

  data: {
    labels: [],
    datasets: [
      {
        label: "Packets",
        data: [],
        backgroundColor: "rgba(59, 130, 246, 0.75)",
        borderColor: "#3b82f6",
        borderWidth: 1,
        borderRadius: 5,
      },
    ],
  },

  options: {
    responsive: true,
    maintainAspectRatio: false,
    animation: false,

    plugins: {
      legend: {
        labels: {
          color: chartTextColor,
        },
      },
    },

    scales: {
      x: {
        ticks: {
          color: chartTextColor,
          maxRotation: 45,
          minRotation: 0,
          autoSkip: true,
          maxTicksLimit: 10,
        },
        grid: {
          color: chartGridColor,
        },
      },

      y: {
        beginAtZero: true,
        ticks: {
          color: chartTextColor,
          precision: 0,
        },
        grid: {
          color: chartGridColor,
        },
      },
    },
  },
});

const protocolChart = new Chart(protocolCanvas, {
  type: "doughnut",

  data: {
    labels: [],
    datasets: [
      {
        data: [],
        backgroundColor: [
          "#3b82f6",
          "#a855f7",
          "#22c55e",
          "#f59e0b",
          "#ef4444",
          "#06b6d4",
        ],
        borderColor: "#111827",
        borderWidth: 2,
      },
    ],
  },

  options: {
    responsive: true,
    maintainAspectRatio: false,
    animation: false,

    plugins: {
      legend: {
        position: "bottom",
        labels: {
          color: chartTextColor,
          padding: 20,
        },
      },
    },
  },
});

// ==========================================
// 2. CHART UPDATE FUNCTIONS
// ==========================================

function updateTrafficChart(flows) {
  // Display only the latest 10 flows
  // Keep them in chronological order

  const recentFlows = [...flows].reverse().slice(0, 10).reverse();

  trafficChart.data.labels = recentFlows.map((flow) => `Flow ${flow.id}`);

  trafficChart.data.datasets[0].data = recentFlows.map((flow) =>
    Number(flow.packetCount || 0),
  );

  trafficChart.update();
}

function updateProtocolChart(flows) {
  const protocolCounts = {};

  flows.forEach((flow) => {
    const protocol = (flow.protocol || "UNKNOWN").toUpperCase();

    protocolCounts[protocol] = (protocolCounts[protocol] || 0) + 1;
  });

  protocolChart.data.labels = Object.keys(protocolCounts);

  protocolChart.data.datasets[0].data = Object.values(protocolCounts);

  protocolChart.update();
}

// ==========================================
// 3. COMMON TABLE HELPERS
// ==========================================

function createCell(value, className = "") {
  const cell = document.createElement("td");

  cell.textContent =
    value === null || value === undefined || value === "" ? "-" : value;

  if (className) {
    cell.className = className;
  }

  return cell;
}

function showEmptyState(tableBody, colspan, message) {
  tableBody.innerHTML = "";

  const row = document.createElement("tr");
  const cell = document.createElement("td");

  cell.colSpan = colspan;
  cell.className = "text-center empty-state";
  cell.textContent = message;

  row.appendChild(cell);
  tableBody.appendChild(row);
}

function createBadge(text, className) {
  const badge = document.createElement("span");

  badge.className = `badge ${className}`;
  badge.textContent = text;

  return badge;
}

function formatTimestamp(value) {
  if (!value) {
    return "N/A";
  }

  const date = new Date(value);

  if (Number.isNaN(date.getTime())) {
    return String(value);
  }

  return date.toLocaleString();
}

function formatBytes(value) {
  const bytes = Number(value);

  if (!Number.isFinite(bytes)) {
    return "0 bytes";
  }

  return `${bytes.toLocaleString()} bytes`;
}

// ==========================================
// 4. NETWORK FLOWS TABLE
// ==========================================

function updateFlowsTable(flows) {
  const tableBody = document.getElementById("flowsTable");

  if (!flows || flows.length === 0) {
    showEmptyState(
      tableBody,
      6,
      "No network flows found. Upload a PCAP file to begin analysis.",
    );

    return;
  }

  tableBody.innerHTML = "";

  // All flows, newest first
  const recentFlows = [...flows].reverse();

  recentFlows.forEach((flow) => {
    const row = document.createElement("tr");

    const source = `${flow.sourceIp || "-"}:${flow.sourcePort ?? "-"}`;

    const destination = `${flow.destinationIp || "-"}:${flow.destinationPort ?? "-"}`;

    row.appendChild(createCell(`#${flow.id}`));
    row.appendChild(createCell(source));
    row.appendChild(createCell(destination));
    row.appendChild(createCell(flow.protocol));
    row.appendChild(createCell(Number(flow.packetCount || 0).toLocaleString()));
    row.appendChild(createCell(formatBytes(flow.totalBytes)));

    tableBody.appendChild(row);
  });
}

// ==========================================
// 5. CAPTURE SESSIONS TABLE
// ==========================================

function updateSessionsTable(sessions) {
  const tableBody = document.getElementById("sessionsTable");

  if (!sessions || sessions.length === 0) {
    showEmptyState(tableBody, 4, "No capture sessions available.");

    return;
  }

  tableBody.innerHTML = "";

  const recentSessions = [...sessions].reverse();

  recentSessions.forEach((session) => {
    const row = document.createElement("tr");

    row.appendChild(createCell(`#${session.id}`));
    row.appendChild(createCell(session.fileName || "-"));
    row.appendChild(
      createCell(Number(session.totalPackets || 0).toLocaleString()),
    );

    const statusCell = document.createElement("td");

    const status = (session.status || "UNKNOWN").toUpperCase();

    const badgeClass =
      status === "ANALYZED" ? "bg-success" : "bg-warning text-dark";

    statusCell.appendChild(createBadge(status, badgeClass));

    row.appendChild(statusCell);

    tableBody.appendChild(row);
  });
}

// ==========================================
// 6. SECURITY ALERTS TABLE
// ==========================================

function updateAlertsTable(alerts) {
  const tableBody = document.getElementById("alertsTable");

  if (!alerts || alerts.length === 0) {
    showEmptyState(tableBody, 4, "No security alerts detected.");

    return;
  }

  tableBody.innerHTML = "";

  const recentAlerts = [...alerts].reverse();

  recentAlerts.forEach((alert) => {
    const row = document.createElement("tr");

    const severity = (alert.severity || "UNKNOWN").toUpperCase();

    let badgeClass = "bg-secondary";

    if (severity === "HIGH") {
      badgeClass = "bg-danger";
    } else if (severity === "MEDIUM") {
      badgeClass = "bg-warning text-dark";
    } else if (severity === "LOW") {
      badgeClass = "bg-success";
    }

    row.appendChild(createCell(`#${alert.id}`));
    row.appendChild(createCell(alert.message || "No message"));

    const severityCell = document.createElement("td");

    severityCell.appendChild(createBadge(severity, badgeClass));

    row.appendChild(severityCell);

    row.appendChild(createCell(formatTimestamp(alert.timestamp)));

    tableBody.appendChild(row);
  });
}

// ==========================================
// 7. SECURITY RULES TABLE
// ==========================================

function updateRulesTable(rules) {
  const tableBody = document.getElementById("rulesTable");

  if (!rules || rules.length === 0) {
    showEmptyState(tableBody, 5, "No security rules configured.");

    return;
  }

  tableBody.innerHTML = "";

  rules.forEach((rule) => {
    const row = document.createElement("tr");

    row.appendChild(createCell(`#${rule.id}`));
    row.appendChild(createCell(rule.ruleName));
    row.appendChild(createCell(rule.threshold));
    row.appendChild(createCell(rule.severity));

    const statusCell = document.createElement("td");

    const enabled = Boolean(rule.enabled);

    statusCell.appendChild(
      createBadge(
        enabled ? "ENABLED" : "DISABLED",
        enabled ? "bg-success" : "bg-secondary",
      ),
    );

    row.appendChild(statusCell);

    tableBody.appendChild(row);
  });
}

// ==========================================
// 8. DASHBOARD DATA LOADING
// ==========================================

let dashboardLoading = false;

async function loadDashboardStats() {
  // Prevent overlapping automatic refresh requests
  if (dashboardLoading) {
    return;
  }

  dashboardLoading = true;

  try {
    const [sessionsResponse, flowsResponse, alertsResponse, rulesResponse] =
      await Promise.all([
        fetch("/api/sessions"),
        fetch("/api/flows"),
        fetch("/api/alerts"),
        fetch("/api/rules"),
      ]);

    const responses = [
      sessionsResponse,
      flowsResponse,
      alertsResponse,
      rulesResponse,
    ];

    const failedResponse = responses.find((response) => !response.ok);

    if (failedResponse) {
      throw new Error(
        `API request failed with status ${failedResponse.status}`,
      );
    }

    const [sessions, flows, alerts, rules] = await Promise.all(
      responses.map((response) => response.json()),
    );

    if (
      !Array.isArray(sessions) ||
      !Array.isArray(flows) ||
      !Array.isArray(alerts) ||
      !Array.isArray(rules)
    ) {
      throw new Error("Invalid dashboard API response");
    }

    // Calculate statistics

    const totalPackets = sessions.reduce(
      (sum, session) => sum + Number(session.totalPackets || 0),
      0,
    );

    document.getElementById("totalPackets").textContent =
      totalPackets.toLocaleString();

    document.getElementById("totalFlows").textContent =
      flows.length.toLocaleString();

    document.getElementById("totalSessions").textContent =
      sessions.length.toLocaleString();

    document.getElementById("totalAlerts").textContent =
      alerts.length.toLocaleString();

    // Update charts

    updateTrafficChart(flows);
    updateProtocolChart(flows);

    // Update tables

    updateFlowsTable(flows);
    updateAlertsTable(alerts);
    updateSessionsTable(sessions);
    updateRulesTable(rules);
  } catch (error) {
    console.error("Dashboard loading error:", error);
  } finally {
    dashboardLoading = false;
  }
}

// ==========================================
// 9. UPLOAD PCAP FILE
// ==========================================

const uploadButton = document.getElementById("uploadPcapBtn");
const fileInput = document.getElementById("pcapFileInput");

uploadButton.addEventListener("click", () => {
  fileInput.click();
});

fileInput.addEventListener("change", async () => {
  const file = fileInput.files[0];

  if (!file) {
    return;
  }

  // Validate file extension

  const validExtension = /\.(pcap|cap)$/i.test(file.name);

  if (!validExtension) {
    showUploadToast("Please select a valid PCAP or CAP file.", "error");

    fileInput.value = "";
    return;
  }

  const formData = new FormData();

  formData.append("file", file);

  try {
    uploadButton.disabled = true;
    uploadButton.innerHTML =
      '<span class="spinner-border spinner-border-sm me-2"></span> Uploading...';

    // Upload PCAP

    const uploadResponse = await fetch("/api/sessions/upload", {
      method: "POST",
      body: formData,
    });

    if (!uploadResponse.ok) {
      const errorMessage = await uploadResponse.text();

      throw new Error(errorMessage || "PCAP upload failed");
    }

    const uploadResult = await uploadResponse.json();

    // Start analysis

    uploadButton.innerHTML =
      '<span class="spinner-border spinner-border-sm me-2"></span> Analyzing...';

    const analysisResponse = await fetch(
      `/api/sessions/${uploadResult.id}/analyze`,
      {
        method: "POST",
      },
    );

    if (!analysisResponse.ok) {
      const errorMessage = await analysisResponse.text();

      throw new Error(errorMessage || "PCAP analysis failed");
    }

    await analysisResponse.json();

    // Success notification

    showUploadToast("PCAP uploaded and analyzed successfully!", "success");

    // Refresh dashboard

    await loadDashboardStats();
  } catch (error) {
    console.error("PCAP upload error:", error);

    showUploadToast("PCAP processing failed: " + error.message, "error");
  } finally {
    uploadButton.disabled = false;

    uploadButton.innerHTML = '<i class="bi bi-upload"></i> Upload PCAP';

    fileInput.value = "";
  }
});

// ==========================================
// 10. UPLOAD NOTIFICATIONS
// ==========================================

function showUploadToast(message, type = "success") {
  const toastElement = document.getElementById("uploadToast");
  const toastMessage = document.getElementById("uploadToastMessage");

  const toastHeader = toastElement.querySelector(".toast-header");

  const success = type === "success";

  const backgroundColor = success ? "#d1fae5" : "#fee2e2";
  const borderColor = success ? "#16a34a" : "#dc2626";

  toastMessage.textContent = message;

  toastElement.style.backgroundColor = backgroundColor;
  toastElement.style.border = `2px solid ${borderColor}`;

  toastHeader.style.backgroundColor = backgroundColor;
  toastMessage.style.backgroundColor = backgroundColor;

  toastElement.style.color = "#111827";
  toastHeader.style.color = "#111827";
  toastMessage.style.color = "#111827";

  const toast = bootstrap.Toast.getOrCreateInstance(toastElement);

  toast.show();
}

// ==========================================
// 11. SIDEBAR NAVIGATION
// ==========================================

const navLinks = document.querySelectorAll(".sidebar .nav-link");

// ==========================================
// SIDEBAR NAVIGATION
// ==========================================

function updateActiveNavigation() {
  const sections = [
    "overviewSection",
    "captureSessionsSection",
    "networkFlowsSection",
    "securityAlertsSection",
    "securityRulesSection",
  ].map((id) => document.getElementById(id));

  const navLinks = document.querySelectorAll(".sidebar .nav-link");

  function updateHighlight() {
    const activationPoint = 160;
    let currentSection = sections[0];

    sections.forEach((section) => {
      if (section && section.getBoundingClientRect().top <= activationPoint) {
        currentSection = section;
      }
    });

    // Ensure the last section activates near the bottom of the page
    if (
      window.innerHeight + window.scrollY >=
      document.documentElement.scrollHeight - 5
    ) {
      currentSection = sections[sections.length - 1];
    }

    if (!currentSection) return;

    navLinks.forEach((link) => {
      link.classList.toggle(
        "active",
        link.getAttribute("href") === `#${currentSection.id}`,
      );
    });
  }

  window.addEventListener("scroll", updateHighlight, { passive: true });
  window.addEventListener("resize", updateHighlight);

  navLinks.forEach((link) => {
    link.addEventListener("click", () => {
      navLinks.forEach((item) => item.classList.remove("active"));
      link.classList.add("active");
    });
  });

  updateHighlight();
}

updateActiveNavigation();

// Update navigation when clicking links
document.querySelectorAll(".sidebar .nav-link").forEach((link) => {
  link.addEventListener("click", () => {
    document.querySelectorAll(".sidebar .nav-link").forEach((item) => {
      item.classList.remove("active");
    });

    link.classList.add("active");
  });
});

updateActiveNavigation();

navLinks.forEach((link) => {
  link.addEventListener("click", () => {
    updateActiveNavigation();
  });
});

window.addEventListener("hashchange", updateActiveNavigation);

// ==========================================
// 12. DASHBOARD INITIALIZATION
// ==========================================

// Initial navigation state
updateActiveNavigation();

// Initial API loading
loadDashboardStats();

// Refresh dashboard every 5 seconds
setInterval(() => {
  loadDashboardStats();
}, 5000);
