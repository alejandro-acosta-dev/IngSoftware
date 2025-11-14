import React, { useState } from "react";
import { useNavigate } from "react-router-dom";
import { Form, Button, Container, Row, Col, Alert } from "react-bootstrap";
import { validarContraseña } from "../utils";

export default function Login() {
  const navigate = useNavigate();

  const [error, setError] = useState("");

  const enviarFormulario = (e) => {
    e.preventDefault();
    const form = e.target;
    const correo = form.elements.correo.value;
    const contrasena = form.elements.contrasena.value;

    if (validarContraseña(contrasena)) {
      fetch(`${import.meta.env.VITE_API_URL}/login`, {
        method: "POST",
        headers: {
          "Content-Type": "application/json",
        },
        body: JSON.stringify({
          nombre: correo,
          clave: contrasena,
        }),
      })
        .then(async (response) => {
          const data = await response.json().catch(() => null);

          if (!response.ok) {         
            const msg =
              data?.error ||
              (response.status === 401
                ? "Correo o contraseña incorrectos"
                : "Error al iniciar sesión");
            setError(msg);
          }

          return data;
        })
        .then((data) => {
          localStorage.setItem("token", data.token);
          localStorage.setItem("usuario", data.nombre);
          localStorage.setItem("idUsuario", data.idUsuario);
          if (data.roles.includes("ADMIN")) {
            navigate("/adminhome");
          } else {
            navigate("/test");
          }
        })
        .catch(() => {
          form.elements.correo.value = "";
          form.elements.contrasena.value = "";
          setError("Credenciales incorrectas!!");
        });
    } else {
      form.elements.contrasena.value = "";
      setError(
        "La contraseña debe tener minimo 8 caracteres, almenos una mayuscula, una minuscula y un caracter especial"
      );
    }
  };

  return (
    <Container className="mt-5">
      <Row className="justify-content-md-center">
        <Col md={6}>
          <h3 className="text-center mb-4">Iniciar Sesión</h3>

          <Alert
            style={{ display: error ? "block" : "none" }}
            key="danger"
            variant="danger"
          >
            {error}
          </Alert>

          <Form onSubmit={enviarFormulario}>
            <Form.Group controlId="correo" className="mb-3">
              <Form.Label>
                <span style={{ color: "red", fontWeight: "bold" }}>*</span>{" "}
                Correo electrónico
              </Form.Label>
              <Form.Control
                type="email"
                placeholder="Ingresa tu correo"
                required
              />
            </Form.Group>
            <Form.Group controlId="contrasena" className="mb-3">
              <Form.Label>
                <span style={{ color: "red", fontWeight: "bold" }}>*</span>{" "}
                Contraseña
              </Form.Label>
              <Form.Control
                type="password"
                placeholder="Ingresa tu contraseña"
                required
              />
            </Form.Group>
            <div className="d-grid gap-2">
              <Button variant="primary" type="submit">
                Iniciar sesión
              </Button>
              <Button
                variant="outline-secondary"
                onClick={() => navigate("/register")}
              >
                Registrarse
              </Button>
            </div>
          </Form>
        </Col>
      </Row>
    </Container>
  );
}
