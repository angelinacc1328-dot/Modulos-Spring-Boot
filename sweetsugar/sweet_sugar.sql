-- phpMyAdmin SQL Dump
-- version 5.2.1
-- https://www.phpmyadmin.net/
--
-- Servidor: 127.0.0.1:3307:3307
-- Tiempo de generación: 30-11-2026 a las 22:15:23
-- Versión del servidor: 10.4.32-MariaDB
-- Versión de PHP: 8.1.25

SET SQL_MODE = "NO_AUTO_VALUE_ON_ZERO";
START TRANSACTION;
SET time_zone = "+00:00";


/*!40101 SET @OLD_CHARACTER_SET_CLIENT=@@CHARACTER_SET_CLIENT */;
/*!40101 SET @OLD_CHARACTER_SET_RESULTS=@@CHARACTER_SET_RESULTS */;
/*!40101 SET @OLD_COLLATION_CONNECTION=@@COLLATION_CONNECTION */;
/*!40101 SET NAMES utf8mb4 */;

--
-- Base de datos: `sweet_sugar`
--

-- --------------------------------------------------------

--
-- Estructura de tabla para la tabla `clientes`
--

CREATE TABLE `clientes` (
  `id_cliente` bigint(20) NOT NULL,
  `nombre` varchar(255) NOT NULL,
  `telefono` varchar(255) NOT NULL,
  `direccion` varchar(255) NOT NULL
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci;

--
-- Volcado de datos para la tabla `clientes`
--

INSERT INTO `clientes` (`id_cliente`, `nombre`, `telefono`, `direccion`) VALUES
(1, 'carolina cardenas peña', '311677900', 'cra 9 oeste'),
(2, 'Giselle Cardenas', '333', 'calle quinta'),
(6, 'Mariana', '3223356', 'calle septima'),
(7, 'Valeria', '2345044933', 'calle octava'),
(8, 'Andrea Valle', '313387332', 'carrera novena'),
(9, 'Jose Cordoba', '3213824469', 'carrera quinta'),
(10, 'Juana Gonzales', '3215678880', 'carrera primera'),
(13, 'Ana Maria Perez', '722872', 'carrera segunda'),
(18, 'Juanse', '3118325678', 'calle 10 # 45'),
(19, 'Ares Gonzales', '3204567890', 'Carrera 20 # 15-45'),
(23, 'Karla Mendez Rodriguez', '3213456789', 'calle 10 # 34-86'),
(29, 'juliana peña', '3115670987', 'cra 67 este');

-- --------------------------------------------------------

--
-- Estructura de tabla para la tabla `empleado`
--

CREATE TABLE `empleado` (
  `id_empleado` bigint(20) NOT NULL,
  `nombre` varchar(255) NOT NULL,
  `cargo` varchar(255) NOT NULL,
  `area` varchar(255) NOT NULL
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci;

--
-- Volcado de datos para la tabla `empleado`
--

INSERT INTO `empleado` (`id_empleado`, `nombre`, `cargo`, `area`) VALUES
(1, 'sebastian', 'operador lotes', 'produccion'),
(4, 'Andres Suarez', 'operador de materias', 'produccion'),
(6, 'Maria Andrade Gomez', 'administradora', 'trazabilidad');

-- --------------------------------------------------------

--
-- Estructura de tabla para la tabla `lotes_produccion`
--

CREATE TABLE `lotes_produccion` (
  `id_lote_produccion` bigint(20) NOT NULL,
  `id_materia_prima` bigint(20) DEFAULT NULL,
  `id_empleado` bigint(20) DEFAULT NULL,
  `id_producto` bigint(20) NOT NULL,
  `fecha_inicio` varchar(255) NOT NULL,
  `fecha_fin` varchar(255) NOT NULL,
  `estado` varchar(255) NOT NULL
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci;

--
-- Volcado de datos para la tabla `lotes_produccion`
--

INSERT INTO `lotes_produccion` (`id_lote_produccion`, `id_materia_prima`, `id_empleado`, `id_producto`, `fecha_inicio`, `fecha_fin`, `estado`) VALUES
(6, 4, 1, 1, '2026-08-05', '2026-08-20', 'En proceso'),
(7, 3, 1, 1, '19/08/2026', '24/10/2026', 'en proceso'),
(8, 4, 4, 4, '2026-11-11', '2026-12-15', 'en proceso'),
(9, 3, 6, 1, '2026-11-19', '2026-11-12', 'aprobado'),
(11, 3, 6, 5, '2026-11-08', '2026-12-15', 'aprobado');

-- --------------------------------------------------------

--
-- Estructura de tabla para la tabla `materia_prima`
--

CREATE TABLE `materia_prima` (
  `id_materia_prima` bigint(20) NOT NULL,
  `id_provedor` bigint(20) DEFAULT NULL,
  `nombre` varchar(255) NOT NULL,
  `fecha_recepcion` varchar(255) NOT NULL,
  `estado_aprobacion` varchar(255) NOT NULL
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci;

--
-- Volcado de datos para la tabla `materia_prima`
--

INSERT INTO `materia_prima` (`id_materia_prima`, `id_provedor`, `nombre`, `fecha_recepcion`, `estado_aprobacion`) VALUES
(2, 1, 'azucar', '2026-04-2', 'aprobado'),
(3, NULL, 'colorante', '2026-06-4', 'aprobado'),
(4, 1, 'leche', '2026-04-7', 'aprobado'),
(8, NULL, 'colorante amarillos', '2026-12-22', '2027-01-26'),
(9, 2, 'pasta blanca', '2026-11-26', 'desaprobada'),
(11, 2, 'torta', '2026-11-05', 'aprobada'),
(12, 2, 'azucar morena', '2026-11-26', 'desaprobada'),
(13, 2, 'azucar', '2026-11-18', 'aprobada');

-- --------------------------------------------------------

--
-- Estructura de tabla para la tabla `producto`
--

CREATE TABLE `producto` (
  `id_producto` bigint(20) NOT NULL,
  `nombre` varchar(255) NOT NULL,
  `categoria` varchar(255) NOT NULL,
  `fecha_produccion` varchar(255) NOT NULL,
  `fecha_vencimiento` varchar(255) NOT NULL
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci;

--
-- Volcado de datos para la tabla `producto`
--

INSERT INTO `producto` (`id_producto`, `nombre`, `categoria`, `fecha_produccion`, `fecha_vencimiento`) VALUES
(1, 'gomitas', 'dulce', '2026-06-28', '2026-10-23'),
(2, 'mini chips', 'lacteo', '2026-08-30', '2026-12-27'),
(4, 'fresas rojas', 'Frutas', '2026-11-26', '2027-01-14'),
(5, 'lulo', 'Frutas', '2026-11-30', '2026-12-17');

-- --------------------------------------------------------

--
-- Estructura de tabla para la tabla `provedor`
--

CREATE TABLE `provedor` (
  `id_provedor` bigint(20) NOT NULL,
  `nombre` varchar(255) NOT NULL,
  `contacto` varchar(255) NOT NULL,
  `certificaciones` varchar(255) NOT NULL
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci;

--
-- Volcado de datos para la tabla `provedor`
--

INSERT INTO `provedor` (`id_provedor`, `nombre`, `contacto`, `certificaciones`) VALUES
(1, 'manuel', '313', 'bioseguridad de materias primas'),
(2, 'maria jose', '319', 'control de calidad');

--
-- Índices para tablas volcadas
--

--
-- Indices de la tabla `clientes`
--
ALTER TABLE `clientes`
  ADD PRIMARY KEY (`id_cliente`);

--
-- Indices de la tabla `empleado`
--
ALTER TABLE `empleado`
  ADD PRIMARY KEY (`id_empleado`);

--
-- Indices de la tabla `lotes_produccion`
--
ALTER TABLE `lotes_produccion`
  ADD PRIMARY KEY (`id_lote_produccion`),
  ADD KEY `lotes_produccion_ibfk_1` (`id_materia_prima`),
  ADD KEY `lotes_produccion_ibfk_2` (`id_empleado`),
  ADD KEY `lotes_produccion_ibfk_3` (`id_producto`);

--
-- Indices de la tabla `materia_prima`
--
ALTER TABLE `materia_prima`
  ADD PRIMARY KEY (`id_materia_prima`),
  ADD KEY `materia_prima_ibfk_1` (`id_provedor`);

--
-- Indices de la tabla `producto`
--
ALTER TABLE `producto`
  ADD PRIMARY KEY (`id_producto`);

--
-- Indices de la tabla `provedor`
--
ALTER TABLE `provedor`
  ADD PRIMARY KEY (`id_provedor`);

--
-- AUTO_INCREMENT de las tablas volcadas
--

--
-- AUTO_INCREMENT de la tabla `clientes`
--
ALTER TABLE `clientes`
  MODIFY `id_cliente` bigint(20) NOT NULL AUTO_INCREMENT, AUTO_INCREMENT=31;

--
-- AUTO_INCREMENT de la tabla `empleado`
--
ALTER TABLE `empleado`
  MODIFY `id_empleado` bigint(20) NOT NULL AUTO_INCREMENT, AUTO_INCREMENT=16;

--
-- AUTO_INCREMENT de la tabla `lotes_produccion`
--
ALTER TABLE `lotes_produccion`
  MODIFY `id_lote_produccion` bigint(20) NOT NULL AUTO_INCREMENT, AUTO_INCREMENT=14;

--
-- AUTO_INCREMENT de la tabla `materia_prima`
--
ALTER TABLE `materia_prima`
  MODIFY `id_materia_prima` bigint(20) NOT NULL AUTO_INCREMENT, AUTO_INCREMENT=15;

--
-- AUTO_INCREMENT de la tabla `producto`
--
ALTER TABLE `producto`
  MODIFY `id_producto` bigint(20) NOT NULL AUTO_INCREMENT, AUTO_INCREMENT=10;

--
-- AUTO_INCREMENT de la tabla `provedor`
--
ALTER TABLE `provedor`
  MODIFY `id_provedor` bigint(20) NOT NULL AUTO_INCREMENT, AUTO_INCREMENT=6;

--
-- Restricciones para tablas volcadas
--

--
-- Filtros para la tabla `lotes_produccion`
--
ALTER TABLE `lotes_produccion`
  ADD CONSTRAINT `lotes_produccion_ibfk_1` FOREIGN KEY (`id_materia_prima`) REFERENCES `materia_prima` (`id_materia_prima`),
  ADD CONSTRAINT `lotes_produccion_ibfk_2` FOREIGN KEY (`id_empleado`) REFERENCES `empleado` (`id_empleado`),
  ADD CONSTRAINT `lotes_produccion_ibfk_3` FOREIGN KEY (`id_producto`) REFERENCES `producto` (`id_producto`);

--
-- Filtros para la tabla `materia_prima`
--
ALTER TABLE `materia_prima`
  ADD CONSTRAINT `materia_prima_ibfk_1` FOREIGN KEY (`id_provedor`) REFERENCES `provedor` (`id_provedor`);
COMMIT;

/*!40101 SET CHARACTER_SET_CLIENT=@OLD_CHARACTER_SET_CLIENT */;
/*!40101 SET CHARACTER_SET_RESULTS=@OLD_CHARACTER_SET_RESULTS */;
/*!40101 SET COLLATION_CONNECTION=@OLD_COLLATION_CONNECTION */;
