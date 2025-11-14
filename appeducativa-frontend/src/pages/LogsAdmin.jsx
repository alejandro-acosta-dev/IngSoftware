import { useState, useEffect } from "react";
import { Table, Button, Alert } from "react-bootstrap";

export default function LogsAdmin() {
  const token = localStorage.getItem("token");
  const [data, setData] = useState([]);

  useEffect(() => {
    fetch(`${import.meta.env.VITE_API_URL}/log`, {
      method: "GET",
      headers: {
        "Content-Type": "application/json",
        Authorization: `Bearer ${token}`,
      },
    })
      .then((res) => res.json())
      .then((data) => setData(data))
      .catch((err) => console.error("Error:", err));
  }, []);

  return (
    <>
      <h3 className="text-center mb-4">Lista de logs</h3>

      <Table
        striped
        bordered
        hover
        size="sm"
        style={{ width: "70%", margin: "auto" }}
      >
        <thead>
          <tr>
            <th>Descripción</th>
            <th>Fecha</th>
            <th>Hora</th>
            <th>Usuario responsable</th>
          </tr>
        </thead>
        <tbody>
          {data.map((l) => {
            const fecha = new Date(l.fecha.replace(" ", "T"));
            return (
              <tr>
                <td>{l.descripcion}</td>
                <td>
                  {fecha.getDate()}-{fecha.getMonth() + 1}-{fecha.getFullYear()}
                </td>
                <td>
                  {fecha.getHours()}:{fecha.getMinutes()}
                </td>
                <td>{l.nombre}</td>
              </tr>
            );
          })}
        </tbody>
      </Table>
    </>
  );
}
