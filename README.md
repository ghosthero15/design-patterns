# Sistema de Gestión de Biblioteca - Ejercicio de Patrones de Diseño

Este proyecto es una aplicación Java 21 que implementa un sistema de gestión de biblioteca utilizando múltiples patrones de diseño. Desarrollado como ejercicio práctico para demostrar la implementación de patrones de diseño en un contexto real.

## 📋 Características

- **Lenguaje**: Java 21 (OpenJDK)
- **Framework de construcción**: Maven
- **Base de datos**: H2 (en memoria)
- **Arquitectura**: Clean Code y principios SOLID
- **Patrones implementados**: 9 patrones de diseño diferentes

## 🎯 Patrones de Diseño Implementados

### 1. **Singleton** - Conexión a Base de Datos
- **Clase**: `DatabaseConnection`
- **Propósito**: Asegurar una única instancia de conexión a la base de datos H2
- **Implementación**: Thread-safe con double-checked locking
- **📖 Explicación detallada**: [docs/singleton-pattern-explanation.md](docs/singleton-pattern-explanation.md)

### 2. **Factory Method** - Creación de Libros por Tipo
- **Clases**: `LibroFactory`, `FiccionFactory`, `NoFiccionFactory`
- **Propósito**: Crear diferentes tipos de libros (Ficción/No Ficción)
- **Beneficio**: Extensibilidad para nuevos tipos de libros
- **📖 Explicación detallada**: [docs/factory-method-pattern-explanation.md](docs/factory-method-pattern-explanation.md)

### 3. **Abstract Factory** - Creación de Familias de Libros
- **Clases**: `AbstractLibroFactory`, `LibroFisicoFactory`, `LibroDigitalFactory`
- **Propósito**: Crear familias de libros según su formato (Físico/Digital)
- **Beneficio**: Consistencia en la creación de objetos relacionados

### 4. **Builder** - Construcción Compleja de Libros
- **Clase**: `LibroBuilder`
- **Propósito**: Construir objetos Libro de manera flexible y legible
- **Beneficio**: Validaciones paso a paso y construcción clara

### 5. **Strategy** - Estrategias de Búsqueda
- **Clases**: `SearchStrategy`, `SearchByTitle`, `SearchByAuthor`
- **Propósito**: Diferentes algoritmos de búsqueda intercambiables
- **Beneficio**: Fácil adición de nuevas estrategias de búsqueda

### 6. **Observer** - Notificaciones de Eventos
- **Clases**: `Observer`, `PrestamoObserver`
- **Propósito**: Notificar cambios en el estado de los libros
- **Beneficio**: Desacoplamiento entre la lógica de negocio y las notificaciones

### 7. **Decorator** - Funcionalidad de Préstamo
- **Clases**: `ILibro`, `LibroBasico`, `PrestamoDecorator`
- **Propósito**: Añadir funcionalidades como préstamo con fechas
- **Beneficio**: Extensión de funcionalidades sin modificar clases base

### 8. **Chain of Responsibility** - Validación de Datos
- **Clases**: `Validador`, `ValidadorTitulo`, `ValidadorAutor`, `ValidadorTipoFormato`
- **Propósito**: Validar datos de libros en una cadena de validaciones
- **Beneficio**: Separación de responsabilidades en validaciones

### 9. **Adapter** - Integración de Sistema Legacy
- **Clases**: `LegacyLibro`, `LegacyLibroAdapter`
- **Propósito**: Integrar libros de sistemas antiguos con diferentes interfaces
- **Beneficio**: Reutilización de código legacy sin modificaciones

## 📁 Estructura del Proyecto

```
src/main/java/com/library/
├── Main.java                          # Clase principal con demostraciones
├── model/
│   └── Libro.java                     # Modelo de datos del libro
├── database/
│   └── DatabaseConnection.java       # Singleton para conexión DB
├── factory/
│   ├── method/                        # Factory Method pattern
│   │   ├── LibroFactory.java
│   │   ├── FiccionFactory.java
│   │   └── NoFiccionFactory.java
│   └── abstract_factory/              # Abstract Factory pattern
│       ├── AbstractLibroFactory.java
│       ├── LibroFisicoFactory.java
│       └── LibroDigitalFactory.java
├── builder/
│   └── LibroBuilder.java             # Builder pattern
├── strategy/
│   ├── SearchStrategy.java           # Strategy pattern
│   ├── SearchByTitle.java
│   └── SearchByAuthor.java
├── observer/
│   ├── Observer.java                 # Observer pattern
│   └── PrestamoObserver.java
├── decorator/
│   ├── ILibro.java                   # Decorator pattern
│   ├── LibroBasico.java
│   └── PrestamoDecorator.java
├── chain/
│   ├── Validador.java                # Chain of Responsibility
│   ├── ValidationException.java
│   ├── ValidadorTitulo.java
│   ├── ValidadorAutor.java
│   └── ValidadorTipoFormato.java
├── adapter/
│   ├── LegacyLibro.java              # Adapter pattern
│   └── LegacyLibroAdapter.java
├── dao/
│   ├── LibroDAO.java                 # Data Access Layer
│   └── LibroDAOImpl.java
└── service/
    └── BibliotecaService.java        # Servicio principal

docs/
├── singleton-pattern-explanation.md     # Explicación detallada del Singleton
└── factory-method-pattern-explanation.md # Explicación detallada del Factory Method
```

## 🚀 Ejecución

### Prerrequisitos
- Java 21 (OpenJDK recomendado)
- Maven 3.6+
- Git Bash (en Windows)

### Compilación y Ejecución

1. **Clonar el repositorio**:
   ```bash
   git clone <repository-url>
   cd design-patterns-exercise
   ```

2. **Compilar el proyecto**:
   ```bash
   ./mvn-java21.sh clean compile
   ```

3. **Ejecutar la aplicación**:
   ```bash
   ./mvn-java21.sh exec:java
   ```

### Usando VS Code

1. **Compilar**: Usar la tarea "Build Library Management System" (Ctrl+Shift+P → Tasks: Run Task)
2. **Ejecutar**: Usar la tarea "Run Library Management System"
3. **Debug**: Usar la configuración de debug "Launch Library Management System" (F5)

## 📊 Funcionalidades Demostradas

Al ejecutar la aplicación, verás demostraciones de:

1. **Factory Patterns**: Creación de libros usando diferentes factories
2. **Builder Pattern**: Construcción paso a paso de un libro complejo
3. **Strategy Pattern**: Búsquedas por título y por autor
4. **Observer Pattern**: Notificaciones al prestar libros
5. **Decorator Pattern**: Funcionalidad de préstamo con fechas
6. **Adapter Pattern**: Integración de libro del sistema legacy
7. **Chain of Responsibility**: Validaciones en cadena
8. **Estadísticas**: Resumen completo de la biblioteca

## 🛠️ Principios Aplicados

### SOLID Principles
- **S**ingle Responsibility: Cada clase tiene una responsabilidad específica
- **O**pen/Closed: Abierto para extensión, cerrado para modificación
- **L**iskov Substitution: Las subclases pueden sustituir a sus clases base
- **I**nterface Segregation: Interfaces específicas en lugar de generales
- **D**ependency Inversion: Dependencias hacia abstracciones, no concreciones

### Clean Code
- Nombres descriptivos y claros
- Métodos pequeños y enfocados
- Comentarios JavaDoc
- Manejo adecuado de excepciones
- Gestión apropiada de recursos

## 📝 Base de Datos

La aplicación utiliza H2 como base de datos en memoria con la siguiente estructura:

```sql
CREATE TABLE libros (
    id BIGINT AUTO_INCREMENT PRIMARY KEY,
    titulo VARCHAR(255) NOT NULL,
    autor VARCHAR(255) NOT NULL,
    tipo VARCHAR(50) NOT NULL,      -- 'Ficción' o 'No Ficción'
    formato VARCHAR(50) NOT NULL,   -- 'Físico' o 'Digital'
    estado VARCHAR(50) NOT NULL     -- 'Disponible' o 'Prestado'
);
```

## 🧪 Testing

El proyecto incluye pruebas unitarias usando JUnit 5:

```bash
./mvn-java21.sh test
```

## 📈 Extensibilidad

El proyecto está diseñado para ser fácilmente extensible:

- **Nuevos tipos de libros**: Implementar `LibroFactory`
- **Nuevos formatos**: Implementar `AbstractLibroFactory`
- **Nuevas estrategias de búsqueda**: Implementar `SearchStrategy`
- **Nuevas validaciones**: Extender la cadena de `Validador`
- **Nuevos observadores**: Implementar `Observer`
- **Nuevas funcionalidades**: Crear nuevos decoradores

## 👥 Contribución

Este proyecto fue desarrollado como ejercicio educativo. Para contribuir:

1. Fork del repositorio
2. Crear rama feature (`git checkout -b feature/nueva-funcionalidad`)
3. Commit cambios (`git commit -am 'Agregar nueva funcionalidad'`)
4. Push a la rama (`git push origin feature/nueva-funcionalidad`)
5. Crear Pull Request

## 📄 Licencia

Este proyecto es de uso educativo y se distribuye bajo la Licencia MIT.

---

**Desarrollado como ejercicio práctico de Patrones de Diseño en Java 21** 🚀