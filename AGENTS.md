# Reglas del repositorio

CRUD "Cine" en Java EE con patrón MVC (servlets, JSP y JSTL sobre GlassFish y MySQL), hecho siguiendo la guía de aprendizaje GFPI-F-135 del SENA. Tiene login, películas con género y salas.

## Bases de datos (regla número uno, por encima de todas)

- Jamás se borra una base de datos: ni producción, ni staging, ni local, ni la de pruebas. Nada de `DROP DATABASE`, `DROP TABLE`, `TRUNCATE`, `DELETE` sin `WHERE`, `docker compose down -v`, `docker volume rm`, `supabase db reset`, `flyway clean`, borrar un archivo `.sqlite` ni migraciones que eliminen tablas o columnas con datos. Si una tarea parece necesitarlo, se para y se le pregunta al dueño del repo; nada más lo autoriza.
- Migraciones, datos nuevos y CRUD completo se prueban solo en una base de pruebas aparte: mismo esquema (aplicando las migraciones) y llena solo con datos inventados. Nada de datos reales, ni copias de ellos, ni datos parecidos. Si algo falla ahí, a la base original no le pasa nada.
- Las pruebas nunca se conectan a la base real: usan una base en memoria o su propia variable de conexión de pruebas, y fallan si esa variable falta.
- Antes de cualquier cambio de esquema en una base real, respaldo verificado.

## Comandos

- No hay pruebas automáticas; se prueba a mano en NetBeans: importar `sql/cine.sql` en MySQL, crear en GlassFish el pool `DBCinePool` y el recurso JNDI `jdbc/BDCine`, y correr el proyecto (clic derecho > Run). Abre en `http://localhost:8080/Cine`. El paso a paso está en el README.
- Entregar: `node ~/repos/herramientas/skills/git/entregar.js "tipo: descripción"`.

## Reglas

- Todo en español: commits, PR, issues y textos de las vistas.
- Una funcionalidad por rama y por PR, con su issue; commits `tipo: descripción`.
- Nada de force, reset --hard, amend ni rebase sobre lo publicado; se corrige con `git revert`.
- Sin atribución a herramientas de IA en commits, PRs ni archivos. `CLAUDE.md` y `.claude/` nunca se suben.
- Archivos de código de máximo 700 líneas y casi sin comentarios.
- El `.env` real no se sube.
- Se construye lo que pide la guía, con la estructura de carpetas y los nombres que enseña, sin agregar funcionalidades que la guía no pide.
- El código modelo de la guía solo sirve de referencia; nunca se copia.
- Comentarios y textos mínimos, con redacción natural.
- Flujo MVC: la vista manda al servlet de `controlador`, el servlet usa la clase de `modelo` y responde con forward o redirect. La lógica de datos no va en las JSP.
- Toda consulta usa `PreparedStatement`; nunca se arma SQL concatenando texto.
- La conexión sale siempre del recurso JNDI `jdbc/BDCine` (`ConexionBD`); no se ponen usuario ni clave de la base en el código.
- Las JSP van dentro de `web/WEB-INF/` y solo se llega a ellas por forward desde un controlador.
- `build/`, `dist/` y `nbproject/private/` no se suben.

## Estructura

- `src/java/controlador/`: servlets `ControladorLogin`, `ControladorMenu`, `ControladorPelicula` y `ControladorSala`.
- `src/java/modelo/`: `ConexionBD` (DataSource por JNDI) y las clases `Pelicula`, `Genero` y `Sala` con su CRUD.
- `web/index.html`: página de login.
- `web/WEB-INF/formularioPelicula.jsp`: listado y formulario de películas y salas.
- `web/WEB-INF/jspf/menu.jspf`: menú que se incluye en las vistas.
- `web/WEB-INF/web.xml` y `glassfish-web.xml`: configuración de la app y del servidor.
- `sql/cine.sql`: crea la base `Cine` con las tablas `Genero`, `Pelicula` y `Sala` y datos de ejemplo.
- `build.xml` y `nbproject/`: proyecto Ant de NetBeans.
