\# 🧩 Proyecto de Microservicios - OpenFeign \& Round Robin



Este proyecto implementa \*\*dos microservicios\*\* que se comunican entre sí utilizando \*\*Spring Cloud OpenFeign\*\* y \*\*balanceo de carga Round Robin\*\*.



\## 🚀 Microservicios



\### 1️⃣ msvc-users

\- Puerto principal: `8080`

\- Puerto secundario: `9090`

\- Devuelve la lista de usuarios desde una base de datos.

\- Endpoint: `http://localhost:8080/api/users`



\### 2️⃣ msvc-clients

\- Puerto: `5050`

\- Consume el servicio `msvc-users` usando \*\*OpenFeign\*\*.

\- Genera dinámicamente los campos `usuario` y `contraseña` para cada cliente.

\- Implementa balanceo de carga con \*\*Spring Cloud LoadBalancer\*\*.



\## 🛠️ Tecnologías usadas

\- Java 21  

\- Spring Boot 3.5.6  

\- Spring Cloud 2025.0.0  

\- OpenFeign  

\- Maven  

\- LoadBalancer  

\- Lombok  

\- Spring Data JPA



\## ▶️ Cómo ejecutar

1\. Abre dos consolas y ejecuta en cada microservicio:

&nbsp;  ```bash

&nbsp;  mvn spring-boot:run



