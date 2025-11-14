import Container from "react-bootstrap/Container";
import Nav from "react-bootstrap/Nav";
import Navbar from "react-bootstrap/Navbar";
import "./Home.css";

export default function Home() {
  return (
    <div className="background-wrapper">
      <div className="content-overlay">
        <Navbar bg="primary" data-bs-theme="dark" expand="lg">
          <Container>
            <Navbar.Brand href="#home">Icono</Navbar.Brand>
            <Nav className="me-auto">
              <Nav.Link href="login">Iniciar Sesión</Nav.Link>
              <Nav.Link href="register">Registrarse</Nav.Link>
            </Nav>
          </Container>
        </Navbar>
      </div>
    </div>
  );
}
