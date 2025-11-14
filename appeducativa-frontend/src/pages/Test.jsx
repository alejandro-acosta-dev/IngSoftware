import { useEffect, useState } from "react";
import { useNavigate } from "react-router-dom";
import InstruccionesPrueba from "../componentes/InstruccionesPrueba";
import { Card, Button, Form } from "react-bootstrap";

export default function Test() {
  const navigate = useNavigate();
  const token = localStorage.getItem("token");
  const idUsuario = localStorage.getItem("idUsuario");

  const [data, setData] = useState([]);
  const [ocultarInstruciones, setOcultarInstrucciones] = useState(false);
  const [seleccionadas, setSeleccionadas] = useState([
    0, 0, 0, 0, 0, 0, 0, 0, 0, 0,
  ]);
  const [validarVacios, setValidarVacios] = useState([]);

  const mostrarPrueba = () => {
    setOcultarInstrucciones(true);
  };

  const formatearDatos = (data) => {
    const agrupado = Object.values(
      data.reduce((acc, item) => {
        if (!acc[item.id_pregunta]) {
          acc[item.id_pregunta] = {
            id_pregunta: item.id_pregunta,
            pregunta: item.pregunta,
            respuestas: [],
          };
        }

        acc[item.id_pregunta].respuestas.push({
          id_respuesta: item.id_respuesta,
          respuesta: item.respuesta,
          correcta: item.correcta,
        });

        return acc;
      }, {})
    );
    return desarodenarDatos(agrupado);
  };

  const desarodenarDatos = (datos) => {
    for (let i = datos.length - 1; i > 0; i--) {
      const j = Math.floor(Math.random() * (i + 1)); // índice aleatorio
      [datos[i], datos[j]] = [datos[j], datos[i]]; // intercambia elementos
    }
    return datos;
  };

  const handleChange = (indexPregunta, correcta) => {
    const validarSeleccion = [...validarVacios];
    if (!validarSeleccion.includes(indexPregunta)) {
      validarSeleccion.push(indexPregunta);
      setValidarVacios(validarSeleccion);
    }

    const copiaArregloSeleccionados = [...seleccionadas];
    copiaArregloSeleccionados[indexPregunta] = correcta === "true" ? 1 : 0;
    setSeleccionadas(copiaArregloSeleccionados);
  };

  const enviarPrueba = () => {
    if (validarVacios.length < 10) {
      alert("Se debe responder todas las preguntas!");
      return;
    }

    let puntaje = 0;

    for (const n of seleccionadas) {
      puntaje += n;
    }

    fetch(`${import.meta.env.VITE_API_URL}/prueba`, {
      method: "POST",
      headers: {
        "Content-Type": "application/json",
      },
      body: JSON.stringify({
        fechaCreacion: new Date(),
        puntaje,
        usuarioId: idUsuario,
      }),
    })
      .then((response) => {
        return response.json();
      })
      .then((data) => {
        navigate("/dashboard");
      })
      .catch((error) => {
        console.error("Error:", error);
        return false;
      });
  };

  useEffect(() => {
    fetch(`${import.meta.env.VITE_API_URL}/prueba`, {
      method: "GET",
      headers: {
        "Content-Type": "application/json",
        Authorization: `Bearer ${token}`,
      },
    })
      .then((res) => res.json())
      .then((data) => {
        console.log(formatearDatos(data));
        // eslint-disable-next-line no-debugger
        debugger;
        setData(formatearDatos(data));
      })
      .catch((err) => console.error("Error:", err));
  }, []);

  return (
    <>
      {!ocultarInstruciones && (
        <InstruccionesPrueba mostrarPrueba={mostrarPrueba} />
      )}

      {ocultarInstruciones && (
        <div className="d-flex justify-content-center align-items-center mt-5 bg-light">
          <Card
            style={{ width: "40rem", boxShadow: "0 4px 10px rgba(0,0,0,0.1)" }}
          >
            <Card.Title className="text-center mb-3 fw-bold fs-4 mb-5 mt-1">
              Prueba de conocimiento
            </Card.Title>
            {data.map((pregunta, index) => (
              <div key={index} className="mb-4 p-3">
                <p className="fw-bold">
                  {index + 1}) {pregunta.pregunta}
                </p>

                {pregunta.respuestas.map((respuesta) => (
                  <div key={respuesta.id_respuesta}>
                    <input
                      type="radio"
                      name={`pregunta-${pregunta.id_pregunta}`}
                      value={respuesta.id_respuesta}
                      onChange={() => handleChange(index, respuesta.correcta)}
                    />
                    <label className="ms-2">{respuesta.respuesta}</label>
                  </div>
                ))}
              </div>
            ))}

            <Card.Body>
              <Button variant="primary" size="lg" onClick={enviarPrueba}>
                Enviar Prueba
              </Button>
            </Card.Body>
          </Card>
        </div>
      )}
    </>
  );
}
