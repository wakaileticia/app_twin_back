INSERT INTO SENSOR_READING (sensor_name, sensor_value, unit, status, timestamp) VALUES
-- Cilindro Direito
('Cilindro Direito', 5.2, 'bar', 'OK', TIMESTAMP '2025-10-12 10:00:00'),
('Cilindro Direito', 5.0, 'bar', 'OK', TIMESTAMP '2025-10-12 10:01:00'),
('Cilindro Direito', 4.6, 'bar', 'ATENÇÃO', TIMESTAMP '2025-10-12 10:02:00'),
('Cilindro Direito', 4.1, 'bar', 'FALHA', TIMESTAMP '2025-10-12 10:03:00'),

-- Cilindro Esquerdo
('Cilindro Esquerdo', 4.9, 'bar', 'OK', TIMESTAMP '2025-10-12 10:00:00'),
('Cilindro Esquerdo', 4.7, 'bar', 'ATENÇÃO', TIMESTAMP '2025-10-12 10:01:00'),
('Cilindro Esquerdo', 4.3, 'bar', 'FALHA', TIMESTAMP '2025-10-12 10:02:00'),

-- Reservatório de Ar
('Reservatório de Ar', 85.0, '%', 'OK', TIMESTAMP '2025-10-12 10:00:00'),
('Reservatório de Ar', 82.5, '%', 'OK', TIMESTAMP '2025-10-12 10:01:00'),
('Reservatório de Ar', 79.0, '%', 'ATENÇÃO', TIMESTAMP '2025-10-12 10:02:00'),
('Reservatório de Ar', 73.0, '%', 'FALHA', TIMESTAMP '2025-10-12 10:03:00'),

-- Válvula Principal
('Válvula Principal', 1, 'estado', 'ABERTA', TIMESTAMP '2025-10-12 10:00:00'),
('Válvula Principal', 0, 'estado', 'FECHADA', TIMESTAMP '2025-10-12 10:01:00'),

-- Temperatura Interna
('Temperatura Interna', 36.4, '°C', 'OK', TIMESTAMP '2025-10-12 10:00:00'),
('Temperatura Interna', 37.5, '°C', 'ATENÇÃO', TIMESTAMP '2025-10-12 10:01:00'),
('Temperatura Interna', 39.0, '°C', 'FALHA', TIMESTAMP '2025-10-12 10:02:00');
