# 🎲 Board Games Management System

Sistema de gestión de juegos de mesa desarrollado con **Java 17**, **JPA/Hibernate**, y **base de datos H2**. Este proyecto permite importar, almacenar y analizar información sobre juegos de mesa, incluyendo categorías, diseñadores, editoriales y ratings.

## 📋 Descripción

Este proyecto es una aplicación de consola que implementa un sistema completo de gestión de juegos de mesa utilizando el patrón **Repository** y arquitectura en capas. La aplicación es capaz de:

- 📥 **Importar datos** desde archivos CSV
- 💾 **Persistir información** en base de datos H2 usando JPA/Hibernate
- 📊 **Analizar datos** de juegos, categorías y ratings
- 🔍 **Buscar juegos** según criterios específicos (edad, número de jugadores)
- 📈 **Generar reportes** de categorías con menor promedio de rating

## 🛠️ Tecnologías Utilizadas

- **Java 17**: Lenguaje de programación principal
- **Maven**: Gestión de dependencias y construcción del proyecto
- **JPA (Jakarta Persistence API)**: Especificación para mapeo objeto-relacional
- **Hibernate 6.4.1**: Implementación de JPA
- **H2 Database 2.2.224**: Base de datos en memoria
- **Lombok 1.18.30**: Reducción de código boilerplate
- **SLF4J + Logback**: Sistema de logging
- **JUnit 5**: Framework de testing

## 📁 Estructura del Proyecto

```
pre-enunciado/
├── src/
│   ├── main/
│   │   ├── java/
│   │   │   └── ar/edu/utn/isi/boardgames/
│   │   │       ├── entities/          # Entidades JPA
│   │   │       │   ├── BoardGame.java
│   │   │       │   ├── Category.java
│   │   │       │   ├── Designer.java
│   │   │       │   └── Publisher.java
│   │   │       ├── repositories/      # Capa de acceso a datos
│   │   │       │   ├── Repository.java
│   │   │       │   ├── BoardGameRepository.java
│   │   │       │   └── context/
│   │   │       │       └── DbContext.java
│   │   │       ├── services/          # Lógica de negocio
│   │   │       │   ├── BoardGameService.java
│   │   │       │   ├── CategoryService.java
│   │   │       │   └── util/
│   │   │       │       └── NameNormalizer.java
│   │   │       ├── infrastructure/    # Configuración de BD
│   │   │       │   ├── DataSourceProvider.java
│   │   │       │   ├── DbInitializer.java
│   │   │       │   └── LocalEntityManagerProvider.java
│   │   │       ├── Acciones.java      # Operaciones principales
│   │   │       ├── App.java           # Punto de entrada
│   │   │       └── AppContext.java    # Contexto de aplicación
│   │   └── resources/
│   │       ├── data/
│   │       │   └── board_games.csv    # Datos de juegos
│   │       ├── sql/
│   │       │   └── ddl_board_games.sql # Script de creación de BD
│   │       ├── logback.xml            # Configuración de logs
│   │       └── META-INF/
│   │           └── persistence.xml     # Configuración JPA
│   └── test/
│       └── java/
└── pom.xml
```

## 🚀 Instalación y Ejecución

### Prerrequisitos

- Java Development Kit (JDK) 17 o superior
- Maven 3.6 o superior

### Pasos para ejecutar

1. **Clonar el repositorio**

   ```bash
   git clone <url-del-repositorio>
   cd pre-enunciado
   ```

2. **Compilar el proyecto**

   ```bash
   mvn clean compile
   ```

3. **Ejecutar la aplicación**

   ```bash
   mvn exec:java
   ```

   O alternativamente:

   ```bash
   mvn exec:java -Dexec.mainClass="ar.edu.utn.isi.boardgames.App"
   ```

## 💡 Funcionalidades Principales

### 1. Importación de CSV

La aplicación importa automáticamente datos desde archivos CSV con el siguiente formato:

```csv
name;category;year_published;designer;min_age;average_rating;users_rated;min_players;max_players;publisher
```

### 2. Análisis de Categorías

Muestra las 5 categorías con menor promedio de rating, útil para identificar categorías menos populares.

### 3. Búsqueda de Juegos Aptos

Permite buscar juegos según:

- **Número de jugadores**: Filtra juegos que soporten esa cantidad
- **Edad mínima**: Filtra juegos apropiados para la edad especificada

## 📊 Modelo de Datos

### Entidades Principales

- **BoardGame**: Juego de mesa (nombre, año, rating, jugadores, edad)
- **Category**: Categoría del juego (Estrategia, Familiar, etc.)
- **Designer**: Diseñador del juego
- **Publisher**: Editorial que publica el juego

### Relaciones

- Un juego pertenece a **una categoría**
- Un juego tiene **un diseñador** principal
- Un juego tiene **una editorial** principal

## 🎯 Ejemplo de Uso

Al ejecutar la aplicación, verás una salida similar a:

```
================================================================================
🎲 SISTEMA DE GESTIÓN DE JUEGOS DE MESA 🎲
================================================================================
✅ Total de juegos cargados: 150

🏷️  ANÁLISIS DE CATEGORÍAS
────────────────────────────────────────────────────────────────────────────────
[Listado de categorías con menor rating...]

🎯 BÚSQUEDA DE JUEGOS APTOS
────────────────────────────────────────────────────────────────────────────────
[Juegos filtrados según criterios...]
```

## 📝 Configuración

### Base de Datos

La aplicación usa **H2 en memoria**, configurada en [persistence.xml](src/main/resources/META-INF/persistence.xml):

```xml
<property name="jakarta.persistence.jdbc.url"
          value="jdbc:h2:mem:boardgamesPU;DB_CLOSE_DELAY=-1"/>
```

Para persistencia en archivo, cambiar a:

```xml
<property name="jakarta.persistence.jdbc.url"
          value="jdbc:h2:file:./data/boardgames"/>
```

### Logging

Configuración en [logback.xml](src/main/resources/logback.xml). Niveles disponibles:

- `DEBUG`: Información detallada de depuración
- `INFO`: Mensajes informativos
- `WARN`: Advertencias
- `ERROR`: Errores

## 🧪 Testing

Ejecutar tests con:

```bash
mvn test
```

## 📦 Dependencias Maven

- **JPA/Hibernate**: Mapeo objeto-relacional
- **H2 Database**: Base de datos en memoria
- **Lombok**: Reducción de código boilerplate
- **Logback**: Sistema de logging
- **JUnit 5**: Framework de testing

Ver [pom.xml](pom.xml) para detalles completos.

## 🤝 Contribuciones

Las contribuciones son bienvenidas. Por favor:

1. Fork el proyecto
2. Crea una rama para tu feature (`git checkout -b feature/AmazingFeature`)
3. Commit tus cambios (`git commit -m 'Add some AmazingFeature'`)
4. Push a la rama (`git push origin feature/AmazingFeature`)
5. Abre un Pull Request

## 📄 Licencia

Este proyecto es parte de material académico de la **Universidad Tecnológica Nacional - Facultad Regional Rosario**.

## ✍️ Autor

Desarrollado como parte del curso de Backend - UTN FRRo

---

⭐ Si este proyecto te fue útil, no olvides darle una estrella en GitHub
