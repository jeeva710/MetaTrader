
import React from "react";
import "../Styles/Register.css"
import { Link } from "react-router-dom";
import axios from "axios";
import { useState } from "react";
export default function Register() {
  const [userName, setUserName] = useState("");
  const [email, setEmail] = useState("");
  const [password, setPassword] = useState("");
  const handleSubmit = async (e) => {
    e.preventDefault();
    try {
      const response = await axios.post("http://localhost:8090/register", {
        userName,
        email,
        password
      });
      alert(response.data.message);
    }
    catch (error) {
      if (error.response && error.response.data && error.response.data.message) {
        alert(error.response.data.message);
      } else {
        alert("Registration failed. Please try again.");
      }
      console.error(error);
    }
  }

  return (
    <div className="register-container">
      <h2>Register</h2>
      <form onSubmit={handleSubmit}>
        <label>User Name:</label>
        <input
          type="text"
          value={userName}
          onChange={(e) => { setUserName(e.target.value) }}
          required />
        <label>Email:</label>
        <input
          type="email"
          value={email}
          onChange={(e) => { setEmail(e.target.value) }}
          required />
        <label>Password:</label>
        <input
          type="password"
          value={password}
          onChange={(e) => { setPassword(e.target.value) }}
          required />

        <button type="submit">Register</button>
      </form>
      <p className="register-link">
        Already have an account? <Link to="/login">Login</Link>
      </p>
    </div>
  );
}
