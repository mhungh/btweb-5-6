# ---------- Stage 1: build the WAR ----------
FROM maven:3.9-eclipse-temurin-21 AS build
WORKDIR /build
COPY pom.xml .
RUN mvn -B -q dependency:go-offline
COPY src ./src
RUN mvn -B -q clean package -DskipTests

# ---------- Stage 2: run on Tomcat 10.1 (Jakarta EE 10, Servlet 6.0) ----------
FROM tomcat:10.1-jdk21-temurin
ENV PORT=8080
RUN rm -rf /usr/local/tomcat/webapps/*
COPY --from=build /build/target/howtojdbc.war /usr/local/tomcat/webapps/ROOT.war
EXPOSE 8080

# Render injects $PORT (default 10000); make Tomcat listen on it.
CMD sed -i "s/port=\"8080\"/port=\"${PORT:-8080}\"/" "$CATALINA_HOME/conf/server.xml" && exec catalina.sh run
