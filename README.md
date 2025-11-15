# TecLogi - Sistema de Gestión de Empleados y Proyectos

## 📋 Descripción

TecLogi es una aplicación web desarrollada con Spring Boot para la gestión de empleados y proyectos de TecnoSolutions SAC. Permite administrar la información de empleados, sus contratos laborales y los proyectos asignados a cada empleado.

## 🚀 Tecnologías Utilizadas

- **Java 21**
- **Spring Boot 3.5.7**
- **Spring Data JPA** - Persistencia de datos
- **Thymeleaf** - Motor de plantillas para las vistas
- **MySQL** - Base de datos
- **Maven** - Gestión de dependencias
- **HTML/CSS/JavaScript** - Frontend

## 📦 Dependencias Principales

- `spring-boot-starter-data-jpa` - Para operaciones con base de datos
- `spring-boot-starter-thymeleaf` - Para renderizado de vistas
- `spring-boot-starter-validation` - Para validación de datos
- `spring-boot-starter-web` - Para desarrollo web MVC
- `mysql-connector-j` - Conector MySQL

## 🏗️ Arquitectura del Proyecto

El proyecto sigue una arquitectura MVC (Modelo-Vista-Controlador) con capas bien definidas:

```
src/main/java/com/tecno/teclogi/
├── controllers/          # Controladores MVC
│   ├── EmpleadoController.java
│   ├── HomeController.java
│   └── ProyectoController.java
├── models/              # Entidades JPA
│   ├── Empleado.java
│   ├── Contrato.java
│   └── Proyecto.java
├── JPArepository/       # Repositorios de datos
│   ├── EmpleadoRepository.java
│   ├── ContratoRepository.java
│   └── ProyectoRepository.java
├── services/            # Lógica de negocio
│   ├── EmpleadoService.java
│   └── ProyectoService.java
└── TeclogiApplication.java
```

## 🗄️ Modelo de Datos

### Empleado
- **Atributos**: id, nombres, apellidos, email, fechaIngreso
- **Relaciones**: 
  - Uno a Uno con Contrato
  - Uno a Muchos con Proyecto

### Contrato
- **Atributos**: id, tipoContrato, salario, fechaInicio, fechaFin
- **Tipos de Contrato**: CAS, PLAZO_FIJO, INDETERMINADO
- **Relaciones**: Uno a Uno con Empleado

### Proyecto
- **Atributos**: id, nombreProyecto, cliente, fechaAsignacion
- **Relaciones**: Muchos a Uno con Empleado

## ⚙️ Configuración

### Prerequisitos
- Java 21 o superior
- MySQL 8.0 o superior
- Maven 3.6 o superior

### Base de Datos

Crear una base de datos MySQL llamada `tecnosolutions`:

```sql
CREATE DATABASE tecnosolutions;
```

### Configuración de Aplicación

El archivo `application.properties` contiene:

```properties
spring.application.name=teclogi
spring.datasource.url=jdbc:mysql://localhost:3306/tecnosolutions?serverTimezone=UTC
spring.datasource.username=root
spring.datasource.password=
spring.jpa.hibernate.ddl-auto=update
spring.jpa.show-sql=true
spring.jpa.database-platform=org.hibernate.dialect.MySQLDialect
```

**Nota**: Ajustar las credenciales de MySQL según tu configuración local.

## 🔧 Instalación y Ejecución

### 1. Clonar el repositorio
```bash
git clone <url-repositorio>
cd teclogi
```

### 2. Configurar la base de datos
- Crear la base de datos `tecnosolutions` en MySQL
- Ajustar credenciales en `application.properties`

### 3. Compilar el proyecto
```bash
mvn clean install
```

### 4. Ejecutar la aplicación
```bash
mvn spring-boot:run
```

O ejecutar desde el IDE:
- Ejecutar la clase `TeclogiApplication.java`

### 5. Acceder a la aplicación
```
http://localhost:8080
```

## 📱 Funcionalidades

### Gestión de Empleados
- ✅ **Listar** todos los empleados
- ✅ **Crear** nuevo empleado con su contrato
- ✅ **Editar** datos de empleado y contrato (sin campos obligatorios)
- ✅ **Eliminar** empleado
- ✅ **Ver detalle** de empleado con sus proyectos asignados
- ✅ Preservación automática de fechas en edición

### Gestión de Proyectos
- ✅ **Crear** nuevo proyecto asignado a un empleado
- ✅ **Editar** proyecto (sin campos obligatorios)
- ✅ **Eliminar** proyecto
- ✅ **Asignar** proyecto a empleado
- ✅ Preservación automática de fecha de asignación en edición

### Características Especiales
- **Validación de datos** en creación de registros
- **Campos no obligatorios en edición**: Permite editar sin completar todos los campos
- **Preservación de fechas**: Las fechas existentes se mantienen si no se modifican
- **Interfaz responsiva**: Diseño adaptable a diferentes dispositivos
- **Mensajes flash**: Notificaciones de éxito/error en operaciones

## 🎨 Vistas

### Templates Thymeleaf
```
src/main/resources/templates/
├── empleados/
│   ├── list.html       # Listado de empleados
│   ├── form.html       # Formulario crear/editar empleado
│   └── detalle.html    # Detalle de empleado
└── proyectos/
    └── form.html       # Formulario crear/editar proyecto
```

### Recursos Estáticos
```
src/main/resources/static/
├── css/
│   └── app.css        # Estilos personalizados
└── js/
    └── ui.js          # Lógica JavaScript
```

## 🔐 Validaciones

### Empleado
- Nombres: Obligatorio (solo en creación)
- Apellidos: Obligatorio (solo en creación)
- Email: Obligatorio y formato válido (solo en creación)
- Fecha de Ingreso: Obligatorio (solo en creación)

### Contrato
- Tipo de Contrato: Obligatorio (solo en creación)
- Salario: Obligatorio y positivo (solo en creación)
- Fecha de Inicio: Obligatorio (solo en creación)
- Fecha de Fin: Opcional

### Proyecto
- Nombre del Proyecto: Obligatorio (solo en creación)
- Cliente: Obligatorio (solo en creación)
- Fecha de Asignación: Obligatorio (solo en creación)
- Empleado: Obligatorio (solo en creación)

**Nota**: En modo edición, los campos no son obligatorios y las fechas se preservan automáticamente si no se modifican.

## 🛣️ Rutas Principales

### Empleados
- `GET /empleados` - Listar empleados
- `GET /empleados/nuevo` - Formulario nuevo empleado
- `GET /empleados/{id}` - Ver detalle de empleado
- `GET /empleados/{id}/editar` - Formulario editar empleado
- `POST /empleados/guardar` - Guardar empleado (crear/editar)
- `POST /empleados/{id}/eliminar` - Eliminar empleado

### Proyectos
- `GET /proyectos/nuevo` - Formulario nuevo proyecto
- `GET /proyectos/{id}/editar` - Formulario editar proyecto
- `POST /proyectos/guardar` - Guardar proyecto (crear/editar)
- `POST /proyectos/{id}/eliminar` - Eliminar proyecto

### Inicio
- `GET /` - Página de inicio

## 👨‍💻 Estructura del Código

### Controladores
Los controladores manejan las peticiones HTTP y la lógica de presentación:
- `EmpleadoController`: CRUD de empleados
- `ProyectoController`: CRUD de proyectos
- `HomeController`: Página de inicio

### Servicios
Los servicios contienen la lógica de negocio:
- `EmpleadoService`: Operaciones de negocio de empleados
- `ProyectoService`: Operaciones de negocio de proyectos

### Repositorios
Los repositorios gestionan el acceso a datos:
- Extienden `JpaRepository<T, ID>` de Spring Data JPA
- Proporcionan métodos CRUD automáticos
- Queries personalizadas cuando es necesario

## 🔄 Flujo de Trabajo

### Crear Empleado
1. Usuario accede a `/empleados/nuevo`
2. Completa formulario con datos del empleado y contrato
3. Se validan todos los campos obligatorios
4. Se guarda en base de datos con cascada al contrato
5. Redirección a lista de empleados con mensaje de éxito

### Editar Empleado
1. Usuario accede a `/empleados/{id}/editar`
2. Formulario se precarga con datos actuales (incluyendo fechas)
3. Usuario modifica solo los campos deseados
4. Campos no modificados se preservan automáticamente
5. Fechas mantienen sus valores si no se cambian
6. Se actualiza en base de datos
7. Redirección a lista con mensaje de éxito

### Asignar Proyecto
1. Usuario desde detalle de empleado crea nuevo proyecto
2. Completa datos del proyecto
3. Se asigna automáticamente al empleado
4. Redirección a detalle del empleado con el proyecto agregado

## 📊 Base de Datos

### Tablas Generadas (Hibernate)
- `empleados` - Información de empleados
- `contratos` - Contratos laborales
- `proyectos` - Proyectos asignados

### Relaciones
- `contratos.empleado_id` → `empleados.id` (ONE-TO-ONE)
- `proyectos.empleado_id` → `empleados.id` (MANY-TO-ONE)

## 🧪 Testing

El proyecto incluye configuración para tests con JUnit:
```bash
mvn test
```

## 📄 Licencia

Este proyecto es parte de un ejercicio académico.

## 👥 Autor

Desarrollado para TecnoSolutions SAC

---

**Nota**: Este es un proyecto de demostración con fines educativos.
