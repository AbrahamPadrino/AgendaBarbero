# 💈 AgendaBarbero

Aplicación Android desarrollada con **Kotlin** y **Jetpack Compose** para gestionar citas para los clientes de una barbería.

---

## 🧱 Arquitectura
El proyecto sigue el patrón **MVVM (Model-View-ViewModel)**, separando claramente las capas de datos, lógica y presentación para un desarrollo limpio y escalable.

- **Model:** Gestión de datos locales (Room).
- **ViewModel:** Controla el flujo de datos y comunica la UI con la lógica de negocio.
- **View (Compose):** Interfaz moderna y declarativa para una experiencia de usuario fluida.

---

## 🧩 Tecnologías utilizadas
- 🧠 **Lenguaje:** Kotlin  
- 🎨 **UI:** Jetpack Compose  
- 🗄️ **Base de datos:** Room  
- 🧱 **Arquitectura:** MVVM  

---

## ✨ Características principales
- 💾 Proyecto práctico para comprender la implementación de Room y la estructura de código ordenado en paquetes.  
- 🚀 Desarrollo escalable a través de nuevas funciones y actualizaciones.  
- 🧑‍💻 Interfaz de usuario intuitiva y moderna.  

---

## 🚀 Instalación y ejecución

1. Clona este repositorio:  
   ```bash
   git clone https://github.com/AbrahamPadrino/AgendaBarbero
   ```

2. Abre el proyecto en **Android Studio**.

3. Sincroniza las dependencias de **Gradle**.

4. Ejecuta el proyecto en un emulador o dispositivo físico.  

---

## 🗂️ Estructura del proyecto

```plaintext
AgendaBarbero/
├── app/                                        # Módulo principal de la aplicación
│   ├── src/
│   │   ├── main/
│   │   │   ├── AndroidManifest.xml
│   │   │   ├── java/com/...                    # Código fuente Kotlin (ViewModels, UI, lógica)
|   |   |   |            ├── models/
|   |   |   |            ├── navigation/
|   |   |   |            ├── room/
|   |   |   |            ├── states/
|   |   |   |            ├── ui/
|   |   |   |            ├── viewmodels/
|   |   |   |            ├── views/
|   |   |   |            └── MainActivity.xml
│   │   │   └── res/                            # Recursos XML (colores, temas, íconos)
│   └── build.gradle.kts                        # Configuración específica del módulo app
├── build.gradle.kts                            # Configuración de dependencias globales
├── settings.gradle.kts                         # Definición de módulos del proyecto
├── gradle.properties                           # Propiedades globales del proyecto
├── gradlew / gradlew.bat                       # Scripts para construir el proyecto
└── .gitignore                                  # Archivos ignorados por Git
```

---

## 👨‍💻 Autor

**Abraham Padrino (Android Dev.)**  

📧 Email: *(abrahampadrino@gmail.com)*  
🌐 GitHub: [@abrahampadrino](https://github.com/abrahampadrino)

---

## 📁 Requisitos

- Android Studio Giraffe (o superior)  
- JDK 17+  
- Android SDK 34+
