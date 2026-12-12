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
- `Main` crea una persona de ejemplo, fija la fecha de consulta y muestra
  los datos y la edad en la consola.

## Verificación manual

La fecha de nacimiento de Ana es el 15 de diciembre de 2004.
Al consultar su edad el 12 de diciembre de 2026, el programa muestra:

```text
Nombre: Ana
Fecha de nacimiento: 2004-12-15
Edad: 21 años
```

Comprobé en el depurador que la variable `age` vale `21`. Después renombré
el método `age` a `ageOn` mediante **Refactor → Rename** y volví a ejecutar
para comprobar que el resultado seguía siendo el mismo. También ejecuté
el programa desde una copia recién clonada de GitHub.

## Atajos y flujo de Git

- `F8` ejecuta la línea actual cuando el depurador está pausado.
  En mi portátil lo uso con `Fn + F8`.
- `Ctrl + K` abre el panel para revisar los archivos y preparar el commit.
- `Ctrl + Shift + K` abre la ventana para subir los commits a GitHub.

Preparé la estructura inicial, implementé las clases en `develop` e integré
los cambios en `main`. La rama `main` contiene la versión ejecutable del proyecto.

## Vídeo explicativo

[Ver la defensa de la Kata 1]( https://youtu.be/udLkbmrT1Gg )