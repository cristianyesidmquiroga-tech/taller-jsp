# Cine - Java EE MVC (Guia GFPI-F-135)

Implementacion del CRUD "Cine" (peliculas) siguiendo la guia de aprendizaje
GFPI-F-135 (Java EE, patron MVC, servlets + JSP + JSTL, GlassFish + MySQL).

Todo el codigo fuente ya esta escrito en este repositorio, organizado en la
misma estructura que usa un proyecto Java Web de NetBeans. Lo que falta es
la parte que solo se puede hacer con las herramientas graficas (NetBeans,
GlassFish, XAMPP): instalarlas, crear el proyecto, importar estos archivos
y correrlo. Sigue estos pasos en orden.

## 1. Instalar herramientas (pasos 3.1-3.2 de la guia)

1. Instala **NetBeans IDE** (con soporte Java EE) desde https://netbeans.apache.org/
2. Dentro de NetBeans: `Tools > Plugins > Installed`, confirma que esten
   activos **Java EE Base** y **EJB and EAR**. Si no aparecen, ve a
   `Available Plugins`, seleccionalos e instalalos.
3. Instala un servidor de aplicaciones: **GlassFish** (viene incluido en
   NetBeans Java EE) o Payara/TomEE/WildFly.
4. Instala **XAMPP** (solo necesitas Apache + MySQL).

## 2. Base de datos (paso 3.3-3.10)

1. Descarga el conector `mysql-connector-j` (jar) y copialo en
   `<carpeta_glassfish>/glassfish/domains/domain1/lib/ext`.
2. Inicia XAMPP (Apache + MySQL) y abre phpMyAdmin.
3. Ejecuta el script [`sql/cine.sql`](sql/cine.sql) de este repo (pestaña
   "Importar" o pegalo en "SQL"). Crea la base `Cine`, las tablas
   `Genero`/`Pelicula` y los datos de ejemplo.
4. En phpMyAdmin, pestaña **Privilegios > Agregar cuenta de usuario**:
   usuario `usuario`, host `Local`, contraseña `usuario1234`, marca
   "Otorgar todos los privilegios" sobre la base `Cine`.
5. Apaga el servidor Apache de XAMPP (deja MySQL corriendo).
6. Inicia GlassFish desde el panel **Services > Servers** de NetBeans.
7. En la consola de administracion (`http://localhost:4848`):
   - `Resources > JDBC > JDBC Connection Pools > New`
     - Pool Name: `DBCinePool`
     - Resource Type: `javax.sql.DataSource`
     - Database Driver Vendor: `MySQL`
   - En las propiedades del pool ajusta: `ServerName=localhost`,
     `DatabaseName=Cine`, `User=usuario`, `Password=usuario1234`.
   - Da clic en **Ping** y confirma "Ping Succeeded".
   - `Resources > JDBC > JDBC Resources > New`: JNDI Name `jdbc/BDCine`,
     Pool Name `DBCinePool`.

## 3. Abrir este codigo como proyecto de NetBeans (paso 3.11-3.29)

El codigo de este repo ya esta organizado en `src/java/...` y `web/...`,
que es exactamente el layout que usa un proyecto Java Web de NetBeans. En
vez de crear un proyecto vacio y copiar archivo por archivo, usa el
asistente de NetBeans para importar codigo ya existente: asi NetBeans
genera el (`nbproject/`, `build.xml`) el mismo, ajustado a tu version
instalada, y queda abierto en el IDE con todo el arbol de archivos visible
(Projects, Files, Services), tal como pide "verlo todo desde ahi".

1. `File > New Project`.
2. Categoria **Java with Ant** (o **Java Web**, segun tu version) >
   **Web Application with Existing Sources** > `Next`.
3. **Location**: selecciona la carpeta `D:\NITRO 5\repositorio\Cine-JavaEE-MVC`
   (esta es la raiz del proyecto). Deja que NetBeans proponga el
   **Project Folder** dentro de la misma carpeta (o uno separado, ambas
   opciones sirven) y ponle **Project Name**: `Cine`. `Next`.
4. **Web Pages Folder**: `web` (relativo a la raiz que elegiste).
   **Web Pages folder is inside Sources root** debe quedar sin marcar
   (los fuentes java y las paginas web estan en carpetas distintas).
5. **Source Package Folder**: agrega `src/java`. `Next`.
6. **Server**: selecciona GlassFish (el que instalaste). **Java EE
   Version**: Java EE 7 Web. `Finish`.
7. NetBeans va a detectar y abrir automaticamente:
   - En **Source Packages**: los paquetes `modelo` y `controlador` con
     las 5 clases `.java` ya escritas.
   - En **Web Pages**: `index.html`, `WEB-INF/web.xml`,
     `WEB-INF/formularioPelicula.jsp`, `WEB-INF/jspf/menu.jspf`.
8. Si NetBeans marca `formularioPelicula.jsp` con error porque no
   encuentra la libreria JSTL, clic derecho en el proyecto `Cine` >
   **Properties > Libraries > Add Library... > JSTL 1.2** (o el que
   traiga tu version) y `Add`.

Ahora todo el arbol del proyecto (codigo, JSPs, `web.xml`, configuracion)
queda visible y editable directamente en la ventana **Projects** de
NetBeans.

## 4. Ejecutar (paso 3.30)

1. Clic derecho en el proyecto `Cine` > `Run` (o el boton "Ejecutar").
2. Espera a que se despliegue y se abra `http://localhost:8080/Cine`.
3. Deberia mostrar `index.html` con el login. Usuario: `usuario`,
   clave: `usuario1234` (ver [`ControladorLogin.java`](src/java/controlador/ControladorLogin.java)).
4. Tras el login entras a `formularioPelicula.jsp`: listado, insertar,
   modificar y eliminar peliculas.

## Notas

- El login es un ejercicio academico de la guia (no hay tabla de usuarios
  en la BD); no reutilizar este patron de credenciales fijas en un
  sistema real.
- `Pelicula.listar()` esta paginado (`REGISTROS_POR_PAGINA = 5` en
  [`Pelicula.java`](src/java/modelo/Pelicula.java)); `cantidadPaginas()`
  calcula el total de paginas para si luego quieres agregar navegacion
  entre paginas en el JSP.
- Las consultas usan `PreparedStatement` en todos los metodos CRUD para
  evitar inyeccion SQL.
