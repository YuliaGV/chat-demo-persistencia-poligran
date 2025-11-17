INSERT INTO paises VALUES
(1, 'Colombia'),
(2, 'México'),
(3, 'Perú'),
(4, 'Chile'),
(5, 'Argentina');

INSERT INTO ciudades VALUES
(1, 'Bogotá', 1),
(2, 'Medellín', 1),
(3, 'Cali', 1),
(4, 'Ciudad de México', 2),
(5, 'Guadalajara', 2);

INSERT INTO localizaciones VALUES
(1, 'Calle 45 # 99-88', 1),       
(2, 'Carrera 34 # 31-08', 2),  
(3, 'Avenida Loquesea # 44-34', 3),
(4, 'Av. México 150', 4), 
(5, 'Av. Dorada 3000', 5); 

INSERT INTO departamentos VALUES
(1, 'Recursos Humanos', 1),
(2, 'Finanzas', 2),
(3, 'Tecnología', 3),
(4, 'Comercial', 4),
(5, 'Logística', 5);

INSERT INTO cargos VALUES
(1, 'Gerente',     5000.00,  9000.00),
(2, 'Coordinador', 3500.00,  6000.00),
(3, 'Analista',    2500.00,  4000.00),
(4, 'Auxiliar',    1500.00,  2500.00),
(5, 'Director',    7000.00, 12000.00);

INSERT INTO empleados VALUES
(1, 'Shakira', 'Mebarak', 'shakira.mebarak@empresa.com', '1980-02-02', 8500000, 500000, 5, NULL, 1),
(2, 'Carlos', 'Vives', 'carlos.vives@empresa.com', '1961-08-07', 5500000, 300000, 1, 1, 2),
(3, 'James', 'Rodríguez', 'james.rodriguez@empresa.com', '1991-07-12', 3200000, 150000, 3, 2, 3),
(4, 'Karol', 'G', 'karol.g@empresa.com', '1991-02-14', 1800000, 80000, 4, 2, 4),
(5, 'Maluma', 'Londoño', 'maluma.londono@empresa.com', '1994-01-28', 4200000, 120000, 2, 1, 5);

INSERT INTO historico VALUES
(1, '2022-01-15', 4, 1),
(2, '2021-12-30', 3, 2),
(3, '2020-06-20', 2, 3),
(4, '2023-03-10', 1, 4),
(5, '2023-07-01', 5, 5);



