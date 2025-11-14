import { useState, useEffect } from "react";
import { useNavigate } from "react-router-dom";
import { Table, Button, Alert, Modal } from "react-bootstrap";
import { crearLog } from "../utils";

export default function UsuariosAdmin() {
  const navigate = useNavigate();

  const token = localStorage.getItem("token");
  const [data, setData] = useState([]);
  const [textAlert, setTextAlert] = useState("");
  const [typeAlert, setTypeAlert] = useState("");
  const [dataEliminarUsuario, setDataEliminarUsuario] = useState({
    id: null,
    roles: null,
  });

  const [show, setShow] = useState(false);

  function getData() {
    fetch(`${import.meta.env.VITE_API_URL}/obtenerUsuarios`, {
      method: "GET",
      headers: {
        "Content-Type": "application/json",
        Authorization: `Bearer ${token}`,
      },
    })
      .then((res) => res.json())
      .then((data) => {
        data = data.filter((d) => d.activo === true);
        setData(data);
      })
      .catch((err) => console.error("Error:", err));
  }

  useEffect(() => {
    getData();
  }, []);

  function eliminarUsuario() {
    if (dataEliminarUsuario.roles.some((r) => r.nombre === "ADMIN")) {
      setTimeout(() => {
        setTextAlert("");
      }, 4000);
      setShow(false);
      setTextAlert("No se pueden eliminar administradores");
      setTypeAlert("danger");
      return;
    }

    const idUsuario = localStorage.getItem("idUsuario");
    fetch(
      `${import.meta.env.VITE_API_URL}/api/usuario?id=${
        dataEliminarUsuario.id
      }`,
      {
        method: "DELETE",
        headers: {
          "Content-Type": "application/json",
          Authorization: `Bearer ${token}`,
        },
      }
    )
      .then((response) => {
        if (!response.ok) {
          console.log("Error");
        }
        return response.json();
      })
      .then((data) => {
        setTimeout(() => {
          setTextAlert("");
        }, 5000);
        crearLog(
          `El usuario con Id ${idUsuario} eliminó al usuario con Id ${dataEliminarUsuario.id}`
        );
        setTextAlert(data.message);
        setShow(false);
        setTypeAlert("success");
        getData();
      })
      .catch((error) => {
        console.log(error);
        setTextAlert(error);
        setTypeAlert("danger");
      });
  }

  return (
    <>
      <h3 className="text-center mb-4">Lista de usuarios</h3>

      <Modal show={show}>
        <Modal.Body>Está seguro de eliminar este usuario?</Modal.Body>
        <Modal.Footer>
          <Button variant="secondary" onClick={() => setShow(false)}>
            Cerrar
          </Button>
          <Button variant="primary" onClick={eliminarUsuario}>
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
        style={{ width: "70%", margin: "auto" }}
      >
        <thead>
          <tr>
            <th>Correo electrónico</th>
            <th>Activo</th>
            <th>Roles</th>
            <th style={{ textAlign: "center" }}>Acciones</th>
          </tr>
        </thead>
        <tbody>
          {data.map((u) => (
            <tr>
              <td>{u.nombre}</td>
              <td
                style={{
                  fontWeight: "bold",
                  color: u.activo ? "green" : "red",
                }}
              >
                {u.activo ? "Activo" : "Inactivo"}
              </td>
              <td>{u.roles.map((rol) => rol.nombre).join(", ")}</td>
              <td style={{ textAlign: "center" }}>
                {/*<Button
                  style={{
                    display: u.roles.some((r) => r.nombre === "ADMIN")
                      ? "none"
                      : "inline-block",
                  }}
                  variant="warning"
                >
                  Asignar Admin
                </Button>
                &nbsp;*/}
                <Button
                  variant="danger"
                  onClick={() => {
                    setDataEliminarUsuario({ id: u.id, roles: u.roles });
                    setShow(true);
                  }}
                >
                  Eliminar
                </Button>
                &nbsp;
                <Button
                  variant="success"
                  onClick={() => navigate(`/actualizar/${u.id}`)}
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
