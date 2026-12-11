-- BanQuito Loans
-- IdentidadAcceso - datos iniciales
-- Roles CLIENTE y ANALISTA y usuarios de demostración.
-- GRUPO B
-- 11/12/2026

INSERT INTO "identidadAcceso"."roles" ("codigo", "nombre", "usuarioCreacion")
VALUES ('CLIENTE', 'Cliente', 'carga-inicial'),
       ('ANALISTA', 'Analista de crédito', 'carga-inicial');

INSERT INTO "identidadAcceso"."usuarios" ("cedula", "nombre", "idRol", "usuarioCreacion")
SELECT u."cedula", u."nombre", r."idRol", 'carga-inicial'
FROM (VALUES ('1799999901', 'Analista Demo Uno', 'ANALISTA'),
             ('1799999902', 'Analista Demo Dos', 'ANALISTA'),
             ('1721001400', 'Ana Isabel Pérez López', 'CLIENTE'),
             ('1731001473', 'Luis Alejandro Herrera Chávez', 'CLIENTE'),
             ('1741001547', 'María Elena Paredes Molina', 'CLIENTE'),
             ('1751001619', 'Carlos Javier González Proaño', 'CLIENTE'),
             ('1701001685', 'Sofía Patricia Mendoza Flores', 'CLIENTE')) AS u("cedula", "nombre", "codigoRol")
JOIN "identidadAcceso"."roles" r ON r."codigo" = u."codigoRol";
