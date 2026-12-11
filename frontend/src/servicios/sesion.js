const CLAVE_SESION = 'bq-sesion';

export function guardarSesion(sesion) {
  sessionStorage.setItem(CLAVE_SESION, JSON.stringify(sesion));
}

export function leerSesion() {
  const sesion = sessionStorage.getItem(CLAVE_SESION);
  return sesion ? JSON.parse(sesion) : null;
}

export function cerrarSesion() {
  sessionStorage.removeItem(CLAVE_SESION);
}

export function urlConSesion(url, sesion) {
  const destino = new URL(url);
  destino.searchParams.set('cedula', sesion.cedula);
  destino.searchParams.set('nombre', sesion.nombre);
  destino.searchParams.set('rol', sesion.rol);
  return destino.toString();
}
