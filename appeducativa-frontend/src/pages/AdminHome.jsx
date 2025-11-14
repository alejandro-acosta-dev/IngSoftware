import { Container, Row, Col, Button } from "react-bootstrap";
import { useNavigate } from "react-router-dom";

export default function AdminHome() {
  const navigate = useNavigate();

  return (
    <Container
      fluid
      className="d-flex justify-content-center align-items-center vh-100"
    >
      <Row className="w-100 text-center">
        <Col md={6} className="mb-3">
          <Button
            variant="primary"
            className="w-100 py-5 fs-3"
            onClick={() => navigate("/test")}
          >
            Ir al Test
          </Button>
        </Col>

        <Col md={6} className="mb-3">
          <Button
            variant="success"
            className="w-100 py-5 fs-3"
            onClick={() => navigate("/admin")}
          >
            Ir al Panel Administrativo
          </Button>
        </Col>

        <Col md={6} className="mb-3">
          <Button
            style={{color: "white"}}
            variant="warning"
            className="w-100 py-5 fs-3"
            onClick={() => navigate("/dashboard")}
          >
            Dashboard
          </Button>
        </Col>
      </Row>
    </Container>
  );
}
