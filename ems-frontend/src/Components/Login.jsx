import React, { useState } from "react";
import { useNavigate, Link } from "react-router-dom";
import "./Ems.css";

function Login({ setToken }) {
  const [userName, setUsername] = useState("");
  const [password, setPassword] = useState("");
  const [error, setError] = useState("");
  const navigate = useNavigate();

  const handleSubmit = async (e) => {
    e.preventDefault();
    try {
      const res = await fetch("http://localhost:8087/api/login", {
        method: "POST",
        headers: { "Content-Type": "application/json" },
        body: JSON.stringify({ userName: userName, password }),
      });

      if (!res.ok) throw new Error("Invalid credentials");
      const token = await res.json(); // backend returns JWT as plain text
      setToken(token.Token);
      console.log(token.Token);
      
      localStorage.setItem("token", token);
      navigate("/dashboard");
    } catch (err) {
      setError(err.message);
    }
  };

  return (
    <div className="container">
      <h2>Login</h2>
      {error && <p style={{ color: "red" }}>{error}</p>}
      <form onSubmit={handleSubmit}>
        <input
          type="text"
          placeholder="Username"
          value={userName}
          onChange={(e) => setUsername(e.target.value)}
          required
        />
        <input
          type="password"
          placeholder="Password"
          value={password}
          onChange={(e) => setPassword(e.target.value)}
          required
        />
        <button type="submit">Login</button>
      </form>
        <p>
              First time here?{" "}
              <Link to="/register-admin">
                Register as Admin
              </Link>
            </p>
    </div>
  );
}

export default Login;
