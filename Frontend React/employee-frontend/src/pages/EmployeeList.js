import React, { useEffect, useState } from "react";
import employeeService from "../services/employeeService";

function EmployeeList() {

  const [employees, setEmployees] = useState([]);

  useEffect(() => {

    employeeService.getAllEmployees()
      .then((res) => {
        setEmployees(res.data);
      })
      .catch((error) => {
        console.log("ERROR:", error);
      });

  }, []);

  return (
    <div style={{ padding: "20px" }}>

      <h2>Employee List</h2>

      <table border="1">

        <thead>
          <tr>
            <th>ID</th>
            <th>First Name</th>
            <th>Last Name</th>
            <th>Email</th>
            <th>Department</th>
            <th>Salary</th>
          </tr>
        </thead>

        <tbody>
          {employees.map((emp) => (
            <tr key={emp.id}>
              <td>{emp.id}</td>
              <td>{emp.firstName}</td>
              <td>{emp.lastName}</td>
              <td>{emp.email}</td>
              <td>{emp.department}</td>
              <td>{emp.salary}</td>
            </tr>
          ))}
        </tbody>

      </table>

    </div>
  );
}

export default EmployeeList;