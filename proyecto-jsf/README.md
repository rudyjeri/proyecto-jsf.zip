# Proyecto JSF - Gestión de Usuarios (Jakarta)

Proyecto de ejemplo que demuestra el uso de Managed Beans (CDI `@Named`) como controladores
en JSF (Jakarta EE). Incluye:
- Modelo: `Usuario`
- Bean controlador: `UsuarioBean` (session scoped)
- Vistas: `index.xhtml` y `lista.xhtml`
- `pom.xml` con dependencia `jakarta.jakartaee-api` (scope provided)

## Ejecutar (en un entorno con Maven y un servidor Java EE)
1. `mvn clean package`
2. Desplegar el archivo `target/proyecto-jsf.war` en GlassFish/Payara/Tomcat (con libs JSF)
