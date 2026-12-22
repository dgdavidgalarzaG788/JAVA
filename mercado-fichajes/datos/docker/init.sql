CREATE DATABASE IF NOT EXISTS mercado_fichajes;
USE mercado_fichajes;

CREATE TABLE IF NOT EXISTS jugadores (
    id INT AUTO_INCREMENT PRIMARY KEY,
    dorsal INT NOT NULL,
    nombre VARCHAR(100) NOT NULL,
    posicion VARCHAR(50) NOT NULL,
    club_actual VARCHAR(100) NOT NULL,
    valor_mercado DOUBLE NOT NULL
);

CREATE TABLE IF NOT EXISTS clubes (
    id INT AUTO_INCREMENT PRIMARY KEY,
    nombre VARCHAR(100) NOT NULL,
    pais VARCHAR(60) NOT NULL,
    liga VARCHAR(80) NOT NULL,
    presupuesto_fichajes DOUBLE NOT NULL
);

INSERT INTO jugadores (dorsal, nombre, posicion, club_actual, valor_mercado) VALUES
(10, 'Kylian Mbappe', 'Delantero', 'Real Madrid', 180.0),
(7, 'Vinicius Jr', 'Extremo', 'Real Madrid', 200.0),
(9, 'Erling Haaland', 'Delantero', 'Manchester City', 200.0),
(5, 'Jude Bellingham', 'Mediocampista', 'Real Madrid', 180.0),
(19, 'Lamine Yamal', 'Extremo', 'FC Barcelona', 150.0);

INSERT INTO clubes (nombre, pais, liga, presupuesto_fichajes) VALUES
('Real Madrid', 'Espana', 'LaLiga', 350.0),
('Manchester City', 'Inglaterra', 'Premier League', 280.0),
('FC Barcelona', 'Espana', 'LaLiga', 160.0),
('Arsenal', 'Inglaterra', 'Premier League', 210.0);
