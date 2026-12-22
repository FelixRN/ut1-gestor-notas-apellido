# GestorNotas
*Aplicacion web de **gestión académica** desarrollada con* `Java` y `Docker`. Versión 0.9 Versión 2.0 (estable)

AVISO DE SEGURIDAD: Este proyecto utiliza variables sensibles en producción.
    *Nunca subas el archivo `.env`con credenciales reales al repositorio.* Añadelo siempre a `.gitignore`.

## Requisitos previos
- **Entorno de ejecucion**
    - `Docker Engine`versión `24.0`o superior
        - *Docker Compose v2* incluido
    - `Git`configurado en local
- Navegador compatible:
    - Google Chrome
    - Mozilla Firefox
    - Microsoft Edge

## Despliegue rápido
1. Clonar el repositorio y entrar en la carpeta del proyecto:
    - Ejecutar `git clone <URL_DEL REPOSITORIO>`
    - Acceder con `cd proyecto-gestor-notas-java`
2. Configurar las variables de entorno en el archivo `.env`(ver sección de configuración).
3. Levantar los servicios y comprobar el estado:

``` 
# Levantar los contenedores en segundo plano
docker compose up -d
# Comprobar que el servicio está activo
docker compose ps
``` 
```
# Levantar los contenedores en segundo plano
docker compose up -d
# Comprobar que el servicio está activo
docker compose ps
```
## Configuración del contenedor 
```
services:
  web:
    image: nginx:alpine
    ports:
      - "8443:80"
      restart: unless-stopped
```
## Variables de entorno
| Variable | Tipo | Valor por defecto | Descripción|
|:---------|:-----|:------------------|:-----------|
`PORT`  | Entero | 8443 | Puerto de escucha HTTPS
`DB_HOST` | Cadena | `localhost` | Dirección del servidor de producción |
