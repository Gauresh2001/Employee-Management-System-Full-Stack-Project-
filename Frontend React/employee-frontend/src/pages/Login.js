import React, { useState } from "react";
import { login } from "../utils/auth";
import { useNavigate } from "react-router-dom";

function Login() {

  const navigate = useNavigate();

  const [username, setUsername] = useState("");
  const [password, setPassword] = useState("");

  const handleLogin = () => {

    if (login(username, password)) {

      navigate("/dashboard");

    } else {

      alert("Invalid Credentials");

    }

  };

  return (

    <div style={styles.container}>

      <h2>Login</h2>

      <input
        type="text"
        placeholder="Username"
        onChange={(e) =>
          setUsername(e.target.value)
        }
      />

      <input
        type="password"
        placeholder="Password"
        onChange={(e) =>
          setPassword(e.target.value)
        }
      />

      <button onClick={handleLogin}>
        Login
      </button>

    </div>

  );
}

const styles = {

  container: {
    display: "flex",
    flexDirection: "column",
    width: "250px",
    margin: "100px auto",
    gap: "10px"
  }

};

export default Login;