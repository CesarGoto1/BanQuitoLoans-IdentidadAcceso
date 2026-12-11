import { Navigate } from 'react-router-dom';
import { leerSesion } from '../servicios/sesion.js';

export default function RutaAnalista({ children }) {
  const sesion = leerSesion();
  if (!sesion || sesion.rol !== 'ANALISTA') {
    return <Navigate to="/" replace />;
  }
  return children;
}
