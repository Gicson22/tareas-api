# Tareas API — Spring Boot + Cloud Firestore

API REST para la gestión de tareas desarrollada con **Spring Boot 3.4.3** y **Google Cloud Firestore**, diseñada para integrarse con el frontend en **Angular 22**.

## Stack tecnológico
- **Lenguaje y framework:** Java 17/25, Spring Boot 3.4.3, Maven Wrapper (`./mvnw` / `.\mvnw.cmd`).
- **Base de datos:** Google Cloud Firestore (`tareas-gapsi`, base `(default)`, colección `tareas`).

## Requisitos previos
- **Java 17+**
- Proyecto en **Firebase / Google Cloud** con **Cloud Firestore** habilitado y una clave privada de **Service Account** (`.json`) guardada localmente fuera del repositorio.

## Configuración de credenciales (`GOOGLE_APPLICATION_CREDENTIALS`)

1. Descarga la clave privada de la cuenta de servicio desde **Configuración del proyecto > Cuentas de servicio** en Firebase Console y guárdala en una ruta local fuera del proyecto (por ejemplo, `C:\keys\tareas-gapsi-firebase.json`).

2. Define la variable de entorno `GOOGLE_APPLICATION_CREDENTIALS` apuntando al archivo `.json` según el entorno de ejecución:

- **IntelliJ IDEA:** *Run / Debug Configurations* > selecciona la configuración de ejecución > *Environment variables* > agrega `GOOGLE_APPLICATION_CREDENTIALS=/ruta/al/archivo.json`.
- **PowerShell (sesión actual):**
  ```powershell
  $env:GOOGLE_APPLICATION_CREDENTIALS="C:\keys\tareas-gapsi-firebase.json"