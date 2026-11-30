# Ejercicios Métodos (I)
 
**Institución:** La Salle Gràcia 
**Ciclo:** CFGS Desarrollo de Aplicaciones Web (DAW)
**Módulo:** M03 – Programación
**Unidad formativa:** Diseño modular y métodos
**Autor/a:** Sergi Cruceta
**Fecha de entrega:** Inicio: Lunes 30 de Noviembre de 2026
 
---
 
## 1. Descripción del proyecto
 
Este proyecto contiene la resolución de los seis ejercicios de la hoja «Ejercicios Métodos (I)» del módulo de Programación. El objetivo común de todos ellos es practicar la programación modular, es decir, dividir un problema grande en subproblemas más pequeños y resolver cada uno con un método independiente. Esta técnica, conocida como diseño descendente o top-down, hace que el código sea más fácil de entender, de modificar, de mantener y de reutilizar.
 
Siguiendo lo que exige el enunciado, todos los datos se introducen por teclado y se validan antes de ejecutar ningún método de cálculo. Un dato incorrecto nunca provoca que el programa se detenga con un error: el programa explica qué ha fallado y vuelve a pedir el dato.
 
## 2. Estructura de archivos
 
El proyecto se compone de siete archivos Java que deben estar todos en la misma carpeta. Seis de ellos corresponden a un ejercicio cada uno (`Ejercicio1.java` hasta `Ejercicio6.java`). El séptimo, `Teclado.java`, es una clase auxiliar con métodos estáticos que leen y validan los datos del usuario. Se creó una sola vez para no repetir el mismo código de validación en los seis programas, aplicando así la idea de reutilizar código que se explica en la teoría de métodos.
 
```
proyecto/
├── README.md
├── Teclado.java
├── Ejercicio1.java
├── Ejercicio2.java
├── Ejercicio3.java
├── Ejercicio4.java
├── Ejercicio5.java
└── Ejercicio6.java
```
 
## 3. Requisitos
 
Para compilar y ejecutar el proyecto hace falta tener instalado el JDK de Java (versión 8 o superior) y una terminal. También se puede abrir la carpeta en cualquier entorno de desarrollo como IntelliJ IDEA, Eclipse o NetBeans.
 
## 4. Compilación y ejecución
 
Desde una terminal situada en la carpeta del proyecto, primero se compilan todos los archivos a la vez y después se ejecuta el ejercicio que se quiera probar.
 
```
javac *.java
java Ejercicio1
```
 
Para probar otro ejercicio basta con cambiar el número, por ejemplo `java Ejercicio4`.
 
Una nota práctica: en un ordenador configurado en español, Java espera la coma como separador decimal (por ejemplo `3,5`). Si en tu equipo funciona con punto, no hay que cambiar nada.
 
## 5. Descripción de los ejercicios
 
### Ejercicio 1: par o impar
 
El usuario introduce un número entero y el programa le indica si es par o impar. La decisión la toma el método `esPar(int numero)`, que devuelve un valor `boolean`. Un número es par cuando el resto de dividirlo entre 2 es cero. El método no imprime nada: solo responde, y el método `inicio()` decide qué mensaje mostrar.
 
### Ejercicio 2: aciertos en la primitiva
 
El usuario introduce seis números entre 0 y 49, sin repetir, y el ordenador genera de forma aleatoria otros seis números con las mismas condiciones. El programa muestra ambos vectores y el número de aciertos. El problema se divide en cuatro métodos: `pedirApuesta()` y `generarSorteo()` rellenan los vectores, `contiene()` comprueba si un número ya está en un vector, y `contarAciertos(int[] apuesta, int[] sorteo)` es el método que pide el enunciado y devuelve cuántos números coinciden.
 
### Ejercicio 3: calculadora con menú
 
El programa pide dos valores y muestra un menú con cinco opciones: suma, resta, producto, división y exponencial. Tras elegir una opción se muestra el resultado. Como indica el enunciado, hay un método por opción (`suma`, `resta`, `producto`, `division` y `exponencial`). Existe una validación especial para la división: si el segundo valor es cero, el programa avisa del error y no llega a llamar al método. La exponencial utiliza `Math.pow`.
 
### Ejercicio 4: bonificación del vendedor
 
El método `calcula_bonificacion(double venta)` recibe el importe de una venta y devuelve la comisión total, que es una bonificación fija más un porcentaje de la venta. Si la venta es menor que 20.000, la comisión es 7.000 más el 2 %. Si está entre 20.000 y 50.000, ambos incluidos, es 15.000 más el 3 %. Si es mayor que 50.000, es 20.000 más el 12 %. El nombre del método respeta literalmente el del enunciado, aunque la convención habitual de Java sería `calculaBonificacion`.
 
### Ejercicio 5: conversión entre Celsius y Fahrenheit
 
Se implementan dos métodos, `celsiusAFahrenheit(double celsius)` y `fahrenheitACelsius(double fahrenheit)`, que aplican las fórmulas del enunciado. Se escribe `9.0 / 5` y `5.0 / 9` con decimales para evitar la división entera de Java, que daría un resultado incorrecto. Como validación adicional, el programa no acepta temperaturas por debajo del cero absoluto (−273,15 °C o −459,67 °F).
 
### Ejercicio 6: área o volumen de un cilindro
 
El método `calculaCilindro(char tipo, double radio, double altura)` calcula y muestra por pantalla el área o el volumen de un cilindro. El carácter `'a'` indica área y `'v'` indica volumen. Las fórmulas utilizadas son V = π · r² · h para el volumen y A = 2 · π · r · (r + h) para el área. Se valida que el carácter sea `a` o `v` y que el radio y la altura sean mayores que cero.
 
## 6. Conceptos de la teoría aplicados
 
En los seis programas se ha seguido siempre la misma estructura: el método `main` crea un objeto de la propia clase y llama a `inicio()`, que contiene el flujo principal y delega el trabajo en otros métodos. Los métodos que calculan algo devuelven el resultado con `return` y un tipo de retorno adecuado, mientras que los que solo muestran información son `void`. Los parámetros y las variables locales no comparten nombre dentro de un mismo método, para evitar errores de compilación relacionados con el alcance de las variables.
 
## 7. Convenciones de código
 
El código sigue las convenciones de nombres explicadas en clase. Las variables y los métodos usan lowerCamelCase y los métodos empiezan por un verbo. Las clases usan UpperCamelCase. Las constantes se escriben en mayúsculas separando las palabras con guion bajo, como `CERO_ABSOLUTO_C`. Los métodos son pequeños y hacen una sola cosa. Cada método está documentado con comentarios Javadoc que incluyen la descripción general, las etiquetas `@param` para cada parámetro y `@return` para el valor devuelto.
 
## 8. Ejemplos de ejecución
 
**Ejercicio 1**
```
Introduce un número entero: 7
El número 7 es impar.
```
 
**Ejercicio 4**
```
Introduce el importe de la venta: 30000
La comisión del vendedor es: 15900.0
```
 
**Ejercicio 5**
```
1. Celsius a Fahrenheit
2. Fahrenheit a Celsius
Elige una opción (1-2): 1
Temperatura en °C: 100
100.0 °C = 212.0 °F
```
 
**Ejercicio 6**
```
¿Qué quieres calcular? 'a' (área) o 'v' (volumen): v
Introduce el radio: 2
Introduce la altura: 5
El volumen del cilindro es: 62.83185307179586
```
 
## 9. Autoría
 
Trabajo realizado por [tu nombre] como parte del módulo M03 – Programación del CFGS de Desarrollo de Aplicaciones Web en La Salle Gràcia.
 
