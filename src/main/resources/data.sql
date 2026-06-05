INSERT INTO CANAL (idCanal, canNombre, canDescripcion) VALUES
(1, 'WhatsApp', 'Conversaciones por WhatsApp y mensajes directos'),
(2, 'Instagram', 'Mensajes y comentarios desde Instagram'),
(3, 'Facebook', 'Leads, mensajes y comentarios desde Facebook'),
(4, 'Llamada', 'Contacto telefonico directo');

INSERT INTO PERSONA (idPersona, perEstado, perDNI, perNombre, perApellido, perTelefono, perEmail, perDireccion, perCanalNombre, perCanalInicialFK) VALUES
(1, 'CLIENTE', '12345678', 'Ana', 'Torres', '987654321', 'ana.torres@example.com', 'Av. Los Clientes 120', 'WhatsApp', 1),
(2, 'INTERESADO', '87654321', 'Luis', 'Ramos', '912345678', 'luis.ramos@example.com', NULL, 'Instagram', 2),
(3, 'INTERESADO', '45678912', 'Maria', 'Diaz', '923456789', 'maria.diaz@example.com', NULL, 'Facebook', 3),
(4, 'DESCARTADO', '56789123', 'Carlos', 'Mendoza', '934567890', NULL, NULL, 'Llamada', 4);

INSERT INTO INTERACCION (idInteraccion, intFecha, intDescripcion, idPersonaFK, idCanalFK) VALUES
(1, CURRENT_DATE, 'Consulta inicial por WhatsApp. Cliente solicita catalogo.', 1, 1),
(2, CURRENT_DATE, 'Llamada de confirmacion y cierre de compra.', 1, 4),
(3, CURRENT_DATE, 'Interesado consulta disponibilidad por Instagram.', 2, 2),
(4, CURRENT_DATE, 'Lead captado desde Facebook con interes en promociones.', 3, 3),
(5, CURRENT_DATE, 'Contacto descartado por falta de respuesta.', 4, 4);

ALTER TABLE CANAL ALTER COLUMN idCanal RESTART WITH 5;
ALTER TABLE PERSONA ALTER COLUMN idPersona RESTART WITH 5;
ALTER TABLE INTERACCION ALTER COLUMN idInteraccion RESTART WITH 6;
