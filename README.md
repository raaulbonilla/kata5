# Kata 5 - Ingeniería del Software 2

## Proyecto

API de Fibonacci con dos versiones. NGINX dirige cada ruta a su upstream y Consul registra las réplicas y comprueba su salud. `Main` configura cada instancia y `Webservice` implementa Fibonacci, `/health` y el registro en Consul.

- Java / JDK: 27
- IntelliJ IDEA y Maven
- Javalin 7.2.4 y Gson 2.14.0
- Consul 2.1.0 y NGINX 1.30.7

Desde la raíz del proyecto, compila y arranca Consul y NGINX:

```bash
mvn package
docker compose -f load-balancer/compose.yaml up -d --wait
```

Ejecuta cada comando en una terminal distinta:

```bash
java -jar target/kata5-1.0-SNAPSHOT.jar v1-a 0.0.0.0 fibonacci_service_v1 8081 http://127.0.0.1:8500
java -jar target/kata5-1.0-SNAPSHOT.jar v1-b 0.0.0.0 fibonacci_service_v1 8082 http://127.0.0.1:8500
java -jar target/kata5-1.0-SNAPSHOT.jar v2-a 0.0.0.0 fibonacci_service_v2 8083 http://127.0.0.1:8500
java -jar target/kata5-1.0-SNAPSHOT.jar v2-b 0.0.0.0 fibonacci_service_v2 8084 http://127.0.0.1:8500
```

NGINX escucha en `8080` y Consul en `8500`. Las rutas `/api/v1/fibonacci/` y `/api/v2/fibonacci/` usan, respectivamente, los upstreams `fibonacci_1` y `fibonacci_2`, asociados a `fibonacci_service_v1` y `fibonacci_service_v2`.

Comprueba las rutas con `bash scripts/check.sh` o consulta, por ejemplo, `http://127.0.0.1:8080/api/v1/fibonacci/?n=10`. La respuesta incluye la secuencia de Fibonacci y las cabeceras `X-Node` y `X-Backend`.

Para comprobar cambios de réplicas, detén `v1-a` con `Ctrl+C`, espera unos 10 segundos y ejecuta el script. Después, inicia una nueva réplica v1 y repítelo:

```bash
java -jar target/kata5-1.0-SNAPSHOT.jar v1-c 0.0.0.0 fibonacci_service_v1 8085 http://127.0.0.1:8500
```

NGINX descubre las réplicas sin editar su configuración ni reiniciarlo. Para cerrar el entorno, detén las instancias con `Ctrl+C` y ejecuta `docker compose -f load-balancer/compose.yaml down`.

## Vídeo

[Ver vídeo de la Kata 5 en YouTube](https://youtu.be/E7i-wh2GCCo)

## Práctica y verificación

Se realizaron seis intentos, conservados en las ramas `intento-1` a `intento-6`. En el vídeo se ejecuta `check.sh` con las cuatro réplicas activas: muestra respuestas HTTP 200, la secuencia esperada y las cabeceras que identifican las instancias y los backends.

La comprobación de baja y alta queda documentada arriba para reproducirla manualmente.

## Git

La versión final está en `main`, en el mismo commit que `intento-6`. Las ramas de los seis intentos están publicadas.

```text
intento-6 → main (mismo commit) → push
```
