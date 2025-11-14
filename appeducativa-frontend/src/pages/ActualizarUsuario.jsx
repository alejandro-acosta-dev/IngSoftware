import { useState, useEffect } from "react";
import { useNavigate, useParams } from "react-router-dom";
import { Form, Button, Container, Row, Col, Alert } from "react-bootstrap";
import { crearLog } from "../utils";

export default function ActualizarUsuario() {
  const navigate = useNavigate();
  const { id } = useParams();

  const [error, setError] = useState("");
  const [data, setData] = useState();
  const [activo, setActivo] = useState(false);
  const [registroExitoso, setRegistroExitoso] = useState("");

  useEffect(() => {
    const token = localStorage.getItem("token");
    fetch(`${import.meta.env.VITE_API_URL}/usuarioPorId?id=${id}`, {
      method: "GET",
      headers: {
        "Content-Type": "application/json",
        Authorization: `Bearer ${token}`,
      },
    })
      .then((res) => res.json())
      .then((data) => {
        setData(data);
        setActivo(data.activo);
      })
      .catch((err) => setError(err));
  }, []);

  const enviarFormulario = (e) => {
    e.preventDefault();
    const token = localStorage.getItem("token");
    const idUsuario = localStorage.getItem("idUsuario")
    setError("");

    fetch(`${import.meta.env.VITE_API_URL}/api/usuario`, {
      method: "PUT",
      headers: {
        "Content-Type": "application/json",
        Authorization: `Bearer ${token}`,
      },
      body: JSON.stringify({
        id,
        activo,
      }),
    })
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
        console.log(data);
        setRegistroExitoso("Estado de usuario actualizado exitosamente, redirigiendo a panel de usuarios!");
        crearLog(`El administrado con id ${idUsuario} ${activo ? "activo" : "inactivo"} usuario con id ${id}`);
        setTimeout(() => {
          navigate("/usuariosadmin");
        }, 4000);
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
          <h3 className="text-center mb-4">Actualizar Usuario</h3>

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
            {registroExitoso}
          </Alert>

          <Form onSubmit={enviarFormulario}>
            <Form.Group controlId="correo" className="mb-3">
              <Form.Label>Correo electrónico</Form.Label>
              <Form.Control
                disabled
                value={data ? data.nombre : ""}
                type="email"
                placeholder="Ingresa tu correo"
                required
              />
            </Form.Group>

            <Form.Check
              className="mb-3"
              type="switch"
              label={activo ? "Activo" : "Inactivo"}
              checked={activo}
              onChange={(e) => setActivo(e.target.checked)}
            />

            <div className="d-grid gap-2">
              <Button variant="primary" type="submit">
                Actualizar
              </Button>
            </div>
          </Form>
        </Col>
      </Row>
    </Container>
  );
}
