import React from "react";
import EmployeeList from "./EmployeeList";
import "./Ems.css";
import { useNavigate } from "react-router-dom";

function Dashboard({ token }) {
    const navigate = useNavigate();

    const handleAddEmpClick = () =>{
        navigate("/add-employee")
        }
          const handleLogout = () =>{
        navigate("/login")
        }
  return (
    <div className="container">
      <h2> Employee Dashboard</h2>

      <div><button onClick = {handleAddEmpClick}>Add Employees</button></div>
      <div><button onClick={() => handleLogout()} id="lo">{" "}➜]{" "}</button></div>
      <EmployeeList token={token} />
    </div>
  );
}

export default Dashboard;
