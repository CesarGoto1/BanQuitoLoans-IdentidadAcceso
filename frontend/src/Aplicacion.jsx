import { Navigate, Route, Routes } from 'react-router-dom';
import InicioSesionPagina from './paginas/InicioSesionPagina.jsx';
import UsuariosPagina from './paginas/UsuariosPagina.jsx';
import RutaAnalista from './componentes/RutaAnalista.jsx';

export default function Aplicacion() {
  return (
    <Routes>
      <Route path="/" element={<InicioSesionPagina />} />
      <Route
        path="/usuarios"
        element={
          <RutaAnalista>
            <UsuariosPagina />
          </RutaAnalista>
        }
      />
      <Route path="*" element={<Navigate to="/" replace />} />
    </Routes>
  );
}
