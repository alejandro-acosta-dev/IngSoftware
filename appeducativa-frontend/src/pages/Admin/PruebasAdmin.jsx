import { useState, useEffect } from "react";
import { useNavigate } from "react-router-dom";
import { Table, Button, Alert, Modal, Container, Row, Col, Form } from "react-bootstrap";
import { crearLog, formatFecha } from "../../utils";

export default function PruebasAdmin() {
  const navigate = useNavigate();

  const token = localStorage.getItem("token");
  const [data, setData] = useState([]);
  const [dataOriginal, setDataOriginal] = useState([]);
  const [show, setShow] = useState(false);
  const [textAlert, setTextAlert] = useState("");
  const [typeAlert, setTypeAlert] = useState("");
  const [filtro, setFiltro] = useState("");

  function getData() {
    fetch(`${import.meta.env.VITE_API_URL}/dashboardListAdmin`, {
      method: "GET",
      headers: {
        "Content-Type": "application/json",
        Authorization: `Bearer ${token}`,
      },
    })
      .then((res) => res.json())
      .then((data) => {
        setData(data);
        setDataOriginal(data);
      })
      .catch((err) => console.error("Error:", err));
  }

  function eliminar(id) {
    const idUsuario = localStorage.getItem("idUsuario");

    fetch(`${import.meta.env.VITE_API_URL}/prueba?id=${id}`, {
      method: "DELETE",
      headers: {
        "Content-Type": "application/json",
        Authorization: `Bearer ${token}`,
      },
    })
      .then((response) => {
        if (!response.ok) {
          console.log("Error");
        }
        return response.json();
      })
      .then((data) => {
        crearLog(
          `El usuario con Id ${idUsuario} eliminó la prueba con Id ${id}`
        );
        setShow(false);
        getData();
      })
      .catch((error) => {
        console.log(error);
        setTextAlert(error);
        setTypeAlert("danger");
      });
  }

  useEffect(() => {
    getData();
  }, []);

  function aplicarFiltro(e) {
    const textoFiltro = e.target.value;
    setFiltro(textoFiltro);

    setData(
      dataOriginal.filter((filtro) => filtro.nombre.includes(textoFiltro))
    );
  }

  function limpiar() {
    setData(dataOriginal);
    setFiltro("");
  }

  return (
    <>
      <h3 className="text-center mb-4">Lista de pruebas</h3>

      <Container className="mb-4">
        <Row>
          <Col md="3"></Col>
          <Col md="3">
            <Form.Control
              placeholder="Filtro por usuario"
              value={filtro}
              onChange={aplicarFiltro}
              type="text"
            />
          </Col>
          <Col md="2">
            <Button
              variant="primary"
              onClick={limpiar}
              style={{ width: "100%" }}
            >
              Limpiar filtro
            </Button>
          </Col>
        </Row>
      </Container>
      <Modal show={show}>
        <Modal.Body>Está seguro de eliminar esta prueba?</Modal.Body>
        <Modal.Footer>
          <Button variant="secondary" onClick={() => setShow(false)}>
            Cerrar
          </Button>
          <Button variant="primary" onClick={eliminar}>
            Confirmar
          </Button>
        </Modal.Footer>
      </Modal>

      <Alert
        style={{ display: textAlert ? "block" : "none" }}
        key={typeAlert}
        variant={typeAlert}
      >
        {textAlert}
      </Alert>

      <Table
        striped
        bordered
        hover
        size="sm"
        style={{ width: "50%", margin: "auto" }}
      >
        <thead>
          <tr>
            <th>Fecha creación</th>
            <th>Puntaje</th>
            <th>Usuario</th>
            <th style={{ textAlign: "center" }}>Acciones</th>
          </tr>
        </thead>
        <tbody>
          {data.map((u) => (
            <tr>
              <td>{formatFecha(u.fechaCreacion)}</td>
              <td
                className={`fs-4 fw-bold ${
                  u.puntaje <= 5
                    ? "text-danger"
                    : u.puntaje > 5 && u.puntaje <= 7
                    ? "text-warning"
                    : "text-success"
                }`}
                style={{ textAlign: "center" }}
              >
                {u.puntaje * 10} %
              </td>
              <td>{u.nombre}</td>
              <td style={{ textAlign: "center" }}>
                <Button variant="danger" onClick={() => setShow(true)}>
                  Eliminar
                </Button>
              </td>
            </tr>
          ))}
        </tbody>
      </Table>
    </>
  );
}
