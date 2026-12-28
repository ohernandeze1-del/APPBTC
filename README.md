# Monitor BTC/USD para Android

Proyecto Android Studio que conserva el tablero BTC/USD, la gráfica en vivo y el análisis estadístico del HTML original. El servicio de monitoreo usa la API pública de Coinbase Exchange y verifica el precio cada 10 segundos, incluso cuando la pantalla de la app no está abierta.

## Abrir y ejecutar

1. Abre esta carpeta en Android Studio.
2. Deja que Gradle sincronice y descargue el Android Gradle Plugin.
3. Ejecuta `app` en un dispositivo o emulador Android 8.0 o posterior.
4. Autoriza las notificaciones cuando Android lo solicite.

La app muestra una notificación persistente mientras monitorea. Cada cruce acumulado de $500 USD genera una alerta; los movimientos consecutivos se miden desde el último nivel de $500, y el nivel alcanzado se conserva si se cierra la interfaz. Usa **Detener** en la notificación para terminar el monitoreo.

En Android 13 o posterior se necesita permiso de notificaciones. El sistema o el fabricante puede limitar los servicios en segundo plano; detener la app desde Ajustes o forzar su detención también detiene el monitoreo.
