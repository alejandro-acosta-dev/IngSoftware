import React from "react";
import { Card, Button, ListGroup } from "react-bootstrap";

const InstruccionesPrueba = ({ mostrarPrueba }) => {
  return (
    <div className="d-flex justify-content-center align-items-center vh-100 bg-light">
      <Card style={{ width: "28rem", boxShadow: "0 4px 10px rgba(0,0,0,0.1)" }}>
        <Card.Body>
          <Card.Title className="text-center mb-3 fw-bold fs-4">
            🧠 Bienvenido a la prueba
          </Card.Title>
          <Card.Text className="text-muted text-center mb-3">
            Antes de comenzar, por favor lee las siguientes instrucciones:
          </Card.Text>

          <ListGroup variant="flush" className="mb-4">
            <ListGroup.Item>✔️ Asegúrate de tener buena conexión a Internet.</ListGroup.Item>
            <ListGroup.Item>⏱️ El test tiene un tiempo límite, no podrás pausarlo.</ListGroup.Item>
            <ListGroup.Item>📵 No recargues ni cierres la página durante la prueba.</ListGroup.Item>
            <ListGroup.Item>📝 Responde todas las preguntas antes de enviar.</ListGroup.Item>
          </ListGroup>

          <div className="d-flex justify-content-center">
            <Button variant="primary" size="lg" onClick={mostrarPrueba}>
              Comenzar Prueba
            </Button>
          </div>
        </Card.Body>
      </Card>
    </div>
  );
};

export default InstruccionesPrueba;
