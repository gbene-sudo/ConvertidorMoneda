# 💱 ConvertidorMoneda

> **Convertidor de moneda en Java** que obtiene tasas de cambio en tiempo real desde una API externa y permite convertir entre distintas monedas.

Este proyecto es una **aplicación de consola en Java** que consume una API de tipo *exchange rate* para calcular la conversión entre dos monedas ingresadas por el usuario.

---

## 🚀 Descripción

Esta aplicación:

- Solicita al usuario una **moneda base**, una **moneda destino** y un **monto a convertir**.
- Consulta una **API pública de tasas de cambio** (ExchangeRate) para obtener las últimas cotizaciones.
- Calcula y muestra el resultado de la conversión en consola.

Es ideal como proyecto de práctica para entender:
✔️ consumo de APIs desde Java  
✔ uso de HTTP Client  
✔ manipulación de JSON  
✔ arquitectura limpia por capas (Main, Service, Model, etc.) :contentReference[oaicite:1]{index=1}

---

## 🧠 Tecnologías utilizadas

- Java (versión 11+)
- HTTP Client (Java estándar)
- JSON parsing con Gson
- API de tasas de cambio (ExchangeRate)

---
