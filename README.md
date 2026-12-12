# Kata 1 · IntelliJ IDEA

Microproyecto para practicar Java, Maven y el flujo de trabajo con Git.
La aplicación calcula la edad de una persona en una fecha concreta.

## Entorno

- Java 21
- Maven
- IntelliJ IDEA

## Cómo compilar y ejecutar

En IntelliJ IDEA, abre el `pom.xml` como proyecto y selecciona el JDK 21.
Abre `Main.java` y pulsa el triángulo verde junto al método `main`.

También puedes compilar y ejecutar desde la raíz del proyecto:

```text
mvn package
java -cp target/classes software.ulpgc.kata1.Main
```

## Clases principales

- `Person` guarda el nombre y la fecha de nacimiento. El método `ageOn`
  calcula los años completos en la fecha indicada usando `Period.between`.
- `Main` crea una persona de ejemplo, consulta su edad en dos fechas
  y muestra los resultados en la consola.

## Verificación manual

Ana nació el 15 de diciembre de 2004. El programa calcula su edad el 12
de diciembre de 2026 y vuelve a calcularla el día de su cumpleaños.

```text
Nombre: Ana
Fecha de nacimiento: 2004-12-15
Fecha de consulta: 2026-12-12
Edad: 21 años
Edad el día del cumpleaños: 22 años
```

En la primera repetición usé un punto de interrupción para comprobar que
`age` valía `21` antes de imprimir el resultado. También comprobé que la
versión publicada se ejecutaba desde una copia recién clonada de GitHub.

## Repeticiones

- **Día 1.** Implementé `Person` y `Main`, ejecuté el cálculo con una fecha
  fija y comprobé el resultado de 21 años con el depurador. En el vídeo
  muestro también cómo renombré el método con **Refactor → Rename**.
- **Día 2.** Añadí una segunda consulta para comparar la edad antes del
  cumpleaños y el mismo día del cumpleaños. Verifiqué en consola los
  resultados de 21 y 22 años.
- **Día 3.** Añadí la opción de pasar la fecha de consulta al ejecutar `Main`
  en formato `AAAA-MM-DD`. Comprobé que sin argumentos salen 21 años
  y que con `2026-12-15` salen 22 años.

## Atajos y flujo de Git

- `F8` ejecuta la línea actual cuando el depurador está pausado.
  En mi portátil uso `Fn + F8`.
- `Ctrl + K` abre el panel para revisar los archivos y preparar el commit.
- `Ctrl + Shift + K` abre la ventana para subir los commits a GitHub.

El trabajo se hace en `develop` y se integra en `main`, donde queda la
versión ejecutable. Para verificarla fuera del proyecto original, cloné
el repositorio en una carpeta nueva, abrí el `pom.xml` y ejecuté `Main`.

## Vídeo explicativo

[Ver la defensa de la Kata 1](https://youtu.be/udLkbmrT1Gg)