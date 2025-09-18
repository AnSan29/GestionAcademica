# 📚 Gestión Académica

Este es un proyecto en **Java** que implementa un sistema básico de gestión académica. Permite administrar **cursos, estudiantes y profesores**, aplicando principios de **Programación Orientada a Objetos (POO)** como abstracción, herencia, polimorfismo e interfaces.

## 🚀 Características

- Definición de entidades:
  - **Persona** (clase abstracta).
  - **Estudiante** (hereda de Persona).
  - **Profesor** (hereda de Persona).
  - **Curso** (implementa la interfaz Gestionable).
- Validaciones al crear objetos (nombre, edad, capacidad del curso, especialidad).
- Métodos para:
  - Agregar estudiantes a un curso.
  - Listar información de estudiantes y profesores.
  - Buscar estudiantes por ID.
  - Calcular promedio individual y del curso.

## 📂 Estructura del proyecto

```
.
├── pom.xml
├── src
│   ├── main
│   │   └── java
│   │       └── com
│   │           └── mycompany
│   │               └── gestionacademica
│   │                   ├── domain
│   │                   │   ├── Curso.java
│   │                   │   ├── Estudiante.java
│   │                   │   ├── Gestionable.java
│   │                   │   ├── Persona.java
│   │                   │   └── Profesor.java
│   │                   ├── GestionAcademica.java
│   │                   ├── service
│   │                   └── ui
│   └── test
│       └── java
└── target
```

## ⚙️ Requisitos

- **Java 17** o superior.
- **Apache Maven** para la gestión de dependencias y compilación.

## ▶️ Ejecución

Clonar el repositorio y entrar en el directorio del proyecto:

```bash
git clone https://github.com/AnSan29/GestionAcademica
cd GestionAcademica
```

Compilar y ejecutar el proyecto con Maven:

```bash
mvn clean compile exec:java
```

El **main class** configurado en `pom.xml` es:

```
com.mycompany.gestionacademica.GestionAcademica
```

## 📝 Ejemplo de uso

Al ejecutar el programa, se instancian un **profesor**, un **curso** y dos **estudiantes**.  
Se asignan notas a los estudiantes, se listan y se calcula el promedio del curso:

```text
Curso: Programacion Orientada a Objetos
Profesor: Carlos | Especialidad: POO
Estudiante Andres Santoyo (ID: 1), Promedio: 4.0
Estudiante Mateo Gonzalez (ID: 2), Promedio: 2.16
Promedio del curso: 3.08
Estudiante Andres Santoyo (ID: 1), Promedio: 4.0
```

## 🛠️ Tecnologías usadas

- **Java 17**
- **Maven**
- **POO (Abstracción, Herencia, Polimorfismo, Interfaces)**

## 👨‍💻 Autor

- **Coder** – Desarrollo del sistema de Gestión Académica

---

✨ Proyecto académico para practicar POO en Java.
