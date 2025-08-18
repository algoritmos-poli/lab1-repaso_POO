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
* Hay un constructor parametrizado con tres argumentos. Este asigna dichos valores a los atributos correspondientes y luego llama al método `setCaffeineLevel()`. Esto asegura que el nivel de cafeína se establezca según el tueste elegido.

> **Recuerde**
> * Los métodos se pueden llamar dentro de otros métodos. 
> * Un constructor también es un método, ¡aunque es un poco especial! 
> * El método `setCaffeineLevel()` comprueba el valor del atributo roast usando una declaración `if-else if` y asigna el valor apropiado al atributo caffeineLevel.
> * Los métodos `grindBeans()` y `brewCoffee()` simulan la preparación del café, y el método `printInfo()` está definido para imprimir el nombre, el tueste y el nivel de cafeína del café de manera formateada.

### Tarea 2 - ¡Crea la subclase `Espresso` y prepara una taza virtual!

Despues de analizar y entender la clase `Coffee`, el siguiente paso consiste crear subclases para tipos de café específicos. Estas subclases deben heredar los atributos y métodos de la clase `Coffee` y tener sus propios detalles únicos.

#### Paso 1: Crear la subclase `Espresso`

El espresso es un shot de café concentrado que se prepara forzando agua caliente a través de granos finamente molidos a alta presión. Y se sirve en porciones individuales llamadas *shots*. Debes representar esto como un atributo de la clase Espresso.

**¡Es hora de empezar a programar!**

- [ ] **TODO 1**: Crea una nueva clase llamada `Espresso`.
- [ ] **TODO 2**: Haz que `Espresso` herede de la clase Coffee usando la palabra clave extends.
- [ ] **TODO 3**: Agrega un atributo de tipo `int` llamado `numberOfShots` para almacenar el número de porciones de este espresso.
- [ ] **TODO 4**: Crea un constructor parametrizado con cuatro argumentos: `name`, `roast`, `price` y `numberOfShots`.
- [ ] **TODO 5**: Usa `super` para llamar al constructor de la clase `Coffee` y establecer el nombre (`name`), el tueste (`roast`) y el precio (`price`).
- [ ] **TODO 6**: Inicializa `numberOfShots` usando this.
- [ ] **TODO 7**: Define un nuevo método llamado `printEspressoDetails()` dentro de la clase `Espresso`. Este método debe imprimir un mensaje sobre el número de porciones que el usuario ordena, el costo por porción y su cuenta total. 
  - Por ejemplo: `"You asked for 3 servings! Every serving of Espresso costs 2.5$. Your total bill is 7.5$"`.

Aquí tiene el esqueleto del código para la clase con comentarios para guiarte:

```java
// TODO 2: inherit from Coffee using the extends keyword
public class Espresso {


    // TODO 3: declare an attribute to store the number of shots (int)
   
    // TODO 4: constructor to initialize all attributes
    public Espresso(String name, String roast, double price, int numberOfShots) {
        // TODO 5: use super to call the Coffee constructor


        // TODO 6: initialize numberOfShots using this
    }


    // TODO 7: define a method to print a message about the number of servings, cost per serving, and total bill
}
```

#### Paso 2: Usa la clase `CoffeeMachine` para preparar un espresso virtual

Abre la clase CoffeeMachine proporcionada y completa las siguientes tareas mencionadas como comentarios TODO dentro del método main().

**¡Es hora de empezar a programar!**
- [ ] **TODO 8**: Crea un objeto de la clase Espresso usando el constructor parametrizado. Utiliza las variables ya declaradas como argumentos (en el orden correcto).
   - Por ejemplo:
     
     ```java
     Espresso myEspresso = new Espresso(espressoName, espressoRoast, espressoPrice, numberOfShots);
     ```
- [ ] **TODO 9**: Llama al método ```grindBeans()``` en tu objeto Espresso usando el operador punto.
- [ ] **TODO 10**: Llama al método ```brewCoffee()``` en tu objeto Espresso usando el operador punto.
- [ ] **TODO 11**: Llama al método ```printInfo()``` en tu objeto Espresso usando el operador punto.
- [ ] **TODO 12**: Llama al método ```printEspressoDetails()``` en tu objeto Espresso usando el operador punto.

#### Pause y comprueba

Antes de pasar a la siguiente tarea, asegúrese de que su código compile correctamente.

Para ello, ejecute el código usando el IDE. Hasta ahora, solo ha creado la clase `Espresso` y su objeto. Puede probar su clase Espresso ejecutando `CoffeeMachine` y seleccionando la opción de Espresso.

¿Puede crear un objeto `Espresso` con diferentes tuestes y número de shots?

¿El resultado de `printEspressoDetails()` refleja con precisión el costo por porción y la cuenta total?

Asegúrese de probar todas las opciones de espresso, como elegir diferentes tuestes y el número de porciones.


