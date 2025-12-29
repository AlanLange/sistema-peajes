# Sistema de Peajes – Diseño de Aplicaciones

Proyecto académico desarrollado para la materia **Diseño de Aplicaciones**.

El objetivo del sistema es modelar e implementar una primera versión de un **sistema de gestión de peajes**, aplicando principios de diseño orientado a objetos, patrones de diseño y una arquitectura clara basada en los lineamientos del curso.

---

## 📌 Funcionalidades principales

- Gestión de puestos de peaje
- Registro de propietarios y vehículos
- Cálculo de tarifas según categoría de vehículo
- Aplicación de bonificaciones
- Registro de tránsitos
- Control de saldo y generación de notificaciones
- Cambio de estado de propietarios
- Actualización automática de la información en pantalla sin recargar la página
- Diferenciación de roles:
  - Propietarios
  - Administradores

---

## 🧠 Patrones de diseño utilizados

El sistema fue diseñado aplicando los siguientes **patrones y principios**:

### 🔹 Singleton
Utilizado para garantizar una única instancia de los componentes centrales del sistema, tales como:
- El sistema principal
- La fachada de acceso al dominio

Esto permite mantener consistencia de datos y un control centralizado del estado del sistema.

---

### 🔹 Facade
Implementado para exponer una interfaz simple hacia el exterior del sistema, encapsulando la lógica compleja del dominio.

Las vistas y controladores interactúan exclusivamente con la fachada, evitando dependencias directas con las clases del modelo y reduciendo el acoplamiento.

---

### 🔹 Strategy
Utilizado para modelar las **bonificaciones**, permitiendo definir distintos comportamientos de cálculo sin modificar el código cliente:

- Exonerado  
- Frecuente  
- Trabajador  
- Sin bonificación  

Cada estrategia implementa su propia lógica de descuento, facilitando la extensibilidad del sistema ante futuras bonificaciones.

---

### 🔹 State
Aplicado para representar los distintos **estados del propietario**:

- Habilitado  
- Deshabilitado  
- Suspendido  
- Penalizado  

El comportamiento del sistema (posibilidad de transitar, aplicar bonificaciones, recibir notificaciones, etc.) varía dinámicamente según el estado actual del propietario, evitando condicionales extensos y mejorando la claridad del diseño.

---

### 🔹 Observer
El patrón **Observer** fue implementado haciendo que los **controladores actúen como observadores del dominio**.

Las entidades del modelo (por ejemplo `Propietario`) notifican a sus observadores cada vez que ocurre un cambio relevante, tales como:
- Cambio de estado del propietario
- Registro de un nuevo tránsito
- Actualización de saldo
- Generación o eliminación de notificaciones

Los controladores implementan la interfaz `Observador` y se registran dinámicamente al iniciar la vista del propietario.  
Cuando el modelo cambia, el controlador recibe la notificación y actualiza la información mostrada en la vista correspondiente.

Este enfoque desacopla la lógica del dominio de la lógica de presentación y permite mantener la información sincronizada en tiempo real.

---

### 🔹 Comunicación en tiempo real (SSE – Server-Sent Events)
Para reflejar los cambios del sistema **sin necesidad de recargar la página**, se utilizó **Server-Sent Events (SSE)**.

Mediante SSE, el servidor mantiene una conexión activa con el navegador del propietario, permitiendo:
- Visualizar cambios de estado del propietario en su tablero sin presionar F5
- Mostrar nuevos tránsitos y notificaciones en tiempo real
- Actualizar automáticamente el saldo y la información del tablero

Este mecanismo se integra directamente con el patrón Observer, enviando los cambios al cliente cuando el modelo notifica a sus observadores.

---

### 🔹 Adapter
Utilizado para adaptar interfaces entre componentes que no eran compatibles directamente, permitiendo integrar distintos módulos sin modificar su implementación original.

---

### 🔹 Herencia y Polimorfismo
- Uso de jerarquías de clases para modelar entidades del dominio
- Aplicación de polimorfismo para evitar condicionales extensos
- Mejora de la extensibilidad y mantenibilidad del sistema

---

## 🧱 Arquitectura

- Patrón **MVC (Modelo – Vista – Controlador)**
- Separación clara de responsabilidades
- Uso del principio **Experto**
- Comunicación desacoplada entre capas
- Manejo de excepciones para control de errores
- Código modular, reutilizable y fácil de extender

---

## 📊 Diagramas

En la carpeta `/diagrams` se incluyen:

- Diagrama de clases conceptual del dominio
- Diagrama de diseño del sistema

---

## 🛠️ Tecnologías

- Lenguaje: Java
- Interfaz web: HTML, CSS, JavaScript
- Framework backend: Spring Boot
- Comunicación vista–controlador mediante `vistaWeb.js`
- Comunicación en tiempo real mediante **Server-Sent Events (SSE)**

---

## 👤 Autor

- Nombre: **Alan Langelan**
- Carrera: ATI
- Universidad ORT Uruguay
