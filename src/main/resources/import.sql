-- This file allow to write SQL commands that will be emitted in test and dev.
-- The commands are commented as their support depends of the database
-- insert into myentity (id, field) values(1, 'field-1');
-- insert into myentity (id, field) values(2, 'field-2');
-- insert into myentity (id, field) values(3, 'field-3');
-- alter sequence myentity_seq restart with 4;

-- insert de las marcas ; 

INSERT INTO marcas_vehiculo (nombre, activo) VALUES ('RENAULT', true) ON CONFLICT (nombre) DO NOTHING;
INSERT INTO marcas_vehiculo (nombre, activo) VALUES ('CHEVROLET', true) ON CONFLICT (nombre) DO NOTHING;
INSERT INTO marcas_vehiculo (nombre, activo) VALUES ('TOYOTA', true) ON CONFLICT (nombre) DO NOTHING;
INSERT INTO marcas_vehiculo (nombre, activo) VALUES ('MAZDA', true) ON CONFLICT (nombre) DO NOTHING;
INSERT INTO marcas_vehiculo (nombre, activo) VALUES ('NISSAN', true) ON CONFLICT (nombre) DO NOTHING;
INSERT INTO marcas_vehiculo (nombre, activo) VALUES ('KIA', true) ON CONFLICT (nombre) DO NOTHING;
INSERT INTO marcas_vehiculo (nombre, activo) VALUES ('HYUNDAI', true) ON CONFLICT (nombre) DO NOTHING;
INSERT INTO marcas_vehiculo (nombre, activo) VALUES ('VOLKSWAGEN', true) ON CONFLICT (nombre) DO NOTHING;
INSERT INTO marcas_vehiculo (nombre, activo) VALUES ('FORD', true) ON CONFLICT (nombre) DO NOTHING;
INSERT INTO marcas_vehiculo (nombre, activo) VALUES ('BYD', true) ON CONFLICT (nombre) DO NOTHING;
INSERT INTO marcas_vehiculo (nombre, activo) VALUES ('CHERY', true) ON CONFLICT (nombre) DO NOTHING;
INSERT INTO marcas_vehiculo (nombre, activo) VALUES ('BMW', true) ON CONFLICT (nombre) DO NOTHING;
INSERT INTO marcas_vehiculo (nombre, activo) VALUES ('MERCEDES', true) ON CONFLICT (nombre) DO NOTHING;

-- insert de los modelos ; 

-- RENAULT
INSERT INTO modelos_vehiculo (nombre, marca_id, activo) VALUES ('CLIO', (SELECT id FROM marcas_vehiculo WHERE nombre='RENAULT'), true) ON CONFLICT DO NOTHING;
INSERT INTO modelos_vehiculo (nombre, marca_id, activo) VALUES ('TWINGO', (SELECT id FROM marcas_vehiculo WHERE nombre='RENAULT'), true) ON CONFLICT DO NOTHING;
INSERT INTO modelos_vehiculo (nombre, marca_id, activo) VALUES ('LAGUNA', (SELECT id FROM marcas_vehiculo WHERE nombre='RENAULT'), true) ON CONFLICT DO NOTHING;
INSERT INTO modelos_vehiculo (nombre, marca_id, activo) VALUES ('MEGANE', (SELECT id FROM marcas_vehiculo WHERE nombre='RENAULT'), true) ON CONFLICT DO NOTHING;
INSERT INTO modelos_vehiculo (nombre, marca_id, activo) VALUES ('SCENIC', (SELECT id FROM marcas_vehiculo WHERE nombre='RENAULT'), true) ON CONFLICT DO NOTHING;
INSERT INTO modelos_vehiculo (nombre, marca_id, activo) VALUES ('KANGOO', (SELECT id FROM marcas_vehiculo WHERE nombre='RENAULT'), true) ON CONFLICT DO NOTHING;
INSERT INTO modelos_vehiculo (nombre, marca_id, activo) VALUES ('LOGAN', (SELECT id FROM marcas_vehiculo WHERE nombre='RENAULT'), true) ON CONFLICT DO NOTHING;
INSERT INTO modelos_vehiculo (nombre, marca_id, activo) VALUES ('SANDERO', (SELECT id FROM marcas_vehiculo WHERE nombre='RENAULT'), true) ON CONFLICT DO NOTHING;
INSERT INTO modelos_vehiculo (nombre, marca_id, activo) VALUES ('STEPWAY', (SELECT id FROM marcas_vehiculo WHERE nombre='RENAULT'), true) ON CONFLICT DO NOTHING;
INSERT INTO modelos_vehiculo (nombre, marca_id, activo) VALUES ('KOLEOS', (SELECT id FROM marcas_vehiculo WHERE nombre='RENAULT'), true) ON CONFLICT DO NOTHING;
INSERT INTO modelos_vehiculo (nombre, marca_id, activo) VALUES ('FLUENCE', (SELECT id FROM marcas_vehiculo WHERE nombre='RENAULT'), true) ON CONFLICT DO NOTHING;
INSERT INTO modelos_vehiculo (nombre, marca_id, activo) VALUES ('DUSTER', (SELECT id FROM marcas_vehiculo WHERE nombre='RENAULT'), true) ON CONFLICT DO NOTHING;
INSERT INTO modelos_vehiculo (nombre, marca_id, activo) VALUES ('CAPTUR', (SELECT id FROM marcas_vehiculo WHERE nombre='RENAULT'), true) ON CONFLICT DO NOTHING;
INSERT INTO modelos_vehiculo (nombre, marca_id, activo) VALUES ('KWID', (SELECT id FROM marcas_vehiculo WHERE nombre='RENAULT'), true) ON CONFLICT DO NOTHING;
INSERT INTO modelos_vehiculo (nombre, marca_id, activo) VALUES ('ARKANA', (SELECT id FROM marcas_vehiculo WHERE nombre='RENAULT'), true) ON CONFLICT DO NOTHING;
INSERT INTO modelos_vehiculo (nombre, marca_id, activo) VALUES ('KARDIAN', (SELECT id FROM marcas_vehiculo WHERE nombre='RENAULT'), true) ON CONFLICT DO NOTHING;

-- CHEVROLET
INSERT INTO modelos_vehiculo (nombre, marca_id, activo) VALUES ('SPRINT', (SELECT id FROM marcas_vehiculo WHERE nombre='CHEVROLET'), true) ON CONFLICT DO NOTHING;
INSERT INTO modelos_vehiculo (nombre, marca_id, activo) VALUES ('SWIFT', (SELECT id FROM marcas_vehiculo WHERE nombre='CHEVROLET'), true) ON CONFLICT DO NOTHING;
INSERT INTO modelos_vehiculo (nombre, marca_id, activo) VALUES ('CHEVETTE', (SELECT id FROM marcas_vehiculo WHERE nombre='CHEVROLET'), true) ON CONFLICT DO NOTHING;
INSERT INTO modelos_vehiculo (nombre, marca_id, activo) VALUES ('MONZA', (SELECT id FROM marcas_vehiculo WHERE nombre='CHEVROLET'), true) ON CONFLICT DO NOTHING;
INSERT INTO modelos_vehiculo (nombre, marca_id, activo) VALUES ('SAMURAI', (SELECT id FROM marcas_vehiculo WHERE nombre='CHEVROLET'), true) ON CONFLICT DO NOTHING;
INSERT INTO modelos_vehiculo (nombre, marca_id, activo) VALUES ('LUV', (SELECT id FROM marcas_vehiculo WHERE nombre='CHEVROLET'), true) ON CONFLICT DO NOTHING;
INSERT INTO modelos_vehiculo (nombre, marca_id, activo) VALUES ('CORSA', (SELECT id FROM marcas_vehiculo WHERE nombre='CHEVROLET'), true) ON CONFLICT DO NOTHING;
INSERT INTO modelos_vehiculo (nombre, marca_id, activo) VALUES ('AVEO', (SELECT id FROM marcas_vehiculo WHERE nombre='CHEVROLET'), true) ON CONFLICT DO NOTHING;
INSERT INTO modelos_vehiculo (nombre, marca_id, activo) VALUES ('OPTRA', (SELECT id FROM marcas_vehiculo WHERE nombre='CHEVROLET'), true) ON CONFLICT DO NOTHING;
INSERT INTO modelos_vehiculo (nombre, marca_id, activo) VALUES ('SPARK', (SELECT id FROM marcas_vehiculo WHERE nombre='CHEVROLET'), true) ON CONFLICT DO NOTHING;
INSERT INTO modelos_vehiculo (nombre, marca_id, activo) VALUES ('SAIL', (SELECT id FROM marcas_vehiculo WHERE nombre='CHEVROLET'), true) ON CONFLICT DO NOTHING;
INSERT INTO modelos_vehiculo (nombre, marca_id, activo) VALUES ('ONIX', (SELECT id FROM marcas_vehiculo WHERE nombre='CHEVROLET'), true) ON CONFLICT DO NOTHING;
INSERT INTO modelos_vehiculo (nombre, marca_id, activo) VALUES ('TRACKER', (SELECT id FROM marcas_vehiculo WHERE nombre='CHEVROLET'), true) ON CONFLICT DO NOTHING;
INSERT INTO modelos_vehiculo (nombre, marca_id, activo) VALUES ('CRUZE', (SELECT id FROM marcas_vehiculo WHERE nombre='CHEVROLET'), true) ON CONFLICT DO NOTHING;
INSERT INTO modelos_vehiculo (nombre, marca_id, activo) VALUES ('CAPTIVA', (SELECT id FROM marcas_vehiculo WHERE nombre='CHEVROLET'), true) ON CONFLICT DO NOTHING;
INSERT INTO modelos_vehiculo (nombre, marca_id, activo) VALUES ('MONTANA', (SELECT id FROM marcas_vehiculo WHERE nombre='CHEVROLET'), true) ON CONFLICT DO NOTHING;

-- TOYOTA
INSERT INTO modelos_vehiculo (nombre, marca_id, activo) VALUES ('COROLLA', (SELECT id FROM marcas_vehiculo WHERE nombre='TOYOTA'), true) ON CONFLICT DO NOTHING;
INSERT INTO modelos_vehiculo (nombre, marca_id, activo) VALUES ('CAMRY', (SELECT id FROM marcas_vehiculo WHERE nombre='TOYOTA'), true) ON CONFLICT DO NOTHING;
INSERT INTO modelos_vehiculo (nombre, marca_id, activo) VALUES ('LAND CRUISER', (SELECT id FROM marcas_vehiculo WHERE nombre='TOYOTA'), true) ON CONFLICT DO NOTHING;
INSERT INTO modelos_vehiculo (nombre, marca_id, activo) VALUES ('HILUX', (SELECT id FROM marcas_vehiculo WHERE nombre='TOYOTA'), true) ON CONFLICT DO NOTHING;
INSERT INTO modelos_vehiculo (nombre, marca_id, activo) VALUES ('YARIS', (SELECT id FROM marcas_vehiculo WHERE nombre='TOYOTA'), true) ON CONFLICT DO NOTHING;
INSERT INTO modelos_vehiculo (nombre, marca_id, activo) VALUES ('PRADO', (SELECT id FROM marcas_vehiculo WHERE nombre='TOYOTA'), true) ON CONFLICT DO NOTHING;
INSERT INTO modelos_vehiculo (nombre, marca_id, activo) VALUES ('FORTUNER', (SELECT id FROM marcas_vehiculo WHERE nombre='TOYOTA'), true) ON CONFLICT DO NOTHING;
INSERT INTO modelos_vehiculo (nombre, marca_id, activo) VALUES ('RAV4', (SELECT id FROM marcas_vehiculo WHERE nombre='TOYOTA'), true) ON CONFLICT DO NOTHING;
INSERT INTO modelos_vehiculo (nombre, marca_id, activo) VALUES ('COROLLA CROSS', (SELECT id FROM marcas_vehiculo WHERE nombre='TOYOTA'), true) ON CONFLICT DO NOTHING;
INSERT INTO modelos_vehiculo (nombre, marca_id, activo) VALUES ('RAIZE', (SELECT id FROM marcas_vehiculo WHERE nombre='TOYOTA'), true) ON CONFLICT DO NOTHING;

-- MAZDA
INSERT INTO modelos_vehiculo (nombre, marca_id, activo) VALUES ('323', (SELECT id FROM marcas_vehiculo WHERE nombre='MAZDA'), true) ON CONFLICT DO NOTHING;
INSERT INTO modelos_vehiculo (nombre, marca_id, activo) VALUES ('626', (SELECT id FROM marcas_vehiculo WHERE nombre='MAZDA'), true) ON CONFLICT DO NOTHING;
INSERT INTO modelos_vehiculo (nombre, marca_id, activo) VALUES ('MAZDA 3', (SELECT id FROM marcas_vehiculo WHERE nombre='MAZDA'), true) ON CONFLICT DO NOTHING;
INSERT INTO modelos_vehiculo (nombre, marca_id, activo) VALUES ('MAZDA 6', (SELECT id FROM marcas_vehiculo WHERE nombre='MAZDA'), true) ON CONFLICT DO NOTHING;
INSERT INTO modelos_vehiculo (nombre, marca_id, activo) VALUES ('CX-3', (SELECT id FROM marcas_vehiculo WHERE nombre='MAZDA'), true) ON CONFLICT DO NOTHING;
INSERT INTO modelos_vehiculo (nombre, marca_id, activo) VALUES ('CX-5', (SELECT id FROM marcas_vehiculo WHERE nombre='MAZDA'), true) ON CONFLICT DO NOTHING;
INSERT INTO modelos_vehiculo (nombre, marca_id, activo) VALUES ('CX-30', (SELECT id FROM marcas_vehiculo WHERE nombre='MAZDA'), true) ON CONFLICT DO NOTHING;
INSERT INTO modelos_vehiculo (nombre, marca_id, activo) VALUES ('CX-50', (SELECT id FROM marcas_vehiculo WHERE nombre='MAZDA'), true) ON CONFLICT DO NOTHING;

-- NISSAN
INSERT INTO modelos_vehiculo (nombre, marca_id, activo) VALUES ('SENTRA', (SELECT id FROM marcas_vehiculo WHERE nombre='NISSAN'), true) ON CONFLICT DO NOTHING;
INSERT INTO modelos_vehiculo (nombre, marca_id, activo) VALUES ('PRIMERA', (SELECT id FROM marcas_vehiculo WHERE nombre='NISSAN'), true) ON CONFLICT DO NOTHING;
INSERT INTO modelos_vehiculo (nombre, marca_id, activo) VALUES ('PATROL', (SELECT id FROM marcas_vehiculo WHERE nombre='NISSAN'), true) ON CONFLICT DO NOTHING;
INSERT INTO modelos_vehiculo (nombre, marca_id, activo) VALUES ('X-TRAIL', (SELECT id FROM marcas_vehiculo WHERE nombre='NISSAN'), true) ON CONFLICT DO NOTHING;
INSERT INTO modelos_vehiculo (nombre, marca_id, activo) VALUES ('FRONTIER', (SELECT id FROM marcas_vehiculo WHERE nombre='NISSAN'), true) ON CONFLICT DO NOTHING;
INSERT INTO modelos_vehiculo (nombre, marca_id, activo) VALUES ('ALTIMA', (SELECT id FROM marcas_vehiculo WHERE nombre='NISSAN'), true) ON CONFLICT DO NOTHING;
INSERT INTO modelos_vehiculo (nombre, marca_id, activo) VALUES ('VERSA', (SELECT id FROM marcas_vehiculo WHERE nombre='NISSAN'), true) ON CONFLICT DO NOTHING;
INSERT INTO modelos_vehiculo (nombre, marca_id, activo) VALUES ('KICKS', (SELECT id FROM marcas_vehiculo WHERE nombre='NISSAN'), true) ON CONFLICT DO NOTHING;
INSERT INTO modelos_vehiculo (nombre, marca_id, activo) VALUES ('QASHQAI', (SELECT id FROM marcas_vehiculo WHERE nombre='NISSAN'), true) ON CONFLICT DO NOTHING;

-- KIA
INSERT INTO modelos_vehiculo (nombre, marca_id, activo) VALUES ('PICANTO', (SELECT id FROM marcas_vehiculo WHERE nombre='KIA'), true) ON CONFLICT DO NOTHING;
INSERT INTO modelos_vehiculo (nombre, marca_id, activo) VALUES ('RIO', (SELECT id FROM marcas_vehiculo WHERE nombre='KIA'), true) ON CONFLICT DO NOTHING;
INSERT INTO modelos_vehiculo (nombre, marca_id, activo) VALUES ('CERATO', (SELECT id FROM marcas_vehiculo WHERE nombre='KIA'), true) ON CONFLICT DO NOTHING;
INSERT INTO modelos_vehiculo (nombre, marca_id, activo) VALUES ('SPORTAGE', (SELECT id FROM marcas_vehiculo WHERE nombre='KIA'), true) ON CONFLICT DO NOTHING;
INSERT INTO modelos_vehiculo (nombre, marca_id, activo) VALUES ('SORENTO', (SELECT id FROM marcas_vehiculo WHERE nombre='KIA'), true) ON CONFLICT DO NOTHING;
INSERT INTO modelos_vehiculo (nombre, marca_id, activo) VALUES ('K3', (SELECT id FROM marcas_vehiculo WHERE nombre='KIA'), true) ON CONFLICT DO NOTHING;
INSERT INTO modelos_vehiculo (nombre, marca_id, activo) VALUES ('SELTOS', (SELECT id FROM marcas_vehiculo WHERE nombre='KIA'), true) ON CONFLICT DO NOTHING;

-- HYUNDAI
INSERT INTO modelos_vehiculo (nombre, marca_id, activo) VALUES ('ACCENT', (SELECT id FROM marcas_vehiculo WHERE nombre='HYUNDAI'), true) ON CONFLICT DO NOTHING;
INSERT INTO modelos_vehiculo (nombre, marca_id, activo) VALUES ('ELANTRA', (SELECT id FROM marcas_vehiculo WHERE nombre='HYUNDAI'), true) ON CONFLICT DO NOTHING;
INSERT INTO modelos_vehiculo (nombre, marca_id, activo) VALUES ('TUCSON', (SELECT id FROM marcas_vehiculo WHERE nombre='HYUNDAI'), true) ON CONFLICT DO NOTHING;
INSERT INTO modelos_vehiculo (nombre, marca_id, activo) VALUES ('SANTA FE', (SELECT id FROM marcas_vehiculo WHERE nombre='HYUNDAI'), true) ON CONFLICT DO NOTHING;
INSERT INTO modelos_vehiculo (nombre, marca_id, activo) VALUES ('CRETA', (SELECT id FROM marcas_vehiculo WHERE nombre='HYUNDAI'), true) ON CONFLICT DO NOTHING;
INSERT INTO modelos_vehiculo (nombre, marca_id, activo) VALUES ('KONA', (SELECT id FROM marcas_vehiculo WHERE nombre='HYUNDAI'), true) ON CONFLICT DO NOTHING;

-- VOLKSWAGEN
INSERT INTO modelos_vehiculo (nombre, marca_id, activo) VALUES ('GOLF', (SELECT id FROM marcas_vehiculo WHERE nombre='VOLKSWAGEN'), true) ON CONFLICT DO NOTHING;
INSERT INTO modelos_vehiculo (nombre, marca_id, activo) VALUES ('JETTA', (SELECT id FROM marcas_vehiculo WHERE nombre='VOLKSWAGEN'), true) ON CONFLICT DO NOTHING;
INSERT INTO modelos_vehiculo (nombre, marca_id, activo) VALUES ('PASSAT', (SELECT id FROM marcas_vehiculo WHERE nombre='VOLKSWAGEN'), true) ON CONFLICT DO NOTHING;
INSERT INTO modelos_vehiculo (nombre, marca_id, activo) VALUES ('GOL', (SELECT id FROM marcas_vehiculo WHERE nombre='VOLKSWAGEN'), true) ON CONFLICT DO NOTHING;
INSERT INTO modelos_vehiculo (nombre, marca_id, activo) VALUES ('POLO', (SELECT id FROM marcas_vehiculo WHERE nombre='VOLKSWAGEN'), true) ON CONFLICT DO NOTHING;
INSERT INTO modelos_vehiculo (nombre, marca_id, activo) VALUES ('AMAROK', (SELECT id FROM marcas_vehiculo WHERE nombre='VOLKSWAGEN'), true) ON CONFLICT DO NOTHING;
INSERT INTO modelos_vehiculo (nombre, marca_id, activo) VALUES ('TIGUAN', (SELECT id FROM marcas_vehiculo WHERE nombre='VOLKSWAGEN'), true) ON CONFLICT DO NOTHING;
INSERT INTO modelos_vehiculo (nombre, marca_id, activo) VALUES ('TAOS', (SELECT id FROM marcas_vehiculo WHERE nombre='VOLKSWAGEN'), true) ON CONFLICT DO NOTHING;

-- FORD
INSERT INTO modelos_vehiculo (nombre, marca_id, activo) VALUES ('FIESTA', (SELECT id FROM marcas_vehiculo WHERE nombre='FORD'), true) ON CONFLICT DO NOTHING;
INSERT INTO modelos_vehiculo (nombre, marca_id, activo) VALUES ('ESCORT', (SELECT id FROM marcas_vehiculo WHERE nombre='FORD'), true) ON CONFLICT DO NOTHING;
INSERT INTO modelos_vehiculo (nombre, marca_id, activo) VALUES ('EXPLORER', (SELECT id FROM marcas_vehiculo WHERE nombre='FORD'), true) ON CONFLICT DO NOTHING;
INSERT INTO modelos_vehiculo (nombre, marca_id, activo) VALUES ('FOCUS', (SELECT id FROM marcas_vehiculo WHERE nombre='FORD'), true) ON CONFLICT DO NOTHING;
INSERT INTO modelos_vehiculo (nombre, marca_id, activo) VALUES ('RANGER', (SELECT id FROM marcas_vehiculo WHERE nombre='FORD'), true) ON CONFLICT DO NOTHING;
INSERT INTO modelos_vehiculo (nombre, marca_id, activo) VALUES ('ESCAPE', (SELECT id FROM marcas_vehiculo WHERE nombre='FORD'), true) ON CONFLICT DO NOTHING;
INSERT INTO modelos_vehiculo (nombre, marca_id, activo) VALUES ('ECOSPORT', (SELECT id FROM marcas_vehiculo WHERE nombre='FORD'), true) ON CONFLICT DO NOTHING;
INSERT INTO modelos_vehiculo (nombre, marca_id, activo) VALUES ('MAVERICK', (SELECT id FROM marcas_vehiculo WHERE nombre='FORD'), true) ON CONFLICT DO NOTHING;
INSERT INTO modelos_vehiculo (nombre, marca_id, activo) VALUES ('BRONCO', (SELECT id FROM marcas_vehiculo WHERE nombre='FORD'), true) ON CONFLICT DO NOTHING;

-- BYD
INSERT INTO modelos_vehiculo (nombre, marca_id, activo) VALUES ('F3', (SELECT id FROM marcas_vehiculo WHERE nombre='BYD'), true) ON CONFLICT DO NOTHING;
INSERT INTO modelos_vehiculo (nombre, marca_id, activo) VALUES ('DOLPHIN', (SELECT id FROM marcas_vehiculo WHERE nombre='BYD'), true) ON CONFLICT DO NOTHING;
INSERT INTO modelos_vehiculo (nombre, marca_id, activo) VALUES ('YUAN', (SELECT id FROM marcas_vehiculo WHERE nombre='BYD'), true) ON CONFLICT DO NOTHING;
INSERT INTO modelos_vehiculo (nombre, marca_id, activo) VALUES ('TANG', (SELECT id FROM marcas_vehiculo WHERE nombre='BYD'), true) ON CONFLICT DO NOTHING;
INSERT INTO modelos_vehiculo (nombre, marca_id, activo) VALUES ('HAN', (SELECT id FROM marcas_vehiculo WHERE nombre='BYD'), true) ON CONFLICT DO NOTHING;

-- CHERY
INSERT INTO modelos_vehiculo (nombre, marca_id, activo) VALUES ('QQ', (SELECT id FROM marcas_vehiculo WHERE nombre='CHERY'), true) ON CONFLICT DO NOTHING;
INSERT INTO modelos_vehiculo (nombre, marca_id, activo) VALUES ('TIGGO', (SELECT id FROM marcas_vehiculo WHERE nombre='CHERY'), true) ON CONFLICT DO NOTHING;
INSERT INTO modelos_vehiculo (nombre, marca_id, activo) VALUES ('TIGGO 2', (SELECT id FROM marcas_vehiculo WHERE nombre='CHERY'), true) ON CONFLICT DO NOTHING;
INSERT INTO modelos_vehiculo (nombre, marca_id, activo) VALUES ('TIGGO 4 PRO', (SELECT id FROM marcas_vehiculo WHERE nombre='CHERY'), true) ON CONFLICT DO NOTHING;
INSERT INTO modelos_vehiculo (nombre, marca_id, activo) VALUES ('TIGGO 8 PRO', (SELECT id FROM marcas_vehiculo WHERE nombre='CHERY'), true) ON CONFLICT DO NOTHING;

-- BMW
INSERT INTO modelos_vehiculo (nombre, marca_id, activo) VALUES ('SERIE 1', (SELECT id FROM marcas_vehiculo WHERE nombre='BMW'), true) ON CONFLICT DO NOTHING;
INSERT INTO modelos_vehiculo (nombre, marca_id, activo) VALUES ('SERIE 3', (SELECT id FROM marcas_vehiculo WHERE nombre='BMW'), true) ON CONFLICT DO NOTHING;
INSERT INTO modelos_vehiculo (nombre, marca_id, activo) VALUES ('SERIE 5', (SELECT id FROM marcas_vehiculo WHERE nombre='BMW'), true) ON CONFLICT DO NOTHING;
INSERT INTO modelos_vehiculo (nombre, marca_id, activo) VALUES ('X1', (SELECT id FROM marcas_vehiculo WHERE nombre='BMW'), true) ON CONFLICT DO NOTHING;
INSERT INTO modelos_vehiculo (nombre, marca_id, activo) VALUES ('X3', (SELECT id FROM marcas_vehiculo WHERE nombre='BMW'), true) ON CONFLICT DO NOTHING;
INSERT INTO modelos_vehiculo (nombre, marca_id, activo) VALUES ('X5', (SELECT id FROM marcas_vehiculo WHERE nombre='BMW'), true) ON CONFLICT DO NOTHING;
INSERT INTO modelos_vehiculo (nombre, marca_id, activo) VALUES ('IX', (SELECT id FROM marcas_vehiculo WHERE nombre='BMW'), true) ON CONFLICT DO NOTHING;

-- MERCEDES-BENZ
INSERT INTO modelos_vehiculo (nombre, marca_id, activo) VALUES ('CLASE A', (SELECT id FROM marcas_vehiculo WHERE nombre='MERCEDES'), true) ON CONFLICT DO NOTHING;
INSERT INTO modelos_vehiculo (nombre, marca_id, activo) VALUES ('CLASE C', (SELECT id FROM marcas_vehiculo WHERE nombre='MERCEDES'), true) ON CONFLICT DO NOTHING;
INSERT INTO modelos_vehiculo (nombre, marca_id, activo) VALUES ('CLASE E', (SELECT id FROM marcas_vehiculo WHERE nombre='MERCEDES'), true) ON CONFLICT DO NOTHING;
INSERT INTO modelos_vehiculo (nombre, marca_id, activo) VALUES ('CLASE S', (SELECT id FROM marcas_vehiculo WHERE nombre='MERCEDES'), true) ON CONFLICT DO NOTHING;
INSERT INTO modelos_vehiculo (nombre, marca_id, activo) VALUES ('GLA', (SELECT id FROM marcas_vehiculo WHERE nombre='MERCEDES'), true) ON CONFLICT DO NOTHING;
INSERT INTO modelos_vehiculo (nombre, marca_id, activo) VALUES ('GLC', (SELECT id FROM marcas_vehiculo WHERE nombre='MERCEDES'), true) ON CONFLICT DO NOTHING;
INSERT INTO modelos_vehiculo (nombre, marca_id, activo) VALUES ('GLE', (SELECT id FROM marcas_vehiculo WHERE nombre='MERCEDES'), true) ON CONFLICT DO NOTHING;

-- COLORES DE LOS VEHICULOS;

s




