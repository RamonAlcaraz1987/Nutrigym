# 💪🥗 NutriGym

App Android nativa (Java) para el seguimiento de nutrición y entrenamiento. Permite registrar comidas por horario, calcular macros diarios, cargar ejercicios con series/repeticiones/peso, y llevar un historial de peso corporal — todo autenticado contra una API REST propia.

## 🖼️ Vista previa

![NutriGym - Login, registrar comidas, menú y agregar ejercicio](res/drawable/demo-nutrygim.png)

*De izquierda a derecha: login (con opción de Google), pantalla de registro de comidas por horario con conteo de macros, menú de navegación, y búsqueda + carga de ejercicios con series y repeticiones.*

## ✨ Funcionalidades

- **Autenticación**: login tradicional y con Google (Google Sign-In), registro de nuevos usuarios.
- **Registro de comidas**: por fecha y momento del día (Desayuno, Almuerzo, Merienda, Cena), con búsqueda de alimentos y cálculo automático de calorías, proteínas, carbohidratos y grasas.
- **Registro de ejercicios**: búsqueda de ejercicios con ícono ilustrativo, carga de series, repeticiones y peso por sesión.
- **Cálculo de necesidades calóricas**: pantalla dedicada (`CalculoFragment`) para estimar requerimientos según objetivo, nivel de actividad y género.
- **Historial de peso**: seguimiento de la evolución del peso corporal a lo largo del tiempo.
- **Perfil de usuario**: edición de datos personales y cambio de contraseña.

## 🛠️ Stack tecnológico

| Categoría | Tecnología |
|---|---|
| Lenguaje | Java |
| UI | Android Views + View Binding + Navigation Component |
| Arquitectura | MVVM (ViewModel + LiveData) |
| Networking | Retrofit2 + Gson |
| Imágenes | Glide |
| Gráficos | MPAndroidChart |
| Autenticación social | Google Play Services Auth |
| Mapas | Google Play Services Maps |
| Build | Gradle (Kotlin DSL) |
| SDK | compileSdk 36 · minSdk 33 · targetSdk 36 |

## 📂 Estructura del proyecto

```
Final/app/src/main/java/com/ulp/afinal/
├── login/            # Login, registro y sus ViewModels
├── models/            # Alimento, Comida, Ejercicio, Usuario, HistorialPeso, etc.
├── request/            # ApiClient (Retrofit) e interfaz de endpoints
└── ui/
    ├── alimentos/        # Registro y búsqueda de comidas
    ├── ejercicios/         # Registro y búsqueda de ejercicios
    ├── calculo/             # Cálculo de necesidades calóricas
    ├── perfil/               # Datos del usuario
    └── logout/                # Cierre de sesión
```

## 🔌 Backend

La app consume una API REST propia (`api/UsuarioApi`, `api/AlimentoApi`, `api/ComidaApi`, `api/EjercicioApi`, `api/RegistroEjercicioApi`, `api/HistorialPesoApi`) autenticada por token. La `baseUrl` está configurada actualmente en `ApiClient.java` apuntando a una IP local de desarrollo.

## 🚀 Cómo correrlo localmente

### Requisitos previos
- [Android Studio](https://developer.android.com/studio) (Meerkat o superior recomendado)
- JDK 11+
- Un dispositivo o emulador con Android 13 (API 33) o superior
- El backend de la API corriendo (no incluido en este repo)

### Pasos

1. Cloná el repositorio:
   ```bash
   git clone https://github.com/RamonAlcaraz1987/Nutrigym.git
   cd Nutrigym/Final
   ```
2. Abrilo en Android Studio y dejá que sincronice Gradle.
3. En `app/src/main/java/com/ulp/afinal/request/ApiClient.java`, actualizá `baseUrl` con la IP/URL de tu backend.
4. Ejecutá la app con ▶️ **Run** sobre un emulador o dispositivo físico.

## 📌 Nota sobre configuración

La `baseUrl` de la API apunta actualmente a una **IP local hardcodeada** (`192.168.1.39`), lo cual solo funciona en la red donde se desarrolló. Para que cualquiera pueda probar la app, conviene:
- Desplegar el backend en un servicio accesible públicamente (Azure, Railway, etc.) y apuntar la `baseUrl` ahí, o
- Documentar en este README cómo levantar el backend en local y en qué puerto queda disponible.

## 📌 Estado del proyecto

Funcionalidades core implementadas (login, comidas, ejercicios, cálculo calórico, perfil). Próximas mejoras sugeridas:
- [ ] Desplegar el backend públicamente o dockerizarlo para facilitar las pruebas
- [ ] Agregar tests unitarios e instrumentados
- [ ] Sacar la `baseUrl` hardcodeada a un archivo de configuración por build type (debug/release)

## 👤 Autor

**Ramón Alcaraz**
[LinkedIn](https://www.linkedin.com/in/ramon-alcaraz-arg/) · [GitHub](https://github.com/RamonAlcaraz1987)
