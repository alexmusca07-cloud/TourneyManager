# TourneyManager — Gestor de Torneos de eSports

Aplicación de escritorio desarrollada en Java Swing para gestionar equipos, jugadores, torneos e inscripciones de **Aragon eSports Club**.

**Autores:** Adrian Deaconu y Alex Daniel

---

## 1. Capturas de la aplicación

* **Vista principal (Tema claro):**  
![Tema claro](TourneyManager/capturas/temaclaro.png)
* **Vista principal (Tema oscuro):**  
  ![Tema oscuro](TourneyManager/capturas/temaoscuro.png)
* **Diálogo de gestión (Nuevo / Editar equipo):**  
![Diálogo equipo](TourneyManager/capturas/dialogo_equipo.png)
* **Funcionalidad propia (Validaciones / Ranking):**  
![Funcionalidad propia](TourneyManager/capturas/funcionalidad_propia.png)

---

## 2. Requisitos previos

* **Sistema operativo:** SO de Windows 10 o 11.
* **Si usas el instalador (`TourneyManager-1.0.0-setup.exe`):** No hace falta tener Java instalado en el equipo porque ya esta dentro de la app.
* **Si usas el JAR (`TourneyManager-1.0.jar`):** Es necesario tener instalado **Java 17 o superior**.

---

## 3. Guía de instalación

1. Descarga **`TourneyManager-1.0.0-setup.exe`** en la sección **Releases (`v1.0`)** de este repositorio en GitHub.
2. Haz doble clic sobre el instalador (.exe). Si aparece el aviso típico de *Windows protegió su PC*, pulsa en **Más información** y después en **Ejecutar de todas formas**.
3. Sigue los pasos del asistente eligiendo la carpeta de destino (por defecto es: `C:\Program Files\TourneyManager`) y pulsa **Instalar**.
4. Una vez instalado, abre **TourneyManager** desde el **Menú Inicio** (buscar en la barra de tarea) o desde el acceso directo del escritorio.

![Asistente de instalacion](TourneyManager/capturas/asistentedeinstalacion.png)  
![Menú Inicio](TourneyManager/capturas/menuinicio.png)

---

## 4. Uso rápido

* **Equipos y jugadores:** En **Equipos**, selecciona un equipo en la tabla para ver y gestionar sus jugadores en la tabla inferior. Puedes usar el buscador para filtrar por ciudad y los botones **Añadir**, **Editar** y **Eliminar**.
* **Torneos e inscripciones:** En **Torneos** puedes crear torneos con límite de plazas y apuntar equipos comprobando de forma automática que no haya duplicados ni se supere el cupo.
* **Catálogos y tema:** Desde el menú **Edición** se gestionan los catálogos de juegos y roles, y desde **Ver** se alterna entre tema claro y tema oscuro.

---

## 5. Base de datos, copias de seguridad y desinstalación

* **Ubicación de la base de datos:** Al iniciar la app por primera vez, se crea automáticamente la base de datos en la carpeta personal del usuario:  
  `C:\Users\<tu_usuario>\.tourneymanager\tourneymanager.db`
* **Cómo hacer un backup:** Cierra la aplicación y copia el archivo `tourneymanager.db` a otra carpeta o unidad externa. Para restaurar los datos, vuelve a pegarlo en esa misma ruta sustituyendo el archivo existente.
* **Cómo desinstalar la aplicación:** Abre **Configuración de Windows -> Aplicaciones -> Aplicaciones instaladas**, busca **TourneyManager 1.0.0**, pulsa en los tres puntos (`...`) y selecciona **Desinstalar**.

![Desinstalar en Windows](TourneyManager/capturas/desinstalar.png)

---

## 6. Comparativa de métodos de empaquetado en Java

| Forma de empaquetar | ¿Qué genera? | ¿Hace falta tener Java instalado? | Pros | Contras |
| :--- | :--- | :--- | :--- | :--- |
| **JAR normal + carpeta `lib/`** | Un `.jar` pequeño y una carpeta con las librerías | Sí | Se crea rápido en NetBeans | Si mueves el `.jar` sin el  `lib/` no abre |
| **Fat JAR (un solo `.jar`)** | Un archivo `.jar` con todo metido dentro | Sí | Muy cómodo para subirlo o mandarlo | El usuario necesita tener Java instalado |
| **Instalador `.exe` (`jpackage` + Inno)** | Un asistente de instalación con su propio Java | No | Muy fácil de instalar, buscas y desinstalar | Ocupa bastante más espacio |
| **Instaladores para varios SO** | Un instalador para cada sistema (`.exe`, `.dmg` y `.deb`) | No | Funciona fácil en cualquier sistema operativo | Hay que generar cada instalador para cada sistema operativo |

---

## 7. Estructura del paquete

```text
TourneyManager/
│   TourneyManager.exe
│
├───app
│       .jpackage.xml
│       README.TXT
│       TourneyManager-1.0.jar
│       TourneyManager.cfg
│
└───runtime
    │   release
    │
    ├───bin
    │   │   api-ms-win-core-console-l1-1-0.dll
    │   │   api-ms-win-core-console-l1-2-0.dll
    │   │   api-ms-win-core-datetime-l1-1-0.dll
    │   │   api-ms-win-core-debug-l1-1-0.dll
    │   │   api-ms-win-core-errorhandling-l1-1-0.dll
    │   │   api-ms-win-core-fibers-l1-1-0.dll
    │   │   api-ms-win-core-fibers-l1-1-1.dll
    │   │   api-ms-win-core-file-l1-1-0.dll
    │   │   api-ms-win-core-file-l1-2-0.dll
    │   │   api-ms-win-core-file-l2-1-0.dll
    │   │   api-ms-win-core-handle-l1-1-0.dll
    │   │   api-ms-win-core-heap-l1-1-0.dll
    │   │   api-ms-win-core-interlocked-l1-1-0.dll
    │   │   api-ms-win-core-kernel32-legacy-l1-1-1.dll
    │   │   api-ms-win-core-libraryloader-l1-1-0.dll
    │   │   api-ms-win-core-localization-l1-2-0.dll
    │   │   api-ms-win-core-memory-l1-1-0.dll
    │   │   api-ms-win-core-namedpipe-l1-1-0.dll
    │   │   api-ms-win-core-processenvironment-l1-1-0.dll
    │   │   api-ms-win-core-processthreads-l1-1-0.dll
    │   │   api-ms-win-core-processthreads-l1-1-1.dll
    │   │   api-ms-win-core-profile-l1-1-0.dll
    │   │   api-ms-win-core-rtlsupport-l1-1-0.dll
    │   │   api-ms-win-core-string-l1-1-0.dll
    │   │   api-ms-win-core-synch-l1-1-0.dll
    │   │   api-ms-win-core-synch-l1-2-0.dll
    │   │   api-ms-win-core-sysinfo-l1-1-0.dll
    │   │   api-ms-win-core-sysinfo-l1-2-0.dll
    │   │   api-ms-win-core-timezone-l1-1-0.dll
    │   │   api-ms-win-core-util-l1-1-0.dll
    │   │   api-ms-win-crt-conio-l1-1-0.dll
    │   │   api-ms-win-crt-convert-l1-1-0.dll
    │   │   api-ms-win-crt-environment-l1-1-0.dll
    │   │   api-ms-win-crt-filesystem-l1-1-0.dll
    │   │   api-ms-win-crt-heap-l1-1-0.dll
    │   │   api-ms-win-crt-locale-l1-1-0.dll
    │   │   api-ms-win-crt-math-l1-1-0.dll
    │   │   api-ms-win-crt-multibyte-l1-1-0.dll
    │   │   api-ms-win-crt-private-l1-1-0.dll
    │   │   api-ms-win-crt-process-l1-1-0.dll
    │   │   api-ms-win-crt-runtime-l1-1-0.dll
    │   │   api-ms-win-crt-stdio-l1-1-0.dll
    │   │   api-ms-win-crt-string-l1-1-0.dll
    │   │   api-ms-win-crt-time-l1-1-0.dll
    │   │   api-ms-win-crt-utility-l1-1-0.dll
    │   │   attach.dll
    │   │   awt.dll
    │   │   dt_shmem.dll
    │   │   dt_socket.dll
    │   │   extnet.dll
    │   │   fontmanager.dll
    │   │   freetype.dll
    │   │   instrument.dll
    │   │   j2gss.dll
    │   │   j2pcsc.dll
    │   │   j2pkcs11.dll
    │   │   jaas.dll
    │   │   java.dll
    │   │   javaaccessbridge.dll
    │   │   javajpeg.dll
    │   │   jawt.dll
    │   │   jdwp.dll
    │   │   jimage.dll
    │   │   jli.dll
    │   │   jpackage.dll
    │   │   jsound.dll
    │   │   jsvml.dll
    │   │   lcms.dll
    │   │   le.dll
    │   │   management.dll
    │   │   management_agent.dll
    │   │   management_ext.dll
    │   │   mlib_image.dll
    │   │   msvcp140.dll
    │   │   net.dll
    │   │   nio.dll
    │   │   prefs.dll
    │   │   rmi.dll
    │   │   splashscreen.dll
    │   │   sspi_bridge.dll
    │   │   sunmscapi.dll
    │   │   syslookup.dll
    │   │   ucrtbase.dll
    │   │   vcruntime140.dll
    │   │   vcruntime140_1.dll
    │   │   verify.dll
    │   │   w2k_lsa_auth.dll
    │   │   windowsaccessbridge-64.dll
    │   │   zip.dll
    │   │
    │   └───server
    │           jvm.dll
    │
    ├───conf
    │   │   jaxp.properties
    │   │   logging.properties
    │   │   net.properties
    │   │   sound.properties
    │   │
    │   ├───management
    │   │       jmxremote.access
    │   │       jmxremote.password.template
    │   │       management.properties
    │   │
    │   └───security
    │       │   java.policy
    │       │   java.security
    │       │
    │       └───policy
    │           │   README.txt
    │           │
    │           ├───limited
    │           │       default_local.policy
    │           │       default_US_export.policy
    │           │       exempt_local.policy
    │           │
    │           └───unlimited
    │                   default_local.policy
    │                   default_US_export.policy
    │
    ├───legal
    │   ├───java.base
    │   │       aes.md
    │   │       asm.md
    │   │       c-libutl.md
    │   │       cldr.md
    │   │       COPYRIGHT
    │   │       icu.md
    │   │       LICENSE
    │   │       public_suffix.md
    │   │       siphash.md
    │   │       unicode.md
    │   │       wepoll.md
    │   │       zlib.md
    │   │
    │   ├───java.compiler
    │   │       COPYRIGHT
    │   │       LICENSE
    │   │
    │   ├───java.datatransfer
    │   │       COPYRIGHT
    │   │       LICENSE
    │   │
    │   ├───java.desktop
    │   │       colorimaging.md
    │   │       COPYRIGHT
    │   │       freetype.md
    │   │       giflib.md
    │   │       harfbuzz.md
    │   │       jpeg.md
    │   │       lcms.md
    │   │       libpng.md
    │   │       LICENSE
    │   │       mesa3d.md
    │   │
    │   ├───java.instrument
    │   │       COPYRIGHT
    │   │       LICENSE
    │   │
    │   ├───java.logging
    │   │       COPYRIGHT
    │   │       LICENSE
    │   │
    │   ├───java.management
    │   │       COPYRIGHT
    │   │       LICENSE
    │   │
    │   ├───java.management.rmi
    │   │       COPYRIGHT
    │   │       LICENSE
    │   │
    │   ├───java.naming
    │   │       COPYRIGHT
    │   │       LICENSE
    │   │
    │   ├───java.net.http
    │   │       COPYRIGHT
    │   │       LICENSE
    │   │
    │   ├───java.prefs
    │   │       COPYRIGHT
    │   │       LICENSE
    │   │
    │   ├───java.rmi
    │   │       COPYRIGHT
    │   │       LICENSE
    │   │
    │   ├───java.scripting
    │   │       COPYRIGHT
    │   │       LICENSE
    │   │
    │   ├───java.security.jgss
    │   │       COPYRIGHT
    │   │       LICENSE
    │   │
    │   ├───java.security.sasl
    │   │       COPYRIGHT
    │   │       LICENSE
    │   │
    │   ├───java.smartcardio
    │   │       COPYRIGHT
    │   │       LICENSE
    │   │
    │   ├───java.sql
    │   │       COPYRIGHT
    │   │       LICENSE
    │   │
    │   ├───java.sql.rowset
    │   │       COPYRIGHT
    │   │       LICENSE
    │   │
    │   ├───java.transaction.xa
    │   │       COPYRIGHT
    │   │       LICENSE
    │   │
    │   ├───java.xml
    │   │       bcel.md
    │   │       COPYRIGHT
    │   │       dom.md
    │   │       jcup.md
    │   │       LICENSE
    │   │       xalan.md
    │   │       xerces.md
    │   │
    │   ├───java.xml.crypto
    │   │       COPYRIGHT
    │   │       LICENSE
    │   │       santuario.md
    │   │
    │   ├───jdk.accessibility
    │   │       COPYRIGHT
    │   │       LICENSE
    │   │
    │   ├───jdk.attach
    │   │       COPYRIGHT
    │   │       LICENSE
    │   │
    │   ├───jdk.charsets
    │   │       COPYRIGHT
    │   │       LICENSE
    │   │
    │   ├───jdk.compiler
    │   │       COPYRIGHT
    │   │       LICENSE
    │   │
    │   ├───jdk.crypto.cryptoki
    │   │       COPYRIGHT
    │   │       LICENSE
    │   │       pkcs11cryptotoken.md
    │   │       pkcs11wrapper.md
    │   │
    │   ├───jdk.crypto.ec
    │   │       COPYRIGHT
    │   │       LICENSE
    │   │
    │   ├───jdk.crypto.mscapi
    │   │       COPYRIGHT
    │   │       LICENSE
    │   │
    │   ├───jdk.dynalink
    │   │       COPYRIGHT
    │   │       dynalink.md
    │   │       LICENSE
    │   │
    │   ├───jdk.editpad
    │   │       COPYRIGHT
    │   │       LICENSE
    │   │
    │   ├───jdk.httpserver
    │   │       COPYRIGHT
    │   │       LICENSE
    │   │
    │   ├───jdk.incubator.vector
    │   │       COPYRIGHT
    │   │       LICENSE
    │   │
    │   ├───jdk.internal.ed
    │   │       COPYRIGHT
    │   │       LICENSE
    │   │
    │   ├───jdk.internal.jvmstat
    │   │       COPYRIGHT
    │   │       LICENSE
    │   │
    │   ├───jdk.internal.le
    │   │       COPYRIGHT
    │   │       jline.md
    │   │       LICENSE
    │   │
    │   ├───jdk.internal.opt
    │   │       COPYRIGHT
    │   │       jopt-simple.md
    │   │       LICENSE
    │   │
    │   ├───jdk.jartool
    │   │       COPYRIGHT
    │   │       LICENSE
    │   │
    │   ├───jdk.javadoc
    │   │       COPYRIGHT
    │   │       jquery.md
    │   │       jqueryUI.md
    │   │       LICENSE
    │   │
    │   ├───jdk.jconsole
    │   │       COPYRIGHT
    │   │       LICENSE
    │   │
    │   ├───jdk.jdeps
    │   │       COPYRIGHT
    │   │       LICENSE
    │   │
    │   ├───jdk.jdi
    │   │       COPYRIGHT
    │   │       LICENSE
    │   │
    │   ├───jdk.jdwp.agent
    │   │       COPYRIGHT
    │   │       LICENSE
    │   │
    │   ├───jdk.jfr
    │   │       COPYRIGHT
    │   │       LICENSE
    │   │
    │   ├───jdk.jlink
    │   │       COPYRIGHT
    │   │       LICENSE
    │   │
    │   ├───jdk.jpackage
    │   │       COPYRIGHT
    │   │       LICENSE
    │   │
    │   ├───jdk.jshell
    │   │       COPYRIGHT
    │   │       LICENSE
    │   │
    │   ├───jdk.jsobject
    │   │       COPYRIGHT
    │   │       LICENSE
    │   │
    │   ├───jdk.jstatd
    │   │       COPYRIGHT
    │   │       LICENSE
    │   │
    │   ├───jdk.localedata
    │   │       cldr.md
    │   │       COPYRIGHT
    │   │       LICENSE
    │   │       thaidict.md
    │   │
    │   ├───jdk.management
    │   │       COPYRIGHT
    │   │       LICENSE
    │   │
    │   ├───jdk.management.agent
    │   │       COPYRIGHT
    │   │       LICENSE
    │   │
    │   ├───jdk.management.jfr
    │   │       COPYRIGHT
    │   │       LICENSE
    │   │
    │   ├───jdk.naming.dns
    │   │       COPYRIGHT
    │   │       LICENSE
    │   │
    │   ├───jdk.naming.rmi
    │   │       COPYRIGHT
    │   │       LICENSE
    │   │
    │   ├───jdk.net
    │   │       COPYRIGHT
    │   │       LICENSE
    │   │
    │   ├───jdk.nio.mapmode
    │   │       COPYRIGHT
    │   │       LICENSE
    │   │
    │   ├───jdk.random
    │   │       COPYRIGHT
    │   │       LICENSE
    │   │
    │   ├───jdk.sctp
    │   │       COPYRIGHT
    │   │       LICENSE
    │   │
    │   ├───jdk.security.auth
    │   │       COPYRIGHT
    │   │       LICENSE
    │   │
    │   ├───jdk.security.jgss
    │   │       COPYRIGHT
    │   │       LICENSE
    │   │
    │   ├───jdk.unsupported
    │   │       COPYRIGHT
    │   │       LICENSE
    │   │
    │   ├───jdk.unsupported.desktop
    │   │       COPYRIGHT
    │   │       LICENSE
    │   │
    │   ├───jdk.xml.dom
    │   │       COPYRIGHT
    │   │       LICENSE
    │   │
    │   └───jdk.zipfs
    │           COPYRIGHT
    │           LICENSE
    │
    └───lib
        │   classlist
        │   ct.sym
        │   fontconfig.bfc
        │   fontconfig.properties.src
        │   jawt.lib
        │   jrt-fs.jar
        │   jvm.cfg
        │   jvm.lib
        │   modules
        │   psfont.properties.ja
        │   psfontj2d.properties
        │   tzdb.dat
        │   tzmappings
        │
        ├───jfr
        │       default.jfc
        │       profile.jfc
        │
        └───security
                blocked.certs
                cacerts
                default.policy
                public_suffix_list.dat
```