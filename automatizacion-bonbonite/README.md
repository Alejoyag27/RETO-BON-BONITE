# Automatización Bon-Bonite (Java + Selenium + TestNG + POM)
1. Requisitos: JDK 17 o superior, Google Chrome, IntelliJ IDEA o Eclipse.
2. Copiar src/test/resources/config.example.properties como config.properties y llenarlo.
3. Ejecutar: `mvn test` (o clic derecho en testng.xml > Run).
4. Evidencias en target/evidencias; reporte en target/surefire-reports.

CP01 crea un usuario real: para repetirlo use otra cédula y correo, o ejecute solo CP02 y CP03.
CP02 se detiene antes de pagar para no generar pedidos reales.
