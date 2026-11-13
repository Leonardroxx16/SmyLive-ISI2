# Smylive para Apache NetBeans

1. Abre esta carpeta como proyecto Maven en NetBeans.
2. Selecciona JDK 17 o superior y configura Apache Tomcat 10.1 como servidor.
3. Ejecuta **Clean and Build** o `mvn clean package`. El resultado se genera en `target/smylive.war`.
4. Despliega el WAR y abre la URL del contexto que muestra NetBeans. Si despliegas `smylive.war` directamente en
   Tomcat, abre `/smylive/`. La landing abre en español. **Ingresar al Sistema** lleva al resumen clínico
   con siete módulos de trabajo y un cajón Inspector para los 43 estados del modelo.

El selector de rol cambia la prioridad del menú y el avatar durante la sesión del navegador. El resumen, las
notificaciones y el buscador rápido se pueden probar con datos ficticios. El buscador admite `Torres`, `Peña`,
`00000001` o `00000002`. Los enlaces de flujo abren las JSP compartidas.

El [árbol completo](ARBOL.md) lista el código por capa. La [tabla de consolidación](derivacion/DECISIONES.md#consolidación)
identifica clases repetidas y explica las discrepancias del modelo. La [trazabilidad JSON](derivacion/trazabilidad.json)
registra las firmas UML, las clases por diagrama, los actores y las relaciones de cada archivo.

La [matriz de prototipos](MATRIZ-VISTAS.md) documenta las pantallas, los vínculos exactos con Beans y las rutas.
Los servlets que reciben sus formularios delegan el enlace HTTP en `VistasHttp`, que convierte los parámetros
y reenvía a la JSP con los datos de la petición. Las vistas previas responden HTTP 200. Las operaciones que
requieren persistencia, integración POS, mensajería o almacenamiento de archivos responden HTTP 501 con un
aviso en la pantalla.

Para regenerar la matriz o las JSP internas, ejecuta desde esta carpeta:

```powershell
py derivacion/vistas/matriz.py "../Smylive-StarUML-auditoria/Smylive-DCD-actualizado.mdj"
py derivacion/vistas/generar_vistas.py "../Smylive-StarUML-auditoria/Smylive-DCD-actualizado.mdj"
```

La landing integrada se mantiene en `src/main/webapp/index.jsp`. El generador de vistas crea el menú y las JSP internas.
