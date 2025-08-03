import React from "react";
import "../Styles/Login.css"; 
import { Link,useNavigate } from "react-router-dom";
import axios from "axios";

export default function Login() {
  const[email, setEmail] = React.useState("");
  const[password, setPassword] = React.useState("");
  const navigate = useNavigate();
  const handleSubmit = async (e) => {
    e.preventDefault(); 

    try {
      const response = await axios.post("http://localhost:8090/login", {
        email,
        password,
      });

     const token=response.data.token;
     alert(response.data.message);
     localStorage.setItem("token", token);
     navigate("/dashboard");
    } catch (error) {
      alert(error.response?.data?.error || "Login failed");
    }
  };

  return (
    <div className="login-container">
      <h2>Login</h2>
      <form onSubmit={handleSubmit}>
        <label>Email:</label>
        <input 
          type="email" 
          value={email} 
          onChange={(e) => setEmail(e.target.value)} 
          required 
        />
        <label>Password:</label>
        <input 
          type="password" 
          value={password} 
          onChange={(e) => setPassword(e.target.value)} 
          required 
        />
        <button type="submit">Login</button>
      </form>
      <p className="register-link">
        Don't have an account? <Link to="/">Register</Link>
      </p>
    </div>
  );
}
