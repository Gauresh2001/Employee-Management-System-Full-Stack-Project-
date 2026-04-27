import React, { useState } from "react";
import Navbar from "../components/Navbar";
import employeeService from "../services/employeeService";

function AddEmployee() {

  const [employee, setEmployee] = useState({
    firstName: "",
    lastName: "",
    email: "",
    department: "",
    salary: ""
  });

  const handleChange = (e) => {
    setEmployee({
      ...employee,
      [e.target.name]: e.target.value
    });
  };

  const saveEmployee = () => {

    employeeService.addEmployee(employee)
      .then(() => {
        alert("Employee Added Successfully");
      })
      .catch((error) => {
        console.log("ERROR:", error);
        alert("Error while adding employee");
      });

  };

  return (
    <div>

      <Navbar />

      <div style={{ padding: "20px" }}>

        <h2>Add Employee</h2>

        <input name="firstName" placeholder="First Name" onChange={handleChange} />
        <br /><br />

        <input name="lastName" placeholder="Last Name" onChange={handleChange} />
        <br /><br />

        <input name="email" placeholder="Email" onChange={handleChange} />
        <br /><br />

        <input name="department" placeholder="Department" onChange={handleChange} />
        <br /><br />

        <input name="salary" placeholder="Salary" onChange={handleChange} />
        <br /><br />

        <button onClick={saveEmployee}>
          Save Employee
        </button>

      </div>

    </div>
  );
}

export default AddEmployee;