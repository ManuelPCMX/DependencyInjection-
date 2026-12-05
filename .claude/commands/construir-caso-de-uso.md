---
description: Orquesta el flujo agéntico completo para construir el caso de uso del patrón Dependency Injection (análisis, código, pruebas, documentación y revisión).
argument-hint: [temática]   ej.: rpg
---

# Orquestador del flujo agéntico · Patrón Dependency Injection

Construye (o reconstruye) el caso de uso del patrón **Dependency Injection**
con la temática **$ARGUMENTS** (si no se indica, usa «videojuego de rol (RPG)»)
siguiendo este flujo. Usa la herramienta Agent para delegar en cada subagente
de `.claude/agents/` y **no avances al paso siguiente hasta que el actual esté
aprobado**.

## Paso 1 · Análisis 🔍
Invoca a **analista-de-patrones** con el patrón Dependency Injection y la temática.
La especificación debe incluir: la abstracción (interfaz), el consumidor que la
recibe por constructor, **dos implementaciones intercambiables** y la raíz de
composición que arma los objetos.
Resultado esperado: `docs/flujo_agentico/especificaciones/inyeccion-de-dependencias.md`.

## Paso 2 · Desarrollo 👨‍💻
Invoca a **desarrollador-java** con la ruta de la especificación.
Resultado esperado: código en `codigo-fuente/src/rpg/patrones/inyeccion/`,
compilado sin avisos. El consumidor **no** puede hacer `new` de una clase
concreta de la dependencia.

## Paso 3 · Pruebas 🧪
Invoca a **probador-java**. Las pruebas deben inyectar un doble de prueba y
ejecutar el caso de uso con ambas implementaciones.
- Si el informe es ❌ **FALLOS** → vuelve al Paso 2 pasando el informe al
  desarrollador. Máximo **3 vueltas**; si siguen los fallos, detente e informa
  al usuario.

## Paso 4 · Documentación 📝
Invoca a **documentador-tecnico**: diagramas UML, infografía, documento `.md`,
PNG y README (que debe explicar cómo la inyección reduce el acoplamiento y
facilita sustituir dependencias).

## Paso 5 · Revisión ✅
Invoca a **revisor-de-calidad**.
- Si responde ❌ **CAMBIOS NECESARIOS** → envía cada cambio al agente
  responsable indicado y repite la revisión (máximo 2 vueltas).

## Cierre
Muestra al usuario:
1. Tabla de archivos creados por tipo (código, pruebas, diagramas, docs).
2. Resultado de las pruebas (superadas / fallidas).
3. Registra la ejecución en `docs/flujo_agentico/bitacora.md` (fecha, vueltas de
   corrección y resultado).
