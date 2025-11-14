import { Container, Navbar, Nav, Button } from "react-bootstrap";
import { Outlet, Link, useNavigate } from "react-router-dom";

export default function Layout() {
  const navigate = useNavigate();

  const handleLogout = () => {
    // 👉 Aquí puedes limpiar el token
    localStorage.removeItem("token");
    // Redirigir al login
    navigate("/login");
  };

  return (
    <div className="d-flex flex-column min-vh-100">
      {/* Navbar fija arriba */}
      <Navbar bg="primary" variant="dark" expand="lg">
        <Container>
          <Navbar.Brand as={Link} to="/admin">
            Mi App
          </Navbar.Brand>
          <Navbar.Brand as={Link} to="/adminhome">
            Panel
          </Navbar.Brand>

          {/* Menú izquierda */}
          <Nav className="me-auto">
            <Nav.Link as={Link} to="/usuariosadmin">
              Usuarios
            </Nav.Link>
            <Nav.Link as={Link} to="/logsadmin">
              Logs
            </Nav.Link>
             <Nav.Link as={Link} to="/preguntas_admin">
              Preguntas
            </Nav.Link>
             <Nav.Link as={Link} to="/pruebas_admin">
              Pruebas
            </Nav.Link>
          </Nav>

          {/* Menú derecha */}
          <Nav className="ms-auto">
            <Button variant="outline-light" onClick={handleLogout}>
              Cerrar sesión
            </Button>
          </Nav>
        </Container>
      </Navbar>

      {/* Contenido central */}
      <Container className="flex-grow-1 my-4">
        <Outlet /> {/* Aquí cambian las páginas */}
      </Container>

      {/* Footer */}
      <footer className="bg-primary text-white text-center py-3 mt-auto">
        © {new Date().getFullYear()} App Educativa
      </footer>
    </div>
  );
}
