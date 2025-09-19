// import React, { useState, useEffect } from "react";

// function EmployeeList({ token }) {
//   const [employees, setEmployees] = useState([]);
//   const [page, setPage] = useState(1);
//   const [sortField, setSortField] = useState("id");
//   const [sortOrder, setSortOrder] = useState("asc");

//   const fetchEmployees = async () => {
//     const res = await fetch(`http://localhost:8080/api/register/ga`, {
//       headers: { Authorization: `Bearer ${token}` },
//     });
//     const data = await res.json();
//     let sorted = [...data].sort((a, b) => {
//       let valA = a[sortField] || "";
//       let valB = b[sortField] || "";
//       if (typeof valA === "string") valA = valA.toLowerCase();
//       if (typeof valB === "string") valB = valB.toLowerCase();
//       if (valA < valB) return sortOrder === "asc" ? -1 : 1;
//       if (valA > valB) return sortOrder === "asc" ? 1 : -1;
//       return 0;
//     });
//     setEmployees(sorted);
//   };

//   useEffect(() => {
//     fetchEmployees();
//   }, [sortField, sortOrder]);

//   const handleSort = (field) => {
//     if (sortField === field) setSortOrder(sortOrder === "asc" ? "desc" : "asc");
//     else {
//       setSortField(field);
//       setSortOrder("asc");
//     }
//   };

//   const handleDelete = async (id) => {
//     await fetch(`http://localhost:8080/api/register/delete/${id}`, {
//       method: "DELETE",
//       headers: { Authorization: `Bearer ${token}` },
//     });
//     fetchEmployees();
//   };

//   // pagination
//   const perPage = 10;
//   const displayed = employees.slice((page - 1) * perPage, page * perPage);

//   return (
//     <div>
//       <table border="1">
//         <thead>
//           <tr>
//             <th onClick={() => handleSort("id")}>ID</th>
//             <th onClick={() => handleSort("firstName")}>First Name</th>
//             <th onClick={() => handleSort("lastName")}>Last Name</th>
//             <th onClick={() => handleSort("email")}>Email</th>
//             <th>Actions</th>
//           </tr>
//         </thead>
//         <tbody>
//           {displayed.map((emp) => (
//             <tr key={emp.id}>
//               <td>{emp.id}</td>
//               <td>{emp.firstName}</td>
//               <td>{emp.lastName}</td>
//               <td>{emp.email}</td>
//               <td>
//                 <button onClick={() => handleDelete(emp.id)}>Delete</button>
//               </td>
//             </tr>
//           ))}
//         </tbody>
//       </table>

//       <div style={{ marginTop: "10px" }}>
//         <button onClick={() => setPage(Math.max(page - 1, 1))}>Prev</button>
//         <span> Page {page} </span>
//         <button onClick={() => setPage(page + 1)}>Next</button>
//       </div>
//     </div>
//   );
// }

// export default EmployeeList;


//
// import React, { useState, useEffect } from "react";
//
// function EmployeeList({ token }) {
//   const [employees, setEmployees] = useState([]);
//   const [page, setPage] = useState(1);
//   const [sortField, setSortField] = useState("id");
//   const [sortOrder, setSortOrder] = useState("asc");
//   const [editEmployee, setEditEmployee] = useState(null); // Track the employee being edited
//   const [editForm, setEditForm] = useState({
//     firstName: "",
//     lastName: "",
//     email: "",
//   });
//
//   // Fetch employees from the backend
//   const fetchEmployees = async () => {
//     try {
//       const res = await fetch(`http://localhost:8080/api/register/ga`, {
//         headers: { Authorization: `Bearer ${token}` },
//       });
//       if (!res.ok) throw new Error("Failed to fetch employees");
//
//       const data = await res.json();
//       let sorted = [...data].sort((a, b) => {
//         let valA = a[sortField] || "";
//         let valB = b[sortField] || "";
//         if (typeof valA === "string") valA = valA.toLowerCase();
//         if (typeof valB === "string") valB = valB.toLowerCase();
//         if (valA < valB) return sortOrder === "asc" ? -1 : 1;
//         if (valA > valB) return sortOrder === "asc" ? 1 : -1;
//         return 0;
//       });
//       setEmployees(sorted);
//     } catch (error) {
//       console.error("Error fetching employees:", error);
//     }
//   };
//
//   useEffect(() => {
//     fetchEmployees();
//   }, [sortField, sortOrder]);
//
//   const handleSort = (field) => {
//     if (sortField === field) setSortOrder(sortOrder === "asc" ? "desc" : "asc");
//     else {
//       setSortField(field);
//       setSortOrder("asc");
//     }
//   };
//
//   const handleDelete = async (id) => {
//     try {
//       const res = await fetch(`http://localhost:8080/api/register/delete/${id}`, {
//         method: "DELETE",
//         headers: { Authorization: `Bearer ${token}` },
//       });
//       if (!res.ok) throw new Error("Failed to delete employee");
//       fetchEmployees();
//     } catch (error) {
//       console.error("Delete error:", error);
//     }
//   };
//
//   // Handle the Edit button click
//   const handleEdit = (emp) => {
//     setEditEmployee(emp); // Store the employee being edited
//     setEditForm({
//       firstName: emp.firstName,
//       lastName: emp.lastName,
//       email: emp.email,
//     });
//   };
//
//   // Handle the change in the edit form
//   const handleEditChange = (e) => {
//     const { name, value } = e.target;
//     setEditForm({ ...editForm, [name]: value });
//   };
//
//   // Handle the save changes after editing
//   const handleSaveChanges = async (id) => {
//     if (!editEmployee) return;
//
//     const updatedEmployee = {
//       ...editEmployee,
//       ...editForm, // Update fields with the values from the edit form
//     };
//
//     try {
//       const res = await fetch(`http://localhost:8080/api/updateEmp/${id}`, {
//   method: "PUT",
//   headers: {
//     "Content-Type": "application/json",
//     "Authorization": `Bearer ${token}`
//   },
//   credentials: "include",
//   body: JSON.stringify(updatedEmployee),
// });
//
//       // const data = await res.json();
//       const data = await res.text();
//
//       if (!res.ok) throw new Error(data.error || "Update failed");
//
//       setEmployees((prevEmployees) =>
//         prevEmployees.map((emp) =>
//           emp.id === data.id ? { ...emp, ...updatedEmployee } : emp
//         )
//       );
//       setEditEmployee(null); // Clear edit mode
//     } catch (err) {
//       console.error("Update error: ", err);
//     }
//   };
//
//   // pagination
//   const perPage = 10;
//   const displayed = employees.slice((page - 1) * perPage, page * perPage);
//
//   return (
//     <div>
//       <table border="1">
//         <thead>
//           <tr>
//             <th onClick={() => handleSort("id")}>ID</th>
//             <th onClick={() => handleSort("firstName")}>First Name</th>
//             <th onClick={() => handleSort("lastName")}>Last Name</th>
//             <th onClick={() => handleSort("email")}>Email</th>
//             <th>Actions</th>
//           </tr>
//         </thead>
//         <tbody>
//           {displayed.map((emp) => (
//             <tr key={emp.id}>
//               <td>{emp.id}</td>
//               <td>{emp.firstName}</td>
//               <td>{emp.lastName}</td>
//               <td>{emp.email}</td>
//               <td>
//                 <button onClick={() => handleDelete(emp.id)}>Delete</button>
//                 <button onClick={() => handleEdit(emp)}>Edit</button>
//               </td>
//             </tr>
//           ))}
//         </tbody>
//       </table>
//
//       {editEmployee && (
//         <div>
//           <h3>Edit Employee</h3>
//           <input
//             type="text"
//             name="firstName"
//             placeholder="First Name"
//             value={editForm.firstName}
//             onChange={handleEditChange}
//           />
//           <input
//             type="text"
//             name="lastName"
//             placeholder="Last Name"
//             value={editForm.lastName}
//             onChange={handleEditChange}
//           />
//           <input
//             type="email"
//             name="email"
//             placeholder="Email"
//             value={editForm.email}
//             onChange={handleEditChange}
//           />
//           <button onClick={() => handleSaveChanges(editEmployee.id)}>Save Changes</button>
//           <button onClick={() => setEditEmployee(null)}>Cancel</button>
//         </div>
//       )}
//
//       <div style={{ marginTop: "10px" }}>
//         <button onClick={() => setPage(Math.max(page - 1, 1))}>Prev</button>
//         <span> Page {page} </span>
//         <button onClick={() => setPage(page + 1)}>Next</button>
//       </div>
//     </div>
//   );
// }
//
// export default EmployeeList;

import React, { useState, useEffect } from "react";

function EmployeeList({ token }) {
  const [employees, setEmployees] = useState([]);
  const [page, setPage] = useState(1);
  const [sortField, setSortField] = useState("id");
  const [sortOrder, setSortOrder] = useState("asc");
  const [editEmployee, setEditEmployee] = useState(null);
  const [editForm, setEditForm] = useState({
    firstName: "",
    lastName: "",
    email: "",
  });

  // Fetch employees from the backend
  const fetchEmployees = async () => {
    try {
      const res = await fetch(`http://localhost:8087/api/register/ga`, {
        headers: { Authorization: `Bearer ${token}` },
      });
      if (!res.ok) throw new Error("Failed to fetch employees");

      const data = await res.json();
      let sorted = [...data].sort((a, b) => {
        let valA = a[sortField] || "";
        let valB = b[sortField] || "";
        if (typeof valA === "string") valA = valA.toLowerCase();
        if (typeof valB === "string") valB = valB.toLowerCase();
        if (valA < valB) return sortOrder === "asc" ? -1 : 1;
        if (valA > valB) return sortOrder === "asc" ? 1 : -1;
        return 0;
      });
      setEmployees(sorted);
    } catch (error) {
      console.error("Error fetching employees:", error);
    }
  };

  useEffect(() => {
    fetchEmployees();
  }, [sortField, sortOrder]);

  const handleSort = (field) => {
    if (sortField === field) setSortOrder(sortOrder === "asc" ? "desc" : "asc");
    else {
      setSortField(field);
      setSortOrder("asc");
    }
  };

  const handleDelete = async (id) => {
    try {
      const res = await fetch(`http://localhost:8087/api/register/delete/${id}`, {
        method: "DELETE",
        headers: { Authorization: `Bearer ${token}` },
      });
      if (!res.ok) throw new Error("Failed to delete employee");
      fetchEmployees();
    } catch (error) {
      console.error("Delete error:", error);
    }
  };

  // Toggle employee enabled status
  const handleToggleStatus = async (id, currentStatus) => {
    try {
      const res = await fetch(`http://localhost:8087/api/register/toggle-status/${id}`, {
        method: "PUT",
        headers: {
          "Content-Type": "application/json",
          Authorization: `Bearer ${token}`
        },
        body: JSON.stringify({ enabled: !currentStatus }),
      });

      if (!res.ok) throw new Error("Failed to toggle employee status");

      // Update the local state immediately
      setEmployees(prevEmployees =>
        prevEmployees.map(emp =>
          emp.id === id ? { ...emp, enabled: !currentStatus } : emp
        )
      );
    } catch (error) {
      console.error("Toggle status error:", error);
    }
  };

  // Handle the Edit button click
  const handleEdit = (emp) => {
    setEditEmployee(emp);
    setEditForm({
      firstName: emp.firstName,
      lastName: emp.lastName,
      email: emp.email,
    });
  };

  // Handle the change in the edit form
  const handleEditChange = (e) => {
    const { name, value } = e.target;
    setEditForm({ ...editForm, [name]: value });
  };

  // Handle the save changes after editing
  const handleSaveChanges = async () => {
    if (!editEmployee) return;

    const updatedEmployee = {
      ...editEmployee,
      ...editForm,
    };

    try {
      const res = await fetch(`http://localhost:8087/api/updateEmp/${editEmployee.id}`, {
        method: "PUT",
        headers: {
          "Content-Type": "application/json",
          "Authorization": `Bearer ${token}`
        },
        credentials: "include",
        body: JSON.stringify(updatedEmployee),
      });

      if (!res.ok) {
        const errorText = await res.text();
        throw new Error(errorText || "Update failed");
      }

      // Update the local state immediately
      setEmployees(prevEmployees =>
        prevEmployees.map(emp =>
          emp.id === editEmployee.id ? { ...emp, ...updatedEmployee } : emp
        )
      );

      setEditEmployee(null); // Clear edit mode
    } catch (err) {
      console.error("Update error: ", err);
    }
  };

  // pagination
  const perPage = 10;
  const displayed = employees.slice((page - 1) * perPage, page * perPage);

  return (
    <div>
      <table border="1">
        <thead>
          <tr>
            <th onClick={() => handleSort("id")}>ID</th>
            <th onClick={() => handleSort("firstName")}>First Name</th>
            <th onClick={() => handleSort("lastName")}>Last Name</th>
            <th onClick={() => handleSort("email")}>Email</th>
            <th>Status</th>
            <th>Actions</th>
          </tr>
        </thead>
        <tbody>
          {displayed.map((emp) => (
            <tr key={emp.id}>
              <td>{emp.id}</td>
              <td>{emp.firstName}</td>
              <td>{emp.lastName}</td>
              <td>{emp.email}</td>
              <td>{emp.enabled ? "Enabled" : "Disabled"}</td>
              <td>
                {/* <button onClick={() => handleDelete(emp.id)}>Delete</button> */}
                <button onClick={() => handleEdit(emp)}>Edit</button>
                <button onClick={() => handleToggleStatus(emp.id, emp.enabled)}>
                  {emp.enabled ? "Disable" : "Enable"}
                </button>
              </td>
            </tr>
          ))}
        </tbody>
      </table>

      {editEmployee && (
        <div style={{ marginTop: "20px", padding: "10px", border: "1px solid #ccc" }}>
          <h3>Edit Employee</h3>
          <input
            type="text"
            name="firstName"
            placeholder="First Name"
            value={editForm.firstName}
            onChange={handleEditChange}
            style={{ margin: "5px" }}
          />
          <input
            type="text"
            name="lastName"
            placeholder="Last Name"
            value={editForm.lastName}
            onChange={handleEditChange}
            style={{ margin: "5px" }}
          />
          <input
            type="email"
            name="email"
            placeholder="Email"
            value={editForm.email}
            onChange={handleEditChange}
            style={{ margin: "5px" }}
          />
          <button onClick={handleSaveChanges} style={{ margin: "5px" }}>Save Changes</button>
          <button onClick={() => setEditEmployee(null)} style={{ margin: "5px" }}>Cancel</button>
        </div>
      )}

      <div style={{ marginTop: "10px" }}>
        <button onClick={() => setPage(Math.max(page - 1, 1))}>Prev</button>
        <span> Page {page} </span>
        <button onClick={() => setPage(page + 1)}>Next</button>
      </div>
    </div>
  );
}

export default EmployeeList;
