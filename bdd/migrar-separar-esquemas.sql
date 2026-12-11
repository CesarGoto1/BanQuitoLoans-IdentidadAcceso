-- BanQuito Loans
-- dbParametrizacionIdentidad - separar esquemas
-- Mueve las tablas de parametrizacionIdentidad a los esquemas parametrizacion e identidadAcceso.
-- GRUPO B
-- 11/12/2026

CREATE SCHEMA IF NOT EXISTS "parametrizacion";
CREATE SCHEMA IF NOT EXISTS "identidadAcceso";

ALTER TABLE "parametrizacionIdentidad"."definicionesParametro" SET SCHEMA "parametrizacion";
ALTER TABLE "parametrizacionIdentidad"."valoresParametro" SET SCHEMA "parametrizacion";
ALTER TABLE "parametrizacionIdentidad"."tramosCartera" SET SCHEMA "parametrizacion";
ALTER TABLE "parametrizacionIdentidad"."roles" SET SCHEMA "identidadAcceso";
ALTER TABLE "parametrizacionIdentidad"."usuarios" SET SCHEMA "identidadAcceso";

DROP SCHEMA "parametrizacionIdentidad";
