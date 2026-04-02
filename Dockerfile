FROM node:22-alpine AS frontend-build
WORKDIR /workspace/frontend

COPY frontend/package*.json ./
RUN npm install

COPY frontend/ ./
RUN npm run build

FROM gradle:8.14.3-jdk21 AS backend-build
WORKDIR /workspace

COPY backend/ ./backend
COPY --from=frontend-build /workspace/frontend/dist /tmp/frontend-dist

RUN mkdir -p backend/src/main/resources/static && \
    (cp -r /tmp/frontend-dist/anagram-frontend/browser/* backend/src/main/resources/static/ || \
     cp -r /tmp/frontend-dist/anagram-frontend/* backend/src/main/resources/static/)

RUN gradle -p backend clean bootJar -x test --no-daemon

FROM eclipse-temurin:21-jre-alpine
WORKDIR /app

COPY --from=backend-build /workspace/backend/build/libs/*.jar /app/app.jar

EXPOSE 8080
ENTRYPOINT ["java", "-jar", "/app/app.jar"]
