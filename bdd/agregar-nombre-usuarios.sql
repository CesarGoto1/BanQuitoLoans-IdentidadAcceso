-- BanQuito Loans
-- IdentidadAcceso - agregar nombre a usuarios
-- Agrega la columna nombre a una base ya creada; usar solo si la tabla usuarios ya existía.
-- GRUPO B
-- 11/12/2026

ALTER TABLE "identidadAcceso"."usuarios" ADD COLUMN "nombre" VARCHAR(100);

UPDATE "identidadAcceso"."usuarios" u
SET "nombre" = d."nombre"
FROM (VALUES ('1799999901', 'Analista Demo Uno'),
             ('1799999902', 'Analista Demo Dos'),
             ('1721001400', 'Ana Isabel Pérez López'),
             ('1731001473', 'Luis Alejandro Herrera Chávez'),
             ('1741001547', 'María Elena Paredes Molina'),
             ('1751001619', 'Carlos Javier González Proaño'),
             ('1701001685', 'Sofía Patricia Mendoza Flores')) AS d("cedula", "nombre")
WHERE u."cedula" = d."cedula";

ALTER TABLE "identidadAcceso"."usuarios" ALTER COLUMN "nombre" SET NOT NULL;
