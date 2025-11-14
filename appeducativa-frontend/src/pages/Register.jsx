import React, { useState } from "react";
import { useNavigate } from "react-router-dom";
import { Form, Button, Container, Row, Col, Alert } from "react-bootstrap";
import { validarContraseña } from "../utils";

export default function Register() {
  const navigate = useNavigate();

  const [error, setError] = useState("");
  const [registroExitoso, setRegistroExitoso] = useState(false);

  const enviarFormulario = (e) => {
    e.preventDefault();
    setError("");
    const form = e.target;
    const correo = form.elements.correo.value;
    const contrasena = form.elements.contrasena.value;
    const confirmar = form.elements.confirmar.value;

    if (contrasena !== confirmar) {
      form.elements.contrasena.value = "";
      form.elements.confirmar.value = "";
      setError("Las contraseñas no coinciden");
      return;
    }

    if (!validarContraseña(contrasena)) {
      setError(
        "La contraseña debe tener minimo 8 caracteres, almenos una mayuscula, una minuscula y un caracter especial"
      );
      form.elements.contrasena.value = "";
      form.elements.confirmar.value = "";
      return;
    }

    fetch(`${import.meta.env.VITE_API_URL}/registro`, {
      method: "POST",
      headers: {
        "Content-Type": "application/json",
      },
      body: JSON.stringify({
        nombre: correo,
        clave: contrasena,
        roles: [{ nombre: "USER" }], // Para asinar rol del usuario a registrar
      }),
    })
      // .then((response) => {
      //   // eslint-disable-next-line no-debugger
      //   debugger
      //   if (!response.ok) {
      //     setError("Error al registrar usuario");
      //   }
      //   return response.json();
      // })
      .then(async (response) => {
        const data = await response.json().catch(() => null);     
        if (!response.ok) {
          const msg =
            data?.message ||
            (response.status === 409
              ? "El usuario ya existe"
              : "Error al registrar usuario");
          setError(msg);
        }

        return data;
      })
      .then((data) => {
        // eslint-disable-next-line no-debugger
        debugger;
        console.log(data);
        setRegistroExitoso(true);
        setTimeout(() => {
          navigate("/login");
        }, 3000);
      })
      .catch((error) => {
        setError(error?.message || "Ocurrió un error inesperado");
        // setError("Error:", error);
      });
  };

  return (
    <Container className="mt-5">
      <Row className="justify-content-md-center">
        <Col md={6}>
          <h3 className="text-center mb-4">Registro de Usuario</h3>

          <Alert
            style={{ display: error ? "block" : "none" }}
            key="danger"
            variant="danger"
          >
            {error}
          </Alert>

          <Alert
            style={{ display: registroExitoso ? "block" : "none" }}
            key="success"
            variant="success"
          >
            Usuario creado con exito, redirigiendo a pantalla de login!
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
                placeholder="Crea una contraseña"
                required
              />
            </Form.Group>

            <Form.Group controlId="confirmar" className="mb-3">
              <Form.Label>
                <span style={{ color: "red", fontWeight: "bold" }}>*</span>{" "}
                Confirmar contraseña
              </Form.Label>
              <Form.Control
                type="password"
                placeholder="Repite la contraseña"
                required
              />
            </Form.Group>

            <div className="d-grid gap-2">
              <Button variant="primary" type="submit">
                Registrarse
              </Button>
              <Button
                variant="outline-secondary"
                onClick={() => navigate("/login")}
              >
                Volver al login
              </Button>
            </div>
          </Form>
        </Col>
      </Row>
    </Container>
  );
}
