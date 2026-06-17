# Actividad Sumativa 2: Sistema de Préstamos de Biblioteca 📚

* **Autor:** Fabrizio Fernandini
* **Ramo:** Fundamentos de Programación
* **Sección:** 005A

## 📝 Descripción

Este proyecto consiste en una aplicación de escritorio desarrollada en Java que gestiona el registro y consulta de
préstamos de libros. La aplicación cuenta con una interfaz gráfica de usuario (GUI) amigable e intuitiva, y almacena la
información de manera persistente en un archivo plano de texto (`.txt`), permitiendo guardar datos y recuperar el
historial completo de transacciones en cualquier momento.

---

## 🚀 Características y Componentes

* **Arquitectura Separada por Capas:** Código limpio distribuido en paquetes dedicados para la interfaz gráfica (
  `biblioteca.gui`), la lógica del negocio (`biblioteca.logica`) y el punto de entrada de la aplicación (
  `biblioteca.main`).
* **Persistencia de Datos (Archivos Planos):** Uso de las clases nativas de Java `FileWriter`, `BufferedWriter`,
  `FileReader` y `BufferedReader` para la lectura y escritura eficiente del historial en disco.
* **Interfaz Gráfica Dinámica (`CardLayout`):** Implementación de menús fluidos mediante contenedores intercambiables
  dentro de una sola ventana principal.
* **Validaciones Robustas:** Manejo integrado de excepciones (`try-catch`) para evitar el colapso del sistema ante
  ingresos vacíos, datos no numéricos o fallos en el sistema de archivos (E/S).

---

## 📊 Reglas de Negocio Aplicadas

El sistema evalúa de forma automática el plazo ingresado para el préstamo y lo clasifica según el siguiente criterio:

| Criterio de Tiempo          | Clasificación Registrada        |
|:----------------------------|:--------------------------------|
| **Menor o igual a 15 días** | `Préstamo por 15 días o menos.` |
| **Mayor a 15 días**         | `Préstamo por más de 15 días.`  |

La información se escribe en el archivo `prestamos_libros.txt` utilizando un formato de texto estructurado delimitado
por comas:
`[Título del Libro], [Días], [Clasificación]`

---

## 🛠️ Requisitos e Instalación

* Tener instalado el **Java Development Kit (JDK) versión 26** (Desarrollado y testeado en la versión más reciente de
  Java).
* Un entorno de ejecución compatible con **Java Swing**.

### 💻 Ejecución desde la Terminal

Al usar JDK 26, puedes lanzar el proyecto completo con un solo comando sin necesidad de compilar previamente. Ubícate en
la carpeta raíz del código fuente (`src`) y ejecuta:

```bash
java biblioteca/main/Main.java
```

📝 Simulación de Uso del Sistema
1️⃣ Registro de Préstamo
Entradas en el formulario:

Título del Libro: El Quijote de la Mancha

Días de Préstamo: 20

Comportamiento del sistema:
Al presionar Guardar Préstamo, el backend captura los datos, evalúa que 20 > 15, levanta un diálogo de confirmación
emergente indicando "Préstamo por más de 15 días. Guardado correctamente" y añade una nueva línea física al documento de
texto.

2️⃣ Estructura Interna del Archivo (prestamos_libros.txt)
Detrás de escena, el archivo de texto almacena los registros de esta manera:

```bash
Cien años de soledad, 10, Préstamo por 15 días o menos.
El Quijote de la Mancha, 20, Préstamo por más de 15 días.
```

3️⃣ Vista del Historial
Al hacer clic en Historial de Préstamos, el sistema lee el archivo plano de manera secuencial y renderiza el contenido
de forma segura dentro de un componente de texto de solo lectura en la interfaz:

```bash
--- Resultados separados por coma (ej: Título, Días, Mayor o Menor a 15 días) ---
Cien años de soledad, 10, Préstamo por 15 días o menos.
El Quijote de la Mancha, 20, Préstamo por más de 15 días.
```

📑 Bibliografía y Referencias
El desarrollo técnico de los componentes visuales y el manejo de flujos de datos se apoyó en los siguientes recursos
especializados:

Interfaz Gráfica de Usuario en Java — TodoCode

Uso avanzado de CardLayout en entornos de diseño — Brayan RFr

Manejo de ShowConfirmDialog y cuadros de diálogo — HunterTech

Manejo de Archivos con Java (Clase File) — UskoKruM2010

Personalización de ventanas e íconos en JFrame — L-Code