-- --------------------------------------------------------
-- Host:                         127.0.0.1
-- Versión del servidor:         10.4.32-MariaDB - mariadb.org binary distribution
-- SO del servidor:              Win64
-- HeidiSQL Versión:             12.11.0.7065
-- --------------------------------------------------------

/*!40101 SET @OLD_CHARACTER_SET_CLIENT=@@CHARACTER_SET_CLIENT */;
/*!40101 SET NAMES utf8 */;
/*!50503 SET NAMES utf8mb4 */;
/*!40103 SET @OLD_TIME_ZONE=@@TIME_ZONE */;
/*!40103 SET TIME_ZONE='+00:00' */;
/*!40014 SET @OLD_FOREIGN_KEY_CHECKS=@@FOREIGN_KEY_CHECKS, FOREIGN_KEY_CHECKS=0 */;
/*!40101 SET @OLD_SQL_MODE=@@SQL_MODE, SQL_MODE='NO_AUTO_VALUE_ON_ZERO' */;
/*!40111 SET @OLD_SQL_NOTES=@@SQL_NOTES, SQL_NOTES=0 */;


-- Volcando estructura de base de datos para empresa_db
CREATE DATABASE IF NOT EXISTS `empresa_db` /*!40100 DEFAULT CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci */;
USE `empresa_db`;

-- Volcando estructura para tabla empresa_db.logs
CREATE TABLE IF NOT EXISTS `logs` (
  `id` bigint(20) NOT NULL AUTO_INCREMENT,
  `descripcion` varchar(50) DEFAULT NULL,
  `usuario_id` bigint(20) DEFAULT NULL,
  `fecha` varchar(255) DEFAULT NULL,
  PRIMARY KEY (`id`),
  KEY `FkusuariosLogs` (`usuario_id`),
  CONSTRAINT `FkusuariosLogs` FOREIGN KEY (`usuario_id`) REFERENCES `usuarios` (`id`)
) ENGINE=InnoDB AUTO_INCREMENT=17 DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_general_ci;

-- Volcando datos para la tabla empresa_db.logs: ~13 rows (aproximadamente)
REPLACE INTO `logs` (`id`, `descripcion`, `usuario_id`, `fecha`) VALUES
	(1, 'El usuario con Id: 4 eliminó al usuario con Id 5', 4, '2025-09-23T16:52:30.434370900'),
	(2, 'El usuario con Id: 8 eliminó al usuario con Id 7', 8, '2025-09-24T23:51:02.893168300'),
	(3, 'El administrado con id 8 activo usuario con id 6', 8, '2025-09-25T01:12:04.133492600'),
	(4, 'El administrado con id 8 activo usuario con id 6', 8, '2025-09-25T01:13:03.286010200'),
	(5, 'El administrado con id 4 activo usuario con id 6', 4, '2025-09-25T01:15:42.910031700'),
	(6, 'El administrado con id 4 inactivo usuario con id 6', 4, '2025-09-25T01:15:54.679156700'),
	(7, 'El administrado con id 9 activo usuario con id 6', 9, '2025-09-25T09:27:46.176147600'),
	(8, 'El usuario con Id 9 eliminó al usuario con Id 6', 9, '2025-09-25T09:27:59.874545300'),
	(11, 'El usuario con Id 12 eliminó al usuario con Id 13', 12, '2025-09-25T09:47:17.634644'),
	(12, 'El usuario con Id 9 eliminó al usuario con Id 15', 9, '2025-09-25T09:58:13.978447'),
	(13, 'El usuario con Id 9 eliminó al usuario con Id 8', 9, '2025-10-16T19:23:51.153684'),
	(14, 'El usuario con Id 9 eliminó al usuario con Id 12', 9, '2025-10-16T19:28:48.885847800'),
	(15, 'El usuario con Id 9 eliminó al usuario con Id 14', 9, '2025-10-16T19:29:19.131183400'),
	(16, 'El usuario con Id 9 eliminó al usuario con Id 8', 9, '2025-10-16T19:39:23.896065100');

-- Volcando estructura para tabla empresa_db.preguntas
CREATE TABLE IF NOT EXISTS `preguntas` (
  `id` bigint(20) NOT NULL AUTO_INCREMENT,
  `Enunciado` varchar(255) DEFAULT NULL,
  `tipo_pregunta_id` bigint(20) DEFAULT NULL,
  PRIMARY KEY (`id`)
) ENGINE=InnoDB AUTO_INCREMENT=16 DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_general_ci;

-- Volcando datos para la tabla empresa_db.preguntas: ~15 rows (aproximadamente)
REPLACE INTO `preguntas` (`id`, `Enunciado`, `tipo_pregunta_id`) VALUES
	(1, '¿Qué es una variable en programación?', 1),
	(2, '¿Qué es una constante?', 1),
	(3, '¿Qué es una función en programación?', 1),
	(4, '¿Cuál es la principal ventaja de usar funciones?', 1),
	(5, '¿Qué es un parámetro en una función?', 1),
	(6, '¿Qué estructura se usa para repetir instrucciones?', 1),
	(7, '¿Qué hace la estructura condicional IF?', 1),
	(8, '¿Qué es el retorno (return) de una función?', 1),
	(9, '¿Qué significa la palabra clave “void” en una función?', 1),
	(10, '¿Cuál de los siguientes no es un tipo de dato común?', 1),
	(11, 'Un algoritmo siempre debe tener un inicio y un fin definidos.', 2),
	(12, 'Una variable puede cambiar su valor durante la ejecución del programa.', 2),
	(13, 'Las constantes pueden modificarse después de ser declaradas', 2),
	(14, 'Un parámetro es un valor que se devuelve al final de la función', 2),
	(15, 'El retorno de una función siempre es obligatorio.', 2);

-- Volcando estructura para tabla empresa_db.pruebas
CREATE TABLE IF NOT EXISTS `pruebas` (
  `id` bigint(20) NOT NULL AUTO_INCREMENT,
  `fecha_creacion` varchar(255) DEFAULT NULL,
  `Puntaje` bigint(20) DEFAULT NULL,
  `usuario_id` bigint(20) DEFAULT NULL,
  PRIMARY KEY (`id`)
) ENGINE=InnoDB AUTO_INCREMENT=5 DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_general_ci;

-- Volcando datos para la tabla empresa_db.pruebas: ~2 rows (aproximadamente)
REPLACE INTO `pruebas` (`id`, `fecha_creacion`, `Puntaje`, `usuario_id`) VALUES
	(1, '2025-10-23T22:55:13.567978600', 5, 9),
	(2, '2025-10-23T22:56:58.582894700', 7, 9),
	(3, '2025-10-24T14:40:10.261121', 1, 9),
	(4, '2025-10-24T14:59:47.043536700', 9, 14);

-- Volcando estructura para tabla empresa_db.respuestas
CREATE TABLE IF NOT EXISTS `respuestas` (
  `id` bigint(20) NOT NULL AUTO_INCREMENT,
  `Correcta` bit(1) DEFAULT NULL,
  `Enunciado` varchar(255) DEFAULT NULL,
  `pregunta_id` bigint(20) DEFAULT NULL,
  PRIMARY KEY (`id`)
) ENGINE=InnoDB AUTO_INCREMENT=51 DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_general_ci;

-- Volcando datos para la tabla empresa_db.respuestas: ~44 rows (aproximadamente)
REPLACE INTO `respuestas` (`id`, `Correcta`, `Enunciado`, `pregunta_id`) VALUES
	(1, b'0', 'Un valor que nunca cambia', 1),
	(2, b'1', 'Un espacio en memoria para almacenar datos', 1),
	(3, b'0', 'Un tipo de ciclo repetitivo', 1),
	(4, b'0', 'Una función predefinida', 1),
	(5, b'1', 'Un valor que no cambia durante la ejecución del programa', 2),
	(6, b'0', 'Un valor que puede modificarse libremente', 2),
	(7, b'0', 'Un ciclo infinito', 2),
	(8, b'0', 'Un tipo de función', 2),
	(9, b'0', 'Una estructura que repite código', 3),
	(10, b'0', 'Una secuencia ordenada de pasos', 3),
	(11, b'1', 'Un bloque de código que realiza una tarea específica', 3),
	(12, b'0', 'Una variable global', 3),
	(13, b'0', 'Aumentar el tamaño del código', 4),
	(14, b'0', 'Evitar la reutilización de código', 4),
	(15, b'1', 'Dividir el código en partes más organizadas y reutilizables', 4),
	(16, b'0', 'Reducir la memoria disponible', 4),
	(17, b'0', 'Una instrucción condicional', 5),
	(18, b'0', 'Una variable local dentro del ciclo', 5),
	(19, b'1', 'Un valor que se pasa a la función para ser usado en su ejecución', 5),
	(20, b'0', 'Una constante global', 5),
	(21, b'0', 'Condicional', 6),
	(22, b'0', 'Función', 6),
	(23, b'1', 'Ciclo', 6),
	(24, b'0', 'Constante', 6),
	(25, b'0', 'Repite un bloque de código', 7),
	(26, b'1', 'Permite decidir qué acción ejecutar según una condición', 7),
	(27, b'0', 'Declara una variable', 7),
	(28, b'0', 'Define una constante', 7),
	(29, b'0', 'El nombre de la función', 8),
	(30, b'1', 'El valor que la función entrega al finalizar', 8),
	(31, b'0', 'Una instrucción condicional', 8),
	(32, b'0', 'El parámetro de entrada', 8),
	(33, b'0', 'Que la función retorna un valor entero', 9),
	(34, b'1', 'Que la función no retorna ningún valor', 9),
	(35, b'0', 'Que la función tiene parámetros', 9),
	(36, b'0', 'Que la función es global', 9),
	(37, b'0', 'Entero', 10),
	(38, b'0', 'Decimal', 10),
	(39, b'0', 'Booleano', 10),
	(40, b'1', 'Repetir', 10),
	(41, b'1', 'Verdadero', 11),
	(42, b'0', 'Falso', 11),
	(43, b'1', 'Verdadero', 12),
	(44, b'0', 'Falso', 12),
	(45, b'0', 'Verdadero', 13),
	(46, b'1', 'Falso', 13),
	(47, b'0', 'Verdadero', 14),
	(48, b'1', 'Falso', 14),
	(49, b'0', 'Verdadero', 15),
	(50, b'1', 'Falso', 15);

-- Volcando estructura para tabla empresa_db.roles
CREATE TABLE IF NOT EXISTS `roles` (
  `id` bigint(20) NOT NULL AUTO_INCREMENT,
  `nombre` varchar(20) DEFAULT NULL,
  `usuario_id` bigint(20) DEFAULT NULL,
  PRIMARY KEY (`id`),
  UNIQUE KEY `UK3mn3mw3d0cll7s45kfxtokq1x` (`usuario_id`,`nombre`),
  CONSTRAINT `FK2xjxpywohsns7mai6w193l8vn` FOREIGN KEY (`usuario_id`) REFERENCES `usuarios` (`id`)
) ENGINE=InnoDB AUTO_INCREMENT=13 DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_general_ci;

-- Volcando datos para la tabla empresa_db.roles: ~5 rows (aproximadamente)
REPLACE INTO `roles` (`id`, `nombre`, `usuario_id`) VALUES
	(1, 'USER', 4),
	(5, 'USER', 8),
	(6, 'ADMIN', 9),
	(9, 'USER', 12),
	(11, 'USER', 14);

-- Volcando estructura para tabla empresa_db.tipos_preguntas
CREATE TABLE IF NOT EXISTS `tipos_preguntas` (
  `Id` bigint(20) NOT NULL AUTO_INCREMENT,
  `Descripcion` varchar(255) DEFAULT NULL,
  `nombre` varchar(255) DEFAULT NULL,
  PRIMARY KEY (`Id`)
) ENGINE=InnoDB AUTO_INCREMENT=4 DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_general_ci;

-- Volcando datos para la tabla empresa_db.tipos_preguntas: ~3 rows (aproximadamente)
REPLACE INTO `tipos_preguntas` (`Id`, `Descripcion`, `nombre`) VALUES
	(1, NULL, 'Selección múltiple con unica respuesta'),
	(2, NULL, 'Verdadero/Falso'),
	(3, NULL, 'Selección múltiple con varias respuestas');

-- Volcando estructura para tabla empresa_db.usuarios
CREATE TABLE IF NOT EXISTS `usuarios` (
  `id` bigint(20) NOT NULL AUTO_INCREMENT,
  `activo` bit(1) NOT NULL,
  `clave` varchar(60) DEFAULT NULL,
  `nombre` varchar(20) DEFAULT NULL,
  PRIMARY KEY (`id`),
  UNIQUE KEY `UKio49vjba68pmbgpy9vtw8vm81` (`nombre`)
) ENGINE=InnoDB AUTO_INCREMENT=16 DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_general_ci;

-- Volcando datos para la tabla empresa_db.usuarios: ~5 rows (aproximadamente)
REPLACE INTO `usuarios` (`id`, `activo`, `clave`, `nombre`) VALUES
	(4, b'0', '$2a$12$Y4qRg.AcZsjqWv5pioTDte3/eYQ.IBaF06G/5mH3Nz.rPxl/dGel.', 'admin@gmail.com'),
	(8, b'0', '$2a$12$SdDCg2aFPewGz5mGpFO6C.S9tdQY2E8urg5mqTZGqPd616InW2QDS', 'admin2@gmail.com'),
	(9, b'1', '$2a$12$.KqBD9RD7i7xO70wlfycfuy5Aff3lLSRPrU4vid8.zo.F7p4C77WO', 'adminSuper@gmail.com'),
	(12, b'0', '$2a$12$HHqgqUzoPDk9/Z09uG9Et.C2gAvviHv5ZV7Oy2ruaLrnHlViYMYCO', 'user2@gmail.com'),
	(14, b'0', '$2a$12$ZyBd8LlJ40HZ8Wv1p1AXVehluoIcO.K7dJmlUOa14cB/fmq.Fxsiq', 'user1@gmail.com');

/*!40103 SET TIME_ZONE=IFNULL(@OLD_TIME_ZONE, 'system') */;
/*!40101 SET SQL_MODE=IFNULL(@OLD_SQL_MODE, '') */;
/*!40014 SET FOREIGN_KEY_CHECKS=IFNULL(@OLD_FOREIGN_KEY_CHECKS, 1) */;
/*!40101 SET CHARACTER_SET_CLIENT=@OLD_CHARACTER_SET_CLIENT */;
/*!40111 SET SQL_NOTES=IFNULL(@OLD_SQL_NOTES, 1) */;
