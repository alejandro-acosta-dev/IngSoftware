import { useState, useEffect } from "react";
import { useNavigate } from "react-router-dom";
import {
  Table,
  Button,
  Alert,
  Modal,
  Form,
  Container,
  Row,
  Col,
} from "react-bootstrap";
import { crearLog } from "../../utils";

export default function PreguntasAdmin() {
  const navigate = useNavigate();

  const token = localStorage.getItem("token");
  const [data, setData] = useState([]);
  const [dataOriginal, setDataOriginal] = useState([]);
  const [modalEliminar, setModalEliminar] = useState(false);
  const [id, setId] = useState();
  const [enunciado, setEnunciado] = useState();
  const [tipoPregunta, setTipoPregunta] = useState();

  const [mostrarModalPregunta, setMostrarModalPregunta] = useState(false);
  const [textAlert, setTextAlert] = useState("");
  const [typeAlert, setTypeAlert] = useState("");

  const [filtro, setFiltro] = useState("");

  function getData() {
    fetch(`${import.meta.env.VITE_API_URL}/api/pregunta`, {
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

  function eliminar() {
    const idUsuario = localStorage.getItem("idUsuario");

    fetch(`${import.meta.env.VITE_API_URL}/api/pregunta?id=${id}`, {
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
        console.log(data);
        crearLog(
          `El usuario con Id ${idUsuario} eliminó la pregunta con Id ${id}`
        );
        setId();
        setModalEliminar(false);
        setTextAlert(data.message);
        setTypeAlert("success");
        setTimeout(() => {
          setTextAlert("");
        }, 3000);
        getData();
      })
      .catch((error) => {
        console.log(error);
        setTextAlert(error);
        setTypeAlert("danger");
      });
  }

  function gestionPregunta(e) {
    e.preventDefault();
    const form = e.target;

    const enunciado = form.elements.enunciado.value;
    const tipoPregunta = form.elements.tipoPregunta.value;

    let obj = {
      enunciado,
      tipoPregunta,
    };

    if (id) {
      obj = { ...obj, id };
    }

    fetch(`${import.meta.env.VITE_API_URL}/api/pregunta`, {
      method: id ? "PUT" : "POST",
      headers: {
        "Content-Type": "application/json",
        Authorization: `Bearer ${token}`,
      },
      body: JSON.stringify(obj),
    })
      .then(async (response) => {
        form.elements.enunciado.value = "";
        form.elements.tipoPregunta.value = "";
        setMostrarModalPregunta(false);
        setTextAlert(`Pregunta ${id ? "actualizada" : "creada"} con exito`);
        setTypeAlert("success");
        setEnunciado();
        setTipoPregunta();
        setId();
        setTimeout(() => {
          setTextAlert("");
        }, 3000);
        getData();
      })
      .then((data) => {
        form.elements.enunciado.value = "";
        form.elements.tipoPregunta.value = "";
        setMostrarModalPregunta(false);
        setTextAlert(`Pregunta ${id ? "actualizada" : "creada"} con exito`);
        setTypeAlert("success");
        setEnunciado();
        setTipoPregunta();
        setId();
        setTimeout(() => {
          setTextAlert("");
        }, 3000);
        getData();
      })
      .catch((error) => {});
  }

  useEffect(() => {
    getData();
  }, []);

  function aplicarFiltro(e) {
    const textoFiltro = e.target.value;
    setFiltro(textoFiltro);

    if (isNaN(Number(textoFiltro))) {
      setData(
        dataOriginal.filter((filtro) => filtro.enunciado.includes(textoFiltro))
      );
    } else {
      setData(
        dataOriginal.filter((filtro) =>
          filtro.id.toString().includes(textoFiltro)
        )
      );
    }
  }

  function limpiar() {
    setData(dataOriginal);
    setFiltro("");
  }

  return (
    <>
      <h3 className="text-center mb-4" id="title">
        Lista de preguntas
      </h3>

      <Container className="mb-4">
        <Row>
          <Col md="3"></Col>
          <Col md="3">
            <Form.Control
              placeholder="Filtro por enunciado o ID"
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
          <Col md="2">
            <Button
              variant="primary"
              onClick={() => setMostrarModalPregunta(true)}
              style={{ width: "100%" }}
            >
              Crear pregunta
            </Button>
          </Col>
        </Row>
      </Container>

      <Modal show={modalEliminar}>
        <Modal.Body>Está seguro de eliminar esta pregunta?</Modal.Body>
        <Modal.Footer>
          <Button variant="secondary" onClick={() => setModalEliminar(false)}>
            Cerrar
          </Button>
          <Button variant="primary" onClick={eliminar}>
            Confirmar
          </Button>
        </Modal.Footer>
      </Modal>

      <Modal show={mostrarModalPregunta}>
        <Modal.Header closeButton>
          <Modal.Title>Crear pregunta</Modal.Title>
        </Modal.Header>
        <Form onSubmit={gestionPregunta}>
          <Modal.Body>
            <Form.Group controlId="enunciado" className="mb-3">
              <Form.Label>Enunciado</Form.Label>
              <Form.Control
                value={enunciado}
                type="text"
                placeholder="Ingresa enunciado"
                required
                onChange={(e) => setEnunciado(e.target.value)}
              />
            </Form.Group>

            <Form.Group controlId="tipoPregunta" className="mb-3">
              <Form.Select
                aria-label="Default select example"
                defaultValue={tipoPregunta}
              >
                <option>Seleccione tipo de pregunta</option>
                <option value="1">
                  Selección múltiple con unica respuesta
                </option>
                <option value="2">Verdadero o falso</option>
              </Form.Select>
            </Form.Group>
          </Modal.Body>
          <Modal.Footer>
            <Button
              variant="secondary"
              onClick={() => setMostrarModalPregunta(false)}
            >
              Cerrar
            </Button>
            <Button variant="primary" type="submit">
              {id ? "Actualizar" : "Crear"}
            </Button>
          </Modal.Footer>
        </Form>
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
        style={{ width: "90%", margin: "auto" }}
      >
        <thead>
          <tr>
            <th>Id</th>
            <th>Enunciado</th>
            <th>Tipo pregunta</th>
            <th style={{ textAlign: "center" }}>Acciones</th>
          </tr>
        </thead>
        <tbody>
          {data.map((i) => (
            <tr>
              <td>{i.id}</td>
              <td>{i.enunciado}</td>
              <td>
                {i.tipoPregunta === 1
                  ? "Selección múltiple con unica respuesta"
                  : "Verdadero o falso"}
              </td>
              <td style={{ textAlign: "center" }}>
                <Button
                  variant="danger"
                  onClick={() => {
                    setId(i.id);
                    setModalEliminar(true);
                  }}
                >
                  Eliminar
                </Button>
                &nbsp;
                <Button
                  variant="success"
                  onClick={() => {
                    setEnunciado(i.enunciado);
                    setTipoPregunta(i.tipoPregunta);
                    setId(i.id);
                    setMostrarModalPregunta(true);
                  }}
                >
                  Actualizar
                </Button>
              </td>
            </tr>
          ))}
        </tbody>
      </Table>
    </>
  );
}
