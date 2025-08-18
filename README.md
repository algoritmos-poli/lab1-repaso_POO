# Laboratorio 1

## Introducción

Imagine que usted es un desarrollador de software contratado por una empresa para trabajar en un proyecto de máquina de café virtual. Como miembro del equipo, tu tarea es desarrollar un sistema que permita a la aplicación preparar varios tipos de café. La máquina necesita simular la preparación de diferentes bebidas de café, como espresso y latte, cada una con características únicas. La máquina debe reconocer las diferentes bebidas de café como objetos heredados de una superclase Coffee.


## Objetivo

> Diseñar e implementar una jerarquía de café utilizando la herencia para representar diferentes bebidas de café (Latte, Espresso), capturando al mismo tiempo los atributos y funcionalidades compartidas.

## Instrucciones

### El plan

Construir las clases para varias bebidas de café utilizando la herencia siguiendo el siguiente plan:
* **Clases iniciales**: Hay dos clases en el código de inicio:
  * La clase `Coffee`, con algunos métodos básicos para los atributos comunes del café.
  * La clase `CoffeeMachine` que contiene el método `main()` el cual proporciona un menú para que los usuarios elijan la bebida que deseen. Basado en la bebida seleccionada (Espresso o Latte), el usuario proporciona más información sobre su pedido de café. Este método se puede usar para crear los objetos de tus clases y llamar a los métodos respectivos para ver si tu código funciona como se espera.
* **Creación de subclases**: Crea subclases, como `Espresso` y `Latte`, que heredarán de la clase `Coffee`. Estas subclases definen funcionalidades y detalles específicos únicos para cada tipo de bebida.
* **Explorando la reutilización**: Explore cómo los métodos heredados de la clase `Coffee` se pueden usar de manera consistente para diferentes objetos de café.

### Tarea 1 -  Explorar la clase `Coffee` en el código de inicio

Examine la clase [`Coffee`](./src/Coffee.java) para entender cómo representa el café utilizando atributos como **nombre**, **tueste**, **nivel de cafeína** y **precio**. También explore cómo los métodos dentro de la clase establecen y utilizan estos atributos esto le dará una idea de la programación orientada a objetos en Java.

Para comenzar, dentro de la carpeta *src* y abra la clase `Coffee` que se proporciona.
* Observe que cuatro atributos definen a `Coffee`:
  * **`name`**: un `String` que representa, por ejemplo, "Espresso".
  * **`roast`**: un `String` que representa qué tan fuerte debe ser el café, por ejemplo, "medio".
  * **`caffeineLevelInMg`**: un `int` que almacena el nivel de cafeína en miligramos, pero su valor se calcula en función del tueste. Por ejemplo, si se selecciona un tueste medio, el nivel de cafeína sería de 50 mg.
  * **`price`**: un `double` que representa el precio del café en dólares (por ejemplo, 3.45).

Hay un constructor parametrizado con tres argumentos. Este asigna dichos valores a los atributos correspondientes y luego llama al método setCaffeineLevel(). Esto asegura que el nivel de cafeína se establezca según el tueste elegido.

Recuerda

Los métodos se pueden llamar dentro de otros métodos. ¡Después de todo, has estado llamando a todos tus métodos dentro del método main()!

Un constructor también es un método, ¡aunque es un poco especial! (para recordarlo, puedes consultar Constructores: Instanciando Objetos con Diferentes Estados).

El método setCaffeineLevel() comprueba el valor del atributo roast usando una declaración if-else if y asigna el valor apropiado al atributo caffeineLevel.

Los métodos grindBeans() y brewCoffee() simulan la preparación del café, y el método printInfo() está definido para imprimir el nombre, el tueste y el nivel de cafeína del café de manera formateada.