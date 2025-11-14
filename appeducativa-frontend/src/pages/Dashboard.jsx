import React, { useEffect, useState } from "react";
import { Card, Container, Row, Col } from "react-bootstrap";
import { formatFecha } from "../utils";

export default function Dashboard() {
  const [pruebas, setPruebas] = useState([]);

  useEffect(() => {
    const token = localStorage.getItem("token");
    const idUsuario = localStorage.getItem("idUsuario");

    fetch(`${import.meta.env.VITE_API_URL}/dashboard?id=${idUsuario}`, {
      method: "GET",
      headers: {
        "Content-Type": "application/json",
        Authorization: `Bearer ${token}`,
      },
    })
      .then((res) => res.json())
      .then((data) => setPruebas(data))
      .catch((err) => console.error("Error:", err));
  }, []);

  if (!pruebas || pruebas.length === 0)
    return <p className="text-center mt-4">Cargando...</p>;

  return (
    <Container className="mt-5">
      <h3 className="text-center mb-4">Dashboard</h3>

      <Row className="justify-content-center">
        {pruebas.map((p, index) => (
          <Col key={index} xs={12} sm={6} md={4} lg={3} className="mb-4">
            <Card className="shadow border-0 text-center h-100">
              <Card.Body>
                <Card.Title className="mb-3 fw-bold text-primary">
                  Resultado de la Prueba
                </Card.Title>

                <Card.Text>
                  <strong>Fecha de realización</strong> <br />
                  {formatFecha(p.fechaCreacion)}
                </Card.Text>

                <Card.Text className="mt-3">
                  <strong>Puntaje:</strong>
                  <div
                    className={`fs-3 fw-bold ${
                      p.puntaje <= 5
                        ? "text-danger"
                        : p.puntaje > 5 && p.puntaje <= 7
                        ? "text-warning"
                        : "text-success"
                    }`}
                  >
                    {p.puntaje * 10}%
                  </div>
                </Card.Text>
              </Card.Body>
            </Card>
          </Col>
        ))}
      </Row>
    </Container>
  );
}
