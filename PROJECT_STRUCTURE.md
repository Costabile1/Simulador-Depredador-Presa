# Depredador-Presa - Estructura del Proyecto y Documentación

## 📁 Estructura del Proyecto

```
DepredadorPresa/
├── src/                          # Código fuente Java
│   ├── Simulador.java           # Clase principal - Orquesta la simulación
│   ├── Organismo.java            # Clase base para seres vivos
│   ├── Depredador.java          # Agente depredador (hereda de Organismo)
│   ├── Herbivoro.java           # Agente herbívoro (hereda de Organismo)
│   ├── Entorno.java             # Representación del entorno/mundo
│   ├── Posicion.java            # Coordenadas (x, y) en el entorno
│   ├── Percepcion.java          # Estado percibido por los agentes
│   ├── RedNeuronal.java         # Red neuronal simple para aprendizaje
│   ├── Decision.java            # Almacena decisiones y estado de ejecución
│   ├── Recompensa.java          # Gestión de recompensas
│   ├── Memoria.java             # Almacenamiento de memoria del agente
│   └── AnalisisDatos.java       # Estadísticas y análisis de simulaciones
├── bin/                         # Código compilado (.class files)
├── lib/                         # Librerías externas
│   └── json-20231013.jar       # Librería JSON para comunicación
└── README.md                    # Este archivo
```

## 🎯 Objetivo del Proyecto

Simulación de un ecosistema simple donde un **depredador** y un **herbívoro** interactúan en un entorno 2D, utilizando **redes neuronales** para aprender comportamientos óptimos mediante **refuerzo**.

## 🧠 Algoritmos de Aprendizaje

### Red Neuronal Actual
- **Arquitectura**: 5 → 8 → 4 (input → hidden → output)
- **Activación**: Tanh (hidden), Linear (output)
- **Aprendizaje**: Refuerzo simple (no backpropagation proper)
- **Exploración**: Epsilon-greedy con decaimiento

### Estado (Input) - 5 dimensiones
1. **Energía**: Nivel de energía del organismo (normalizado)
2. **Distancia Enemigo**: Distancia al enemigo más cercano
3. **Enemigo Visible**: Booleano (1 si visible, 0 si no)
4. **Borde Cerca**: Proximidad a los bordes del mapa
5. **Libertad Movimiento**: Cantidad de movimientos válidos disponibles

### Acciones (Output) - 4 dimensiones
- **0**: Mover Arriba
- **1**: Mover Abajo  
- **2**: Mover Derecha
- **3**: Mover Izquierda

## 🔄 Flujo de Simulación

```mermaid
graph TD
    A[Inicio Episodio] --> B[Crear Entorno]
    B --> C[Posicionar Organismos]
    C --> D[¿Ambos vivos?]
    D -->|Sí| E[Depredador percibe]
    E --> F[Red neuronal decide acción]
    F --> G[Ejecutar movimiento]
    G --> H[Herbívoro percibe]
    H --> I[Red neuronal decide acción]
    I --> J[Ejecutar movimiento]
    J --> K[Calcular recompensas]
    K --> L[Entrenar redes]
    L --> D
    D -->|No| M[Fin episodio]
    M --> N[Actualizar estadísticas]
    N --> O[¿Más episodios?]
    O -->|Sí| A
    O -->|No| P[Fin simulación]
```

## 📊 Sistema de Recompensas

### Depredador
- **Captura**: +5
- **Movimiento válido**: -0.055
- **Movimiento inválido**: -3.055
- **Penalización por energía**: Variable según estado

### Herbívoro
- **Escape exitoso**: +0.05
- **Acercamiento a depredador**: -0.95
- **Movimiento inválido**: -2.95
- **Ser capturado**: -5.95

## 🎮 Mecánicas del Juego

### Entorno
- **Tamaño**: 8x8 cuadrícula
- **Posición inicial**: Aleatoria para ambos organismos
- **Visibilidad**: Límites del mapa

### Movimiento
- Los organismos se mueven una celda por turno
- Movimientos fuera de límites son inválidos y penalizados
- No pueden ocupar la misma celda (excepto en captura)

### Captura
- Ocurre cuando ambos ocupan la misma posición
- El depredador tiene un rango de ataque especial
- El herbívoro muere y el episodio termina

## 📈 Métricas y Análisis

### Estadísticas Recopiladas
- **Victorias depredador**: Conteo de capturas exitosas
- **Victorias herbívoro**: Episodios donde sobrevive
- **Duración promedio**: Pasos por episodio
- **Tasa de éxito**: Porcentajes de victoria

### Resultados Típicos
- **Depredador**: ~68% de victorias
- **Herbívoro**: ~32% de victorias  
- **Duración**: ~13-14 pasos por episodio

## 🔧 Configuración de Parámetros

### Simulador
```java
int espisodioMax = 10000;      // Episodios de entrenamiento
double epsilon = 0.3;           // Tasa de exploración inicial
double epsilonDecay = 0.9995;    // Decaimiento de exploración
double learningRate = 0.01;      // Tasa de aprendizaje
```

### Red Neuronal
```java
int inputSize = 5;              // Dimensiones del estado
int hiddenSize = 8;             // Neuronas capa oculta
int outputSize = 4;             // Acciones posibles
double weightInit = 0.1;        // Escala inicial de pesos
```

## 🚀 Compilación y Ejecución

### Requisitos
- **Java JDK 8+**
- **Librería JSON** (incluida en lib/)

### Comandos
```bash
# Compilar
javac -cp "lib/*" -d bin src/*.java

# Ejecutar
java -cp "bin:lib/*" Simulador
```

### En Windows
```cmd
# Compilar
javac -cp "lib\*" -d bin src\*.java

# Ejecutar
java -cp "bin;lib\*" Simulador
```

## 🐛 Problemas Conocidos

1. **Algoritmo de aprendizaje**: No usa backpropagation proper
2. **Normalización**: Los estados no están completamente normalizados
3. **Exploración**: Epsilon decay muy lento para 10,000 episodios
4. **Memoria**: No se almacenan experiencias para replay training

## 🔄 Mejoras Futuras

## 👥 Autores

- **Santiago** - Desarrollo principal

## 📅 Fecha de Creación

Marzo 2026 - Versión 1.0
