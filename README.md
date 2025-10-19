# Juego de Colores 

## Características Principales

### Funcionalidades del Juego

- **Dos Niveles de Dificultad:**
  - **Nivel 1:** Identificación simple de colores
  - **Nivel 2:** Efecto Stroop - elegir el color del texto ignorando la palabra
- **Sistema de Puntuación:** +1 punto por cada acierto
- **Temporizador:** 30 segundos por partida
- **Progresión Automática:** La dificultad aumenta cada 10 puntos

### Gestión de Resultados

- **Puntaje Máximo Histórico:** Guardado persistentemente con SharedPreferences
- **Historial de Sesión:** Lista en tiempo real de todas las partidas de la sesión actual
- **Interfaz de Resultados:** Visualización clara del rendimiento

## Cómo Jugar

### Instrucciones Básicas

1. **Inicio:** Presiona "Iniciar Juego" en la pantalla de bienvenida
2. **Nivel 1:** Selecciona el botón que coincida con el color mostrado
3. **Nivel 2:** Selecciona el color del texto (ignora lo que dice la palabra)
4. **Objetivo:** Acumula la mayor cantidad de puntos en 30 segundos

### Reglas del Juego

- ⏱30 segundos por partida
- ✅ +1 punto por cada acierto
- 🔄 Cambio automático de nivel cada 10 puntos
- 🏆 Récord histórico guardado automáticamente

## 📁 Estructura del Proyecto
```
app/
├── src/main/
│   ├── java/com/example/juegodecolores/
│   │   ├── utils/
│   │   │   ├── ColorGame.kt
│   │   │   └── PreferencesManager.kt
│   │   ├── WelcomeFragment.kt
│   │   ├── GameFragment.kt
│   │   ├── ResultFragment.kt
│   │   ├── ScoreAdapter.kt
│   │   └── MainActivity.kt
│   ├── res/
│   │   ├── layout/
│   │   │   ├── activity_main.xml
│   │   │   ├── fragment_welcome.xml
│   │   │   ├── fragment_game.xml
│   │   │   ├── fragment_result.xml
│   │   │   └── item_score.xml
│   │   ├── navigation/
│   │   │   └── nav_fragment.xml
│   │   ├── values/
│   │   │   ├── strings.xml
│   │   │   └── colors.xml
```

### Configuración de Build

El archivo `build.gradle` incluye todas las dependencias necesarias:

- Navigation Component
- View Binding
- RecyclerView
- Material Design Components

##  Autor

Desarrollado para mejorar de forma divertida.

