import React from "react";
import { Link } from "react-router-dom";

function Navbar() {

  return (

    <nav style={styles.navbar}>

      <h2 style={styles.logo}>
        Employee System
      </h2>

      <div>

        <Link to="/dashboard" style={styles.link}>
          Dashboard
        </Link>

        <Link to="/employees" style={styles.link}>
          Employees
        </Link>

        <Link to="/add" style={styles.link}>
          Add Employee
        </Link>

        <Link to="/" style={styles.link}>
          Logout
        </Link>

      </div>

    </nav>

  );
}

const styles = {

  navbar: {
    backgroundColor: "#1976d2",
    padding: "10px",
    display: "flex",
    justifyContent: "space-between",
    color: "white"
  },

  logo: {
    margin: 0
  },

  link: {
    color: "white",
    marginLeft: "15px",
    textDecoration: "none",
    fontWeight: "bold"
  }

};

export default Navbar;