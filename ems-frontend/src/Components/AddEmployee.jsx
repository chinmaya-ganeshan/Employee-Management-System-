import React, { useState } from "react";
import { useNavigate } from "react-router-dom";
import "./Ems.css";

function AddEmployee({ token }) {
  const [profile, setProfile] = useState({
    firstName: "",
    lastName: "",
    department: "",
    designation: "",
    phoneNumber: "",
    address: "",
    // email: "",x  
    emp: {
      userName: "",
      password: "",
      roles: [{ name: "" }],
      email: ""
    },
  });

  const [message, setMessage] = useState("");
  const navigate = useNavigate();

  const handleChange = (e) => {
    const { name, value } = e.target;

    if (["userName", "password"].includes(name)) {
      setProfile({
        ...profile,
        emp: {
          ...profile.emp,
          [name]: value,
        },
      });
    } else if (name === "roleName") {
      setProfile({
        ...profile,
        emp: {
          ...profile.emp,
          roles: [{ name: value }],
        },
      });
    } else {
      setProfile({ ...profile, [name]: value });
    }
  };

  const handleSubmit = async (e) => {
    e.preventDefault();

    if (!token) {
      setMessage("Error: No JWT token found. Please login first.");
      return;
    }

    try {
      const res = await fetch("http://localhost:8087/api/addEmp", {
        method: "POST",
        headers: {
          "Content-Type": "application/json",
          "Authorization": `Bearer ${token}`,
        },
        body: JSON.stringify(profile),
      });

      let data;
      const contentType = res.headers.get("content-type");
      if (contentType && contentType.includes("application/json")) {
        data = await res.json();
      } else {
        data = await res.text();
      }

      if (!res.ok) throw new Error(data.error || data.message || "Adding Employee failed");

      setMessage("Employee added successfully: " + (data.firstName || profile.firstName));
      setTimeout(() => navigate("/dashboard"), 2000);
    } catch (err) {
      setMessage(err.message);
    }
  };

  return (
    <div className="container">
      <h2>Register Employee</h2>
      {message && <p>{message}</p>}
      <form onSubmit={handleSubmit}>
        <input type="text" name="firstName" placeholder="First Name" onChange={handleChange} required />
        <input type="text" name="lastName" placeholder="Last Name" onChange={handleChange} required />
        <input type="text" name="department" placeholder="Department" onChange={handleChange} />
        <input type="text" name="designation" placeholder="Designation" onChange={handleChange} />
        <input type="text" name="phoneNumber" placeholder="Phone Number" onChange={handleChange} />
        <input type="text" name="address" placeholder="Address" onChange={handleChange} />
        <input type="email" name="email" placeholder="Email" onChange={handleChange} required />

        <h4>Employee Login Details</h4>
        <input type="text" name="userName" placeholder="Username" onChange={handleChange} required />
        <input type="password" name="password" placeholder="Password" onChange={handleChange} required />
        <input type="text" name="roleName" placeholder="Role (e.g. ADMIN/EMP)" onChange={handleChange} required />
        <input type="email" name="email" placeholder="Email" onChange={handleChange} required />

        <button type="submit">Add Employee</button>
      </form>
    </div>
  );
}

export default AddEmployee;
