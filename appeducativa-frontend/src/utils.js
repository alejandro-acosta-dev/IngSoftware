export function validarContraseña(contrasena) {
  const regex = /^(?=.*[a-z])(?=.*[A-Z])(?=.*[^a-zA-Z0-9]).{8,}$/;
  return regex.test(contrasena);
}

export function crearLog(descripcion) {
  const idUsuario = localStorage.getItem("idUsuario");
  fetch(`${import.meta.env.VITE_API_URL}/log`, {
    method: "POST",
    headers: {
      "Content-Type": "application/json",
    },
    body: JSON.stringify({
      descripcion,
      fecha: new Date(),
      usuarioId: idUsuario
    }),
  })
    .then((response) => {
      if (!response.ok) {
        console.log("Error");
        return false;
      }
      return response.json();
    })
    .then((data) => {
      console.log(data);
      return true;
    })
    .catch((error) => {
      console.error("Error:", error);
      return false;
    });
}

export function formatFecha(fecha){
    const f = new Date(fecha).toLocaleDateString("es-ES", {
      day: "2-digit",
      month: "long",
      year: "numeric",
      hour: "2-digit",
      minute: "2-digit",
    });
    return f;
  };
