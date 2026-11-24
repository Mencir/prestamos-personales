\# Sistema de Gestión de Préstamos Personales



\*\*Versión:\*\* 1.0  

\*\*Estado:\*\* En desarrollo



\## 1. Descripción general



Sistema web para administrar préstamos personales, clientes, cuotas, pagos, intereses y moras. Permitirá controlar las operaciones financieras y consultar el estado de cada préstamo.



\## 2. Tecnologías



\- Backend: Java 21 y Spring Boot.

\- Base de datos: PostgreSQL mediante Supabase.

\- Frontend: React.

\- Aplicación móvil futura: Android con Kotlin.

\- Control de versiones: Git y GitHub.



\## 3. Funcionalidades principales



1\. Gestión de clientes.

2\. Registro y administración de préstamos.

3\. Configuración de tasas de interés.

4\. Generación de cronogramas de pago.

5\. Registro de pagos completos y parciales.

6\. Gestión de abonos extraordinarios.

7\. Cálculo y control de moras.

8\. Consulta de saldos pendientes.

9\. Historial de operaciones.

10\. Administración de usuarios y permisos.



\## 4. Reglas de negocio



\### 4.1. Cálculo de intereses

\- Los intereses se calcularán sobre el saldo pendiente del préstamo.



\### 4.2. Frecuencia de pago

\- La frecuencia de pago será variable y configurable.



\### 4.3. Abonos y pagos parciales

\- El sistema permitirá realizar pagos parciales y abonos extraordinarios.



\### 4.4. Distribución de abonos

\- La distribución de los pagos seguirá una prioridad configurable.



\### 4.5. Conversión de tasas

\- La conversión de tasas mensuales seguirá un criterio fijo.



\### 4.6. Mora

\- El cálculo de mora será configurable.



\### 4.7. Amortización

\- El método de amortización será configurable.



\## 5. Seguridad



\- El acceso estará restringido a usuarios autorizados.

\- No habrá registro público de usuarios.

\- Las credenciales estarán protegidas.

\- La base de datos no será accesible directamente desde el frontend.

\- El backend será responsable de validar permisos y procesar las operaciones.



\## 6. Arquitectura



El sistema utilizará una API REST desarrollada con Spring Boot.



Los clientes web y móvil consumirán la misma API, compartiendo la lógica de negocio.



\## 7. Estado del proyecto



\- \[x] Configuración inicial del backend.

\- \[x] Conexión con Supabase.

\- \[x] Configuración de Git.

\- \[x] Repositorio GitHub.

\- \[ ] Documentación de requisitos.

\- \[ ] Diseño de base de datos.

\- \[ ] Desarrollo de funcionalidades.

\- \[ ] Desarrollo del frontend.

\- \[ ] Aplicación móvil futura.

\- \[ ] Despliegue en producción.

