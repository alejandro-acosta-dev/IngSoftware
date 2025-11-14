import { Routes, Route } from "react-router-dom";
import Layout from "./componentes/Layout";
import Login from './pages/Login';
import Home from './pages/Home';
import AdminHome from './pages/AdminHome';
import Test from './pages/Test';
import Register from './pages/Register';
import Admin from './pages/Admin';
import UsuariosAdmin from "./pages/UsuariosAdmin";
import LogsAdmin from "./pages/LogsAdmin";
import ActualizarUsuario from "./pages/ActualizarUsuario";
import Dashboard from "./pages/Dashboard";
import PreguntasAdmin from "./pages/Admin/PreguntasAdmin";
import PruebasAdmin from "./pages/Admin/PruebasAdmin";

export default function App() {
  return (
    <Routes>
      <Route path="/" element={<Home />} />
      <Route path="/login" element={<Login />} />
      <Route path="/adminhome" element={<AdminHome />} />
      <Route path="/test" element={<Test />} />
      <Route path="/register" element={<Register />} />
      <Route path="/dashboard" element={<Dashboard />} />
      <Route path="/" element={<Layout />}>
        <Route path="/admin" element={<Admin />} />
        <Route path="/usuariosadmin" element={<UsuariosAdmin />} />
        <Route path="/logsadmin" element={<LogsAdmin />} />
        <Route path="/actualizar/:id" element={<ActualizarUsuario />} />
        <Route path="/preguntas_admin" element={<PreguntasAdmin />} />
        <Route path="/pruebas_admin" element={<PruebasAdmin />} />
      </Route>
    </Routes>
  );
}