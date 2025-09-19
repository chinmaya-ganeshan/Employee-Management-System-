import React, { useState } from "react";
import { BrowserRouter as Router, Routes, Route, Navigate } from "react-router-dom";
import Login from "./Components/Login";
import Register from "./Components/Register";
import Dashboard from "./Components/Dashboard";
import AddEmployee from "./Components/AddEmployee";
import EmployeeList from "./Components/EmployeeList";

function App() {
const [token, setToken] = useState(null);
  return (
     <Router>
         <Routes>
           <Route
             path="/login"
             element={token ? <Navigate to="/dashboard" /> : <Login setToken={setToken} />}
           />
           <Route
             path="/register"
             element={token ? <Navigate to="/dashboard" /> : <Register />}
           />
           <Route
             path="/dashboard"
             element={token ? <Dashboard token={token} /> : <Navigate to="/login" />}
           />
          <Route
                 path="/add-employee"
                 element={token ? <AddEmployee token={token} /> : <Navigate to="/login" />}
               />

          <Route
  path="/employee-list"
  element={token ? <EmployeeList token={token} /> : <Navigate to="/login" />}
/>
           <Route path="/register-admin" element={<Register />} />
           <Route path="*" element={<Navigate to="/login" />} />
         </Routes>
       </Router>
  );
}

export default App;
