# Configuración de MongoDB Atlas

La aplicación utiliza la base `JEQualityFootwear` y conserva los seis grupos de datos existentes en colecciones con sus mismos nombres: `admins`, `sellers`, `customers`, `inventory`, `invoices` y `promotions`.

## Conectar el clúster

1. En Atlas, copia la URI de **Connect → Drivers → Java**. Usa exactamente el host que Atlas muestra (`…mongodb.net`); no lo escribas de memoria.
2. En Atlas, agrega la IP de esta computadora a **Network Access** y confirma que el usuario de base de datos tenga permisos de lectura y escritura.
3. Copia `.env.example` como `.env` en la carpeta raíz del proyecto y pega ahí la URI de Atlas. Conserva `MONGODB_DATABASE=JEQualityFootwear`. El programa lee este archivo al iniciar, también desde NetBeans. `.env` está excluido de Git; no lo compartas ni lo publiques.

   Si prefieres variables de entorno, en PowerShell para la sesión actual:

   ```powershell
   $env:MONGODB_URI = 'mongodb+srv://USUARIO:CONTRASENA@HOST/?retryWrites=true&w=majority&appName=JEQualityFootwearMaven'
   $env:MONGODB_DATABASE = 'JEQualityFootwear'
   ```

   Reemplaza `USUARIO`, `CONTRASENA` y `HOST` por los valores de Atlas. Si la contraseña tiene caracteres reservados para URL, codifícala antes de insertarla en la URI.

## Primera ejecución y persistencia

Al iniciar, la aplicación lee primero los documentos nativos de las seis colecciones. Solo usa un archivo JSON local como fuente de migración cuando su colección está vacía. Después del primer guardado, administra esos datos como documentos normales de MongoDB: un documento por administrador, vendedor o cliente, y un documento para inventario, facturas y promociones. También consolida los documentos `current` creados por versiones anteriores.

Conserva los JSON como respaldo hasta ejecutar esta versión y comprobar en Atlas las seis colecciones, los datos y una prueba manual de cierre y reapertura. La aplicación no crea más envoltorios `current`; limpia los que dejó la versión anterior al guardar los documentos nativos.

La conexión requiere acceso de red al clúster. No se creó ni verificó un clúster desde este cambio porque la captura no incluye su host y la URI completa.

**Seguridad:** la captura contiene una contraseña visible. Rótala en Atlas antes de usar la conexión y almacena la nueva credencial de forma segura.
