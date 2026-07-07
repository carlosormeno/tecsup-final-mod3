Crear libreria: cd /Users/carlosormenosalazar/Documents/microservicios/lms-micro-tarea/lms-common

Instalarla en el .m2 local: mvn clean install

Para usarlo: <dependency>
    <groupId>com.tecsup.lms</groupId>
    <artifactId>lms-common</artifactId>
    <version>1.0.0</version>
</dependency>

Para eliminarlo, desde la carpeta lms-common: mvn dependency:purge-local-repository -DmanualInclude="com.tecsup.lms:lms-common"

---

**1. Levantar Infraestructura**
podman-compose -f docker-compose.yml up -d

**2. Destruir Infraestructura**
podman-compose -f docker-compose.yml down -v

**3. Levantar cada microservicio en su respectivo directorio:**
./mvnw spring-boot:run

---

# PRUEBA DE CASOS DE USO (End-to-End)

## Caso 1: Publicar curso

1. **Crear un Usuario** 
   curl -si -X POST http://localhost:9081/api/users \
     -H "Content-Type: application/json" \
     -d '{"fullName": "Juan Salazar", "email": "pep@example.com"}'

2. **Crear un Curso**
   curl -si -X POST http://localhost:9082/api/courses \
     -H "Content-Type: application/json" \
     -d '{"title": "Arquitectura de Soft1", "description": "Java1 + Spring + Kafka"}'

3. **Publicar el Curso**
   curl -si -X POST http://localhost:9082/api/courses/4/publish

---

## Caso 2: Solicitud de matrícula

1. **Crear Matrícula (Solicitud)**
   curl -si -X POST http://localhost:9083/api/enrollments \
     -H "Content-Type: application/json" \
     -d '{"userId": 4, "courseId": 4}'

2. **Verificar Notificación al Estudiante**
   curl -s http://localhost:9085/api/notifications | jq

---

## Caso 3: Pago

1. **Registrar un Pago Aprobado**
   curl -si -X POST http://localhost:9084/api/payments \
     -H "Content-Type: application/json" \
     -d '{"enrollmentId": 4, "userId": 3, "amount": 2588.0}'

2. **Opcional: Registrar un Pago Rechazado**
   curl -si -X POST http://localhost:9084/api/payments \
     -H "Content-Type: application/json" \
     -d '{"enrollmentId": 2, "userId": 2, "amount": 0.0}'

3. **Verificar que la Matrícula se Actualizó (CONFIRMED / CANCELLED)**
   curl -s http://localhost:9083/api/enrollments/4 | jq

4. **Verificar la Notificación Final**
   curl -s http://localhost:9085/api/notifications | jq
   