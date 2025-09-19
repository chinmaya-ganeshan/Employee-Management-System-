import React, { useState } from "react";
import { useNavigate } from "react-router-dom";

import "./Ems.css";

function Register() {
  const [profile, setProfile] = useState({
    userName: "",
    password: "",
    email: "",
   
    roles: [{
            
            name: ""
        }]
    
  });
  const [message, setMessage] = useState("");
  const navigate = useNavigate();

  const handleChange = (e) => {
      const { name, value } = e.target;
//     setProfile({ ...profile, [e.target.name]: e.target.value });

 if (name === "roleName") {
    setProfile({
      ...profile,
      roles: [{ name: value }] // update the role name
    });
  } else {
    setProfile({ ...profile, [name]: value });
  }
  };

  const handleSubmit = async (e) => {
    e.preventDefault();
    try {
      const res = await fetch("http://localhost:8087/api/register/emp", {
        method: "POST",
        headers: { "Content-Type": "application/json" },
        body: JSON.stringify(profile),
      });

       const data = await res.json();
      if (!res.ok) throw new Error(data.error || data.message || "Registration failed");
   
      setMessage("Registered successfully: " + data.firstName);
      setTimeout(() => navigate("/login"), 2000);


    } catch (err) {
      setMessage(err.message);
    }
  };

  return (
    <div className="container">
      <h2>Register</h2>
      {message && <p>{message}</p>}
      <form onSubmit={handleSubmit}>
        <input type="text" name="userName" placeholder="userName" onChange={handleChange} required />
        <input type="password" name="password" placeholder="password" onChange={handleChange} required />
       
        <input type="email" name="email" placeholder="Email" onChange={handleChange} required />
        {/* <input type="text" name="enabled" placeholder="enabled" onChange={handleChange} /> */}
{/*         <input type="text" name="name" placeholder="name(Admin)" onChange={handleChange} /> */}
        {/* <input type="text" name="phoneNumber" placeholder="Phone" onChange={handleChange} />
        <input type="text" name="address" placeholder="Address" onChange={handleChange} />
        <input type="password" name="password" placeholder="Password" onChange={handleChange} required /> */}

        <input type="text" name="roleName" placeholder="Role (e.g. ADMIN)" onChange={handleChange} />

        <button type="submit">Register</button>
      </form>
    </div>
  );
}

export default Register;
