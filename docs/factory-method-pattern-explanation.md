# Patrón Factory Method - Explicación Detallada

## 🎯 **¿Qué es el Patrón Factory Method?**

El Factory Method es un patrón creacional que proporciona una interfaz para crear objetos, pero permite a las subclases decidir qué clase instanciar. Delega la creación de objetos a las subclases.

## 🏗️ **Estructura del Patrón**

```
Creator (LibroFactory)
    ↑
    ├── ConcreteCreator1 (FiccionFactory)
    └── ConcreteCreator2 (NoFiccionFactory)
```

---

## 📋 **Implementación Paso a Paso**

### **Paso 1: Clase abstracta base (Creator)**

```java
public abstract class LibroFactory {
```

**¿Qué hace?**
- `abstract`: No se puede instanciar directamente
- Define la estructura común para todas las factories
- Actúa como el "molde" que seguirán las factories específicas

**Analogía**: Es como un plano arquitectónico que dice "aquí debe ir una puerta", pero no especifica si es de madera, metal o vidrio.

---

### **Paso 2: Método factory abstracto (Factory Method)**

```java
public abstract Libro createLibro(String titulo, String autor);
```

**¿Qué hace?**
- `abstract`: **OBLIGA** a las subclases a implementarlo
- Define la **firma** del método, pero no la implementación
- Cada subclase decidirá **cómo** crear el libro específico

**Ejemplo práctico:**
```java
// NO puedes hacer esto:
LibroFactory factory = new LibroFactory(); // ❌ Error - es abstracta

// Pero SÍ puedes hacer esto:
LibroFactory ficcionFactory = new FiccionFactory(); // ✅
LibroFactory noFiccionFactory = new NoFiccionFactory(); // ✅
```

---

### **Paso 3: Método común (Template Method)**

```java
protected void validateLibroData(String titulo, String autor) {
    if (titulo == null || titulo.trim().isEmpty()) {
        throw new IllegalArgumentException("El título no puede estar vacío");
    }
    if (autor == null || autor.trim().isEmpty()) {
        throw new IllegalArgumentException("El autor no puede estar vacío");
    }
}
```

**¿Qué hace?**
- `protected`: Accesible solo para subclases
- **Código común** que todas las factories pueden usar
- **Reutilización**: Evita duplicar validaciones en cada factory

**Flujo en las subclases:**
```java
public class FiccionFactory extends LibroFactory {
    @Override
    public Libro createLibro(String titulo, String autor) {
        validateLibroData(titulo, autor); // ← Usa el método común
        return new Libro(titulo, autor, "Ficción", "Físico", "Disponible");
    }
}
```

---

## 🚀 **Implementación completa en el proyecto:**

### **Subclases concretas (Concrete Creators):**

```java
// FiccionFactory.java
public class FiccionFactory extends LibroFactory {
    @Override
    public Libro createLibro(String titulo, String autor) {
        validateLibroData(titulo, autor);
        return new Libro(titulo, autor, "Ficción", "Físico", "Disponible");
    }
}

// NoFiccionFactory.java  
public class NoFiccionFactory extends LibroFactory {
    @Override
    public Libro createLibro(String titulo, String autor) {
        validateLibroData(titulo, autor);
        return new Libro(titulo, autor, "No Ficción", "Físico", "Disponible");
    }
}
```

### **Uso del patrón:**

```java
// Cliente no necesita saber qué tipo específico crear
LibroFactory factory;

if (esLibroDeFiccion) {
    factory = new FiccionFactory();
} else {
    factory = new NoFiccionFactory();
}

// El método es el mismo, pero el resultado es diferente
Libro libro = factory.createLibro("Título", "Autor");
```

---

## 🔄 **Flujo de ejecución paso a paso:**

```java
LibroFactory factory = new FiccionFactory();
Libro libro = factory.createLibro("1984", "George Orwell");
```

1. **Se crea** una instancia de `FiccionFactory`
2. **Se llama** al método `createLibro()`
3. **Internamente** en `FiccionFactory.createLibro()`:
   - Llama a `validateLibroData()` (método heredado)
   - Valida título y autor
   - Crea un `Libro` con tipo "Ficción"
4. **Se retorna** el libro creado

---

## 🎯 **Ventajas del Factory Method:**

### **1. Desacoplamiento:**
```java
// SIN Factory Method (MAL):
if (tipo.equals("ficcion")) {
    libro = new Libro(titulo, autor, "Ficción", "Físico", "Disponible");
} else if (tipo.equals("no-ficcion")) {
    libro = new Libro(titulo, autor, "No Ficción", "Físico", "Disponible");
}
// ¿Qué pasa si quieres agregar "Biografía"? Modificar código existente ❌

// CON Factory Method (BIEN):
LibroFactory factory = getFactory(tipo);
Libro libro = factory.createLibro(titulo, autor);
// Para agregar "Biografía": Solo crear BiografiaFactory ✅
```

### **2. Extensibilidad:**
```java
// Agregar nuevos tipos es fácil:
public class BiografiaFactory extends LibroFactory {
    @Override
    public Libro createLibro(String titulo, String autor) {
        validateLibroData(titulo, autor);
        return new Libro(titulo, autor, "Biografía", "Físico", "Disponible");
    }
}
// ¡Sin modificar código existente!
```

### **3. Reutilización:**
- El método `validateLibroData()` es usado por **todas** las factories
- No hay duplicación de código de validación

### **4. Polimorfismo:**
```java
// Mismo método, diferentes resultados según la factory
LibroFactory[] factories = {
    new FiccionFactory(),
    new NoFiccionFactory(),
    new BiografiaFactory()
};

for (LibroFactory factory : factories) {
    Libro libro = factory.createLibro("Título", "Autor");
    // Cada factory crea un tipo diferente de libro
}
```

---

## 🆚 **Comparación con otros patrones:**

### **Factory Method vs Simple Factory:**
```java
// Simple Factory (NO es un patrón GoF):
public class LibroSimpleFactory {
    public static Libro createLibro(String tipo, String titulo, String autor) {
        if (tipo.equals("ficcion")) {
            return new Libro(titulo, autor, "Ficción", "Físico", "Disponible");
        } else if (tipo.equals("no-ficcion")) {
            return new Libro(titulo, autor, "No Ficción", "Físico", "Disponible");
        }
        throw new IllegalArgumentException("Tipo no válido");
    }
}
// Problema: Para agregar tipos, hay que modificar esta clase ❌

// Factory Method:
// Cada tipo tiene su propia factory
// Para agregar tipos: crear nueva factory ✅
```

### **Factory Method vs Abstract Factory:**
- **Factory Method**: Crea **UN** tipo de producto (Libro)
- **Abstract Factory**: Crea **FAMILIAS** de productos relacionados (Libro + Revista + DVD)

### **Factory Method vs Builder:**
- **Factory Method**: Se enfoca en **qué** crear
- **Builder**: Se enfoca en **cómo** construir objetos complejos paso a paso

---

## 🎲 **Cuándo usar Factory Method:**

### **✅ Usar cuando:**
- No sabes exactamente qué objetos crear hasta runtime
- Quieres que las subclases decidan qué crear
- Necesitas desacoplar la creación del uso
- Quieres extensibilidad sin modificar código existente
- Tienes una jerarquía de clases de productos

### **❌ NO usar cuando:**
- Solo tienes un tipo de objeto
- La lógica de creación es muy simple
- No necesitas extensibilidad
- La creación es straightforward

---

## 🧪 **Ejemplo de extensión:**

```java
// Agregar un nuevo tipo sin modificar código existente

// 1. Crear nueva factory
public class CienciaFiccionFactory extends LibroFactory {
    @Override
    public Libro createLibro(String titulo, String autor) {
        validateLibroData(titulo, autor); // Reutiliza validación
        return new Libro(titulo, autor, "Ciencia Ficción", "Digital", "Disponible");
    }
}

// 2. Usar la nueva factory
LibroFactory sciFiFactory = new CienciaFiccionFactory();
Libro libro = sciFiFactory.createLibro("Dune", "Frank Herbert");

// ¡Sin tocar LibroFactory, FiccionFactory, o NoFiccionFactory!
```

---

## 📊 **Ventajas vs Desventajas:**

### **✅ Ventajas:**
- Elimina el acoplamiento entre el código que usa los objetos y las clases concretas
- Principio Abierto/Cerrado: abierto para extensión, cerrado para modificación
- Responsabilidad única: cada factory se encarga de crear un tipo específico
- Polimorfismo: mismo método, diferentes comportamientos

### **❌ Desventajas:**
- Puede complicar el código si solo necesitas crear objetos simples
- Requiere crear una subclase para cada tipo de producto
- Más clases en el sistema

---

## 🎯 **Estructura final en el proyecto:**

```
LibroFactory (Abstract Creator)
    ↑ extends
    ├── FiccionFactory (Concrete Creator) → crea Libro de ficción
    ├── NoFiccionFactory (Concrete Creator) → crea Libro de no ficción
    └── [Futuras factories...] → Extensibilidad sin modificar código existente
```

**Resultado**: El cliente trabaja con `LibroFactory`, pero obtiene objetos específicos según la factory concreta que use, promoviendo la flexibilidad y mantenibilidad del código.