# ISO2-2026-GrupoC2.05-Testing-P3: Sistema de Recomendaciones de Riego en Invernaderos

Repositorio correspondiente al **Problema 3** de la asignatura **Ingeniería del Software II** (Curso Académico 2026/2027) — Escuela Superior de Informática de Ciudad Real, Universidad de Castilla-La Mancha (UCLM).

---

## 📋 Descripción del Problema 3

El objetivo es implementar y validar mediante pruebas sistemáticas una aplicación de domótica agrícola que genere recomendaciones inteligentes sobre el ciclo de riego para invernaderos, en función de parámetros ambientales y temporales.

### 🌿 Parámetros de Entrada y Reglas de Negocio
- **Variables de entrada:** Humedad del suelo (`int`, 0–100%), temperatura ambiente (`float`, -50.0 a 70.0 ºC), previsión meteorológica de lluvia (`PrevisionLluvia`: `NO_HAY_LLUVIA`, `PROXIMAS_24_HORAS`, `LLUVIA_INMINENTE`) y franja horaria del día (`int`, 0–23 h).
- **Reglas de activación de riego:**
  - **Riego Intenso:** Humedad $< 20\%$, temperatura $> 25$ ºC y sin previsión de lluvia en las próximas 24 horas.
  - **Riego Ligero:** Humedad entre $20\%$ y $40\%$, temperatura $> 25$ ºC y sin previsión de lluvia.
  - **No Regar:** Humedad $< 40\%$ pero con previsión de lluvia inminente.
  - **Drenaje de Emergencia:** Humedad $> 60\%$ y temperatura $< 5$ ºC (prevención de congelación de raíces).
  - **Franja de Máxima Insolación (12:00 a 16:00):** Posponer cualquier tipo de riego, a menos que la humedad sea $< 10\%$, en cuyo caso se activa **Riego Crítico**.
- **Control de integridad y excepciones:**
  - Manejo de entradas fuera de rango (humedad fuera de $[0, 100]\%$, temperaturas extremas no físicas, horas incoherentes o argumentos nulos).

### 🏛️ Principios de Diseño
- **Principios SOLID:** Código desacoplado, modular y de alta cohesión.
- **Separación de capas:** Separación estricta entre la **lógica de negocio/dominio** y la **interfaz de usuario** (CLI).
- **Entrada/Salida por consola:** Componente independiente para lectura por teclado y renderizado de resultados en terminal.

---

## 👥 Reparto del Flujo de Trabajo por Parejas

| Fase | Tarea | Rama Git | Responsables |
| :--- | :--- | :--- | :--- |
| **Paso 1** | **Implementación del programa** (Maven, lógica de dominio, CLI, desacoplamiento, SOLID) | `develop` | **Sub-equipo 3:** Pedro Molero Arenas, Rubén León Castellanos y Javier Prieto Jaime |
| **Paso 2** | **Diseño de casos de prueba teóricos** (Clases de equivalencia, límites, MC/DC, combinatoria, informe LaTeX/PDF) | Documentación (`documents/`) | **Sub-equipo 1:** Óscar Aceña Herrera y Rodrigo Juanes Díaz-Carralero |
| **Paso 3** | **Implementación de pruebas en JUnit** (Tests unitarios en `src/test/java`, informes JaCoCo y Surefire, cobertura $\ge 80\%$) | `hotfix` | **Sub-equipo 2:** Gabriel Martín García-Aranda y Miguel Ángel León Mata |

---

## 📁 Estructura del Repositorio

```text
ISO2-2026-GrupoC2.05-Testing-P3/
├── .github/
│   └── workflows/
│       └── maven.yml               # Pipeline de CI (Build y test en Java 21)
├── documents/
│   ├── T2_ESP_2026-27v1.1.pdf              # Enunciado oficial de la práctica
│   ├── ISO2-2026-GrupoC2.05-Testing-P3.tex # Memoria técnica en LaTeX (Pasos 2 y 3)
│   ├── ISO2-2026-GrupoC2.05-Testing-P3.pdf # Memoria técnica compilada en PDF
│   ├── modelo_p3.txt                       # Modelo de entrada para PICT
│   ├── pairwise_p3.tsv                     # Casos Pairwise generados por PICT (336)
│   ├── test-coverage.png                   # Captura del informe JaCoCo
│   └── Makefile                            # Compilación automatizada de la memoria en PDF
├── src/
│   ├── main/
│   │   └── java/
│   │       └── es/uclm/esi/iso2/irrigation/
│   │           ├── domain/                 # Lógica de recomendación de ciclos de riego
│   │           ├── exceptions/             # Excepciones de negocio y validación
│   │           └── ui/                     # Interfaz de usuario por línea de comandos (CLI)
│   └── test/
│       ├── java/
│       │   └── es/uclm/esi/iso2/irrigation/
│       │       └── domain/
│       │           └── RecomendadorRiegoTest.java # Batería de 357 pruebas unitarias (JUnit 5)
│       └── resources/
│           └── casos_riego.csv             # Casos de prueba parametrizados (@CsvFileSource)
├── pom.xml                         # Configuración Maven (Java 21, JUnit 5, JaCoCo, Surefire)
└── README.md                       # Documentación principal del repositorio
```

---

## ⚙️ Requisitos del Entorno

- **Java Development Kit (JDK):** Versión 21 (LTS)
- **Apache Maven:** Versión 3.9+
- **LaTeX / latexmk:** (Para compilar la documentación en `documents/`)

---

## 🚀 Compilación, Ejecución y Testing

### 1. Compilación del proyecto
```bash
mvn clean compile
```

### 2. Ejecución de las pruebas unitarias
```bash
mvn test
```

### 3. Generación del informe de cobertura (JaCoCo)
```bash
mvn clean verify
```
Los informes generados se encontrarán en:
- **Surefire:** `target/surefire-reports/`
- **JaCoCo:** `target/site/jacoco/index.html`

> 🎯 **Objetivo de cobertura:** Cobertura $\ge 80\%$ en los métodos críticos de negocio.

### 4. Compilación de la memoria técnica en PDF
```bash
cd documents
make
```

---

## 🌿 Política de Ramas

- `main`: Código final validado, con tests completos y documentación consolidada.
- `develop`: Desarrollo de la lógica de dominio y CLI (Paso 1).
- `hotfix`: Implementación de los casos de prueba JUnit y ajustes de cobertura (Paso 3).

---

## 🔗 Enlaces de Interés

- **Repositorio Principal del Grupo:** [ISO26-ISO2-3C2.05](https://github.com/oscaracena-alu/ISO26-ISO2-3C2.05)
- **Hub de la Sección Testing (Wiki Principal):** [Parte Testing](https://github.com/oscaracena-alu/ISO26-ISO2-3C2.05/wiki/Parte-Testing)
- **Wiki de este Proyecto:** [Wiki Testing-P3](https://github.com/oscaracena-alu/ISO2-2026-GrupoC2.05-Testing-P3/wiki)
- **Informe de Pruebas (PDF):** [ISO2-2026-GrupoC2.05-Testing-P3.pdf](documents/ISO2-2026-GrupoC2.05-Testing-P3.pdf)
