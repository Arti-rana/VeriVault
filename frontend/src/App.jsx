import { useState, useEffect } from "react";
import axios from "axios";
import "./App.css";

function App() {
  const [students, setStudents] = useState([]);
  const [loading, setLoading] = useState(false);
  const [verificationResult, setVerificationResult] = useState(null);

  // Verification State
  const [searchId, setSearchId] = useState("");
  const [verifyData, setVerifyData] = useState(null);
  const [verifyError, setVerifyError] = useState("");

  useEffect(() => {
    fetchPending();
  }, []);

  const fetchPending = () => {
    axios
      .get("http://localhost:8080/api/certificates/pending")
      .then((response) => setStudents(response.data))
      .catch((error) => console.error("Error:", error));
  };

  const handleProcessBatch = () => {
    setLoading(true);
    axios
      .post("http://localhost:8080/api/certificates/process-batch")
      .then((response) => {
        setVerificationResult(response.data);
        setLoading(false);
        fetchPending();
      })
      .catch((error) => {
        console.error("Error:", error);
        setLoading(false);
        alert("Blockchain Error! Check Java Console.");
      });
  };

  const addDummyStudent = () => {
    const dummy = {
      studentName: "Student " + Math.floor(Math.random() * 1000),
      courseName: "Blockchain Advanced",
      email: "test@verivault.com",
      grade: "A",
    };
    axios
      .post("http://localhost:8080/api/certificates/add", dummy)
      .then(() => fetchPending());
  };

  // NEW: Verify Function
  const handleVerify = () => {
    setVerifyData(null);
    setVerifyError("");
    axios
      .get(`http://localhost:8080/api/certificates/verify/${searchId}`)
      .then((response) => {
        setVerifyData(response.data);
      })
      .catch(() => {
        setVerifyError("❌ Certificate Not Found or Invalid ID");
      });
  };

  return (
    <div
      style={{
        padding: "30px",
        fontFamily: "Segoe UI, sans-serif",
        maxWidth: "800px",
        margin: "0 auto",
      }}
    >
      <h1 style={{ textAlign: "center", color: "#333" }}>VeriVault 🔒</h1>
      <p style={{ textAlign: "center", color: "#666" }}>
        Decentralized Certificate Verification System
      </p>

      {/* SECTION 1: ADMIN PANEL */}
      <div style={cardStyle}>
        <h3>👨‍💼 Admin Panel: Issue Certificates</h3>
        <div style={{ marginBottom: "15px" }}>
          <button onClick={addDummyStudent} style={btnStyle}>
            + Add Student
          </button>
          <button
            onClick={handleProcessBatch}
            style={{
              ...btnStyle,
              backgroundColor: "#28a745",
              marginLeft: "10px",
            }}
            disabled={loading || students.length === 0}
          >
            {loading ? "Processing..." : "⚡ Issue Batch on Blockchain"}
          </button>
        </div>

        {verificationResult && (
          <div style={alertStyle}>
            <strong>Success!</strong> {verificationResult}
          </div>
        )}

        <h4>Pending Queue</h4>
        {students.length === 0 ? (
          <p style={{ fontStyle: "italic" }}>Queue is empty.</p>
        ) : (
          <ul style={{ listStyle: "none", padding: 0 }}>
            {students.map((s) => (
              <li
                key={s.id}
                style={{
                  padding: "10px",
                  borderBottom: "1px solid #eee",
                  display: "flex",
                  justifyContent: "space-between",
                }}
              >
                <span>
                  {s.studentName} ({s.courseName})
                </span>
                <span style={{ fontSize: "12px", color: "#888" }}>
                  ID: {s.id}
                </span>
              </li>
            ))}
          </ul>
        )}
      </div>

      {/* SECTION 2: PUBLIC VERIFICATION */}
      <div style={{ ...cardStyle, borderTop: "5px solid #007bff" }}>
        <h3>🔍 Public Portal: Verify Document</h3>
        <p>Enter Certificate ID to verify blockchain authenticity.</p>
        <div style={{ display: "flex", gap: "10px" }}>
          <input
            type="text"
            placeholder="Paste Certificate ID here..."
            value={searchId}
            onChange={(e) => setSearchId(e.target.value)}
            style={{
              flex: 1,
              padding: "10px",
              borderRadius: "5px",
              border: "1px solid #ccc",
            }}
          />
          <button
            onClick={handleVerify}
            style={{ ...btnStyle, backgroundColor: "#6c757d" }}
          >
            Verify
          </button>
        </div>

        {verifyData && (
          <div
            style={{
              marginTop: "20px",
              padding: "15px",
              backgroundColor: "#f8f9fa",
              borderRadius: "5px",
              border: "1px solid #ddd",
            }}
          >
            <h4 style={{ color: "green", margin: "0 0 10px 0" }}>
              ✅ Certificate Valid
            </h4>
            <p>
              <strong>Student:</strong> {verifyData.studentName}
            </p>
            <p>
              <strong>Course:</strong> {verifyData.courseName}
            </p>
            <p>
              <strong>Status:</strong> {verifyData.status}
            </p>
            <p style={{ fontSize: "12px", color: "#555" }}>
              This record is cryptographically secured on the Blockchain.
            </p>
          </div>
        )}

        {verifyError && (
          <p style={{ color: "red", marginTop: "10px" }}>{verifyError}</p>
        )}
      </div>
    </div>
  );
}

// Styles
const cardStyle = {
  border: "1px solid #ddd",
  borderRadius: "8px",
  padding: "20px",
  marginBottom: "30px",
  boxShadow: "0 2px 5px rgba(0,0,0,0.1)",
};
const btnStyle = {
  padding: "10px 15px",
  fontSize: "14px",
  cursor: "pointer",
  backgroundColor: "#007bff",
  color: "white",
  border: "none",
  borderRadius: "5px",
};
const alertStyle = {
  padding: "10px",
  backgroundColor: "#d4edda",
  color: "#155724",
  borderRadius: "5px",
  marginBottom: "15px",
  wordBreak: "break-all",
  fontSize: "12px",
};

export default App;
