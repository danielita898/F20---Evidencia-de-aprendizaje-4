# Evidencia de Aprendizaje - Unidad 3
Proyecto de ejemplo creado por un estudiante principiante.

## Contexto
Se simula una pequeña librería digital que permite:
- Registrar productos (libros, revistas).
- Registrar clientes.
- Crear pedidos que contienen varios productos.

## Qué implementa (resumen)
- 3+ clases principales: Product, Customer (User), Order.
- Herencia: Customer extiende User.
- Composición: Order contiene varios Product.
- Patrones: Singleton (SystemManager) y Factory Method (ProductFactory).
- Streams y lambdas para reportes: filter(), map(), collect(), mapToDouble().
- Manejo de errores con try-catch-finally y una excepción personalizada (InvalidDataException).
- Código documentado con comentarios sencillos.

## Estructura del proyecto
```
EvidenciaUnidad3/
  └─ src/
     └─ com/evidencia/unidad3/
        ├─ Main.java
        ├─ factory/ProductFactory.java
        ├─ singleton/SystemManager.java
        ├─ exceptions/InvalidDataException.java
        └─ models/
           ├─ Product.java
           ├─ User.java
           ├─ Customer.java
           └─ Order.java
```

## Cómo compilar y ejecutar (Linux / macOS)
1. Abre la terminal y sitúate en la carpeta `EvidenciaUnidad3`.
2. Compila:
   ```bash
   find src -name "*.java" > sources.txt
   javac -d out @sources.txt
   ```
3. Ejecuta:
   ```bash
   java -cp out com.evidencia.unidad3.Main
   ```

## Cómo compilar y ejecutar (Windows PowerShell)
1. Abre PowerShell en la carpeta `EvidenciaUnidad3`.
2. Compila:
   ```powershell
   Get-ChildItem -Recurse -Filter *.java | ForEach-Object { $_.FullName } | Out-File sources.txt -Encoding ascii
   javac -d out @sources.txt
   ```
3. Ejecuta:
   ```powershell
   java -cp out com.evidencia.unidad3.Main
   ```

## Video de sustentación (sugerencia de guion)
Duración aproximada: 6-8 minutos
- 0:00-0:30 Presentación personal y contexto del proyecto.
- 0:30-2:00 Explicación de las clases y relaciones (User, Customer, Product, Order).
- 2:00-3:00 Patrones implementados: Singleton (para administrar datos) y Factory (para crear productos).
- 3:00-4:00 Demostración de Streams y uso de filter/map/collect.
- 4:00-5:00 Ejemplo de validaciones y manejo de errores (try-catch).
- 5:00-6:00 Conclusión y cómo ejecutar el proyecto.

## Nota
El proyecto está pensado para usarse como evidencia: está comentado de forma sencilla y listo para ejecutar.
