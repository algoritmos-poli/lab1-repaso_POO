# Laboratorio 1 - Repaso POO

## Introducción

Imagine que usted es un desarrollador de software contratado por una empresa para trabajar en un proyecto de máquina de café virtual. Como miembro del equipo, tu tarea es desarrollar un sistema que permita a la aplicación preparar varios tipos de café. La máquina necesita simular la preparación de diferentes bebidas de café, como espresso y latte, cada una con características únicas. La máquina debe reconocer las diferentes bebidas de café como objetos heredados de una superclase Coffee.


## Objetivo

> Diseñar e implementar una jerarquía de café utilizando la herencia para representar diferentes bebidas de café (Latte, Espresso), capturando al mismo tiempo los atributos y funcionalidades compartidas.

## Instrucciones

### El plan

Construir las clases para varias bebidas de café utilizando la herencia siguiendo el siguiente plan:
* **Clases iniciales**: Hay dos clases en el código de inicio:
  * La clase [`Coffee`](./src/Coffee.java), con algunos métodos básicos para los atributos comunes del café.
  * La clase [`CoffeeMachine`](./src/CoffeeMachine.java) que contiene el método `main()` el cual proporciona un menú para que los usuarios elijan la bebida que deseen. Basado en la bebida seleccionada (Espresso o Latte), el usuario proporciona más información sobre su pedido de café. Este método se puede usar para crear los objetos de tus clases y llamar a los métodos respectivos para ver si tu código funciona como se espera.
* **Creación de subclases**: Crea subclases, como `Espresso` y `Latte`, que heredarán de la clase `Coffee`. Estas subclases definen funcionalidades y detalles específicos únicos para cada tipo de bebida.
* **Explorando la reutilización**: Explore cómo los métodos heredados de la clase `Coffee` se pueden usar de manera consistente para diferentes objetos de café.

### Tarea 1 -  Explorar la clase `Coffee` en el código de inicio

Examine la clase `Coffee` para entender cómo representa el café utilizando atributos como **nombre**, **tueste**, **nivel de cafeína** y **precio**. También explore cómo los métodos dentro de la clase establecen y utilizan estos atributos esto le dará una idea de la programación orientada a objetos en Java.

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
  - Por ejemplo: `"You asked for 3 servings! Every serving of Espresso costs $2.5. Your total bill is $7.5"`.

Aquí tiene el esqueleto del código para la clase con comentarios para guiarlo:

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

#### Detengase un momento y compruebe

Antes de pasar a la siguiente tarea, asegúrese de que su código compile correctamente.

Para ello, ejecute el código usando el IDE. Hasta ahora, solo ha creado la clase `Espresso` y su objeto. Puede probar su clase Espresso ejecutando `CoffeeMachine` y seleccionando la opción de Espresso.

¿Puede crear un objeto `Espresso` con diferentes tuestes y número de shots?

¿El resultado de `printEspressoDetails()` refleja con precisión el costo por porción y la cuenta total?

Asegúrese de probar todas las opciones de espresso, como elegir diferentes tuestes y el número de porciones.

### Tarea 3 - ¡Crea la subclase `Latte` y prepara una taza virtual!

#### Paso 1: Crea la subclase `Latte`

Un latte es una bebida de café hecha con leche vaporizada, una capa de espuma de leche y, opcionalmente, saborizada con sirope (por ejemplo, vainilla o caramelo). Por lo tanto, el tipo de leche y el sabor del sirope son los atributos específicos que deben agregarse a tu clase Latte.

**¡Es hora de empezar a programar!**

- [ ] **TODO 13**: Crea una nueva clase llamada `Latte`.
- [ ] **TODO 14**: Haz que Latte herede de la clase `Coffee` usando la palabra clave `extends`.
- [ ] **TODO 15**: Agrega dos atributos de tipo `String` a esta clase:
  - `milkType` para almacenar el tipo de leche utilizada en el latte. Por ejemplo, "Leche entera" ("Whole milk"), "Leche descremada" ("Skimmed milk"), "Leche de avena" ("Oat milk") o "Leche de almendras" ("Almond milk").
  - `syrupFlavor` para representar el sabor del sirope que se agregará al latte. Por ejemplo, "Vainilla" (Vanilla), "Caramelo" ("Caramel"), "Avellana" ("Hazelnut") o "Ninguno" ("None") si no se usa sirope ("syrup").
- [ ] **TODO 16**: Crea un constructor parametrizado con cinco argumentos: `name`, `roast`, `price`, `milkType` y `syrupFlavor`.
- [ ] **TODO 17**: Usa super para llamar al constructor de la clase `Coffee` y establecer el nombre (`name`), el tueste (`roast`) y el precio (`price`).
- [ ] **TODO 18**: Inicializa `milkType` y `syrupFlavor` usando `this`.
- [ ] **TODO 19**: Define un nuevo método llamado `printLatteDetails()` dentro de la clase Latte. Este método imprime el tipo de leche y el sabor del sirope utilizados para preparar el latte, así como la cuenta total.
  - Por ejemplo: 
    
    ```java
    "Your latte has whole milk and hazelnut flavor. Your total bill is $3.5".
    ```

A continuación se muestra el esqueleto del código para la clase con comentarios para guiarlo:

```java

// TODO 14: inherit from Coffee using the extends keyword
public class Latte {


    // TODO 15: declare two attributes to store the milk type and syrup flavor (String)


    // TODO 16: constructor to initialize all attributes
    public Latte(String name, String roast, double price, String milkType, String syrupFlavor) {
        // TODO 17: use super to call the Coffee constructor


        // TODO 18: initialize milkType and syrupFlavor using this
    }


    // TODO 19: define a method to print the details of milk type and syrup flavor along with the total bill
}
```

#### Paso 2: Usa la clase `CoffeeMachine` para preparar un latte virtual

En la clase `CoffeeMachine` proporcionada, complete las siguientes tareas mencionadas como comentarios TODO dentro del método main().

***¡Es hora de empezar a programar!***

- [ ] **TODO 20**: Crea un objeto de la clase Latte usando el constructor parametrizado y pasa las variables ya declaradas como argumentos (en el orden preciso).
   * Por ejemplo:
  
     ```java
     Latte myLatte = new Latte(latteName, latteRoast, lattePrice, milkType, syrupFlavor);
     ```
- [ ] **TODO 21**: Llama al método `grindBeans()` en tu objeto `Latte` usando el operador punto.
- [ ] **TODO 22**: Llama al método `brewCoffee()` en tu objeto `Latte` usando el operador punto.
- [ ] **TODO 23**: Llama al método `printInfo()` en tu objeto `Latte` usando el operador punto.
- [ ] **TODO 24**: Llama al método `printLatteDetails()` en tu objeto `Latte` usando el operador punto.


#### Pause y compruebe

Antes de pasar a la siguiente tarea, asegúrese de que su código compile correctamente.

Para ello, ejecute el código usando el IDE. Ya que tiene listas las clases `Espresso` y `Latte` y sus objetos, pruebe la clase `Latte` ejecutando `CoffeeMachine` y seleccionando la opción de `Latte`.

¿Puede crear un objeto `Latte` con diferentes tuestes, tipos de leche y sabores de sirope?

¿El resultado de `printLatteDetails()` refleja con precisión el monto facturado?

Asegúrase de probar todas las opciones, como elegir diferentes tuestes, tipos de leche y sabores de sirope. Además, pruebe a decir "no" al sabor del sirope.

### Tarea 4 - Probar y confirmar la funcionalidad del proyecto

1. Ejecute el código usando el IDE. Si el programa es exitoso, debería funcionar de la siguiente manera:
   1. Debería mostrarse un menú desde el cual se puede seleccionar el tipo de café que se quiera preparar (Espresso o Latte) o salir de la máquina de café.
   2. Si no se elige salir, la máquina de café debería solicitar que haga más elecciones dependiendo de si se selecciona espresso o latte. Por ejemplo, seleccionar espresso debería solicitarte el tueste y el número de porciones.
   3. Una vez que haya ingresado toda la información sobre tu selección de café, recibirá la taza virtual y la cuenta.
   4. Observe que el menú vuelve a aparecer hasta que salga de la máquina.
2. Debes probar todas las opciones, incluida la de salir.
3. Tenga cuidado con los valores de prueba que ingrese. Por ejemplo:
   - Indicaciones que esperan un número como entrada, como `"Enter your choice (1, 2, or 3): "` o `"How many servings would you like? (a number please): "`.
     
     Si proporciona un `String` o cualquier otro tipo de valor, debería obtener un error y el programa debería detenerse porque Java espera un número como entrada y usted proporciono otra cosa.

   - Indicaciones que esperan un `String` como entrada, como `"What Roast would you like? (light, medium, dark): "`

     Si usted proporciona un entero o cualquier otro tipo de valor, el programa debería ejecutarse sin problemas (porque puedes almacenar cualquier valor dentro de las comillas dobles de un String), pero el resultado debería ser inesperado e incorrecto.

     Suponga que al pedir un espresso con tueste `"light"` y 2 porciones, esperarías que el resultado fuera:
     

     ```
     You ordered a Espresso with a light roast.
     The caffeine level in your coffee is 50 mg.
     You asked for 2 servings!
     Every serving of Espresso costs $2.5. Your total bill is $5.0.
     ```

     Por otro lado, si en lugar de ingresar "light" (claro) como entrada, ingresa un 1, el resultado sería:

     ```
     You ordered a Espresso with a 1 roast.
     The caffeine level in your coffee is 0 mg.
     You asked for 2 servings!
     Every serving of Espresso costs $2.5. Your total bill is $5.0.
     ```

     Observe que el tueste es 1 en lugar de "claro", y el nivel de cafeína es incorrecto pues es de "0 mg" cuando debería haber sido de "50 mg". Esto sucedió porque el nivel de cafeína depende del tueste, y el 1 no coincide con ninguno de los valores de tueste especificados en el método `setCaffeineLevel()`.
4. Compare el resultado del programa con los resultados esperados. A continuación se muestran algunos resultados esperados:
   - Seleccionando `Espresso` con tueste medio (`medium`) y 3 porciones:
     
     ```
     Welcome to the Coffee Machine!
     Select an option to continue:
     1. Espresso
     2. Latte
     3. Exit
     Enter your choice (1, 2, or 3): 1
     What Roast would you like? (light, medium, dark): medium
     How many servings would you like? (a number please): 3


     Grinding beans for Espresso...


     Brewing your favorite Espresso...


     You ordered a Espresso with a medium roast.
     The caffeine level in your coffee is 100 mg.
     You asked for 3 servings!
     Every serving of Espresso costs $2.5. Your total bill is $7.5.
     ```

   - Seleccionando `Latte` con tueste oscuro (`dark`), leche descremada (`skim milk`) y sirope de avellana (`hazelnut`):
     
     ```
     Welcome to the Coffee Machine!
     Select an option to continue:
     1. Espresso
     2. Latte
     3. Exit
     Enter your choice (1, 2, or 3): 2
     What Roast would you like? (light, medium, dark): medium
     What milk type would you like? (whole, skim, almond, oat): oat
     Would you like syrup? (yes/ no): no


     Grinding beans for Latte...


     Brewing your favorite Latte...


     You ordered a Latte with a medium roast.
     The caffeine level in your coffee is 100 mg.
     Your latte has oat milk and no flavor.
     Your total bill is 3.5$.
     ```

### Tarea 5 - Mejorar (opcional)

Cuando selecciona el tueste para el café, se podría ingresar cualquier cosa que no sea las opciones proporcionadas (incluso `"darker"` o `"lighter"` funcionarían), y el programa aun así se ejecuta, aunque el resultado es inesperado. Intente aplicar condiciones para controlar que la entrada se limite únicamente a los valores deseados.

De manera similar, cuando se selecciona el `milkType` (tipo de leche) y el `syrupFlavor` (sabor del sirope) para el Latte, se podría ingresar cualquier valor que no sea los proporcionados en los paréntesis de la indicación (por ejemplo, `"toned"` para el tipo de leche y `"banana"` para el sabor del sirope). Intenta aplicar condiciones que solo permitan los valores esperados como entrada.

## Conclusión

En este laboratorio, se exploro el concepto de herencia en Java en un escenario de máquina de café. Se Diseño e implemento una jerarquía de café en la que la superclase `Coffee` capturaba atributos comunes como `name`, `roast`, `caffeineLevel` y `price`, junto con funcionalidades como `grindBeans`, `brewCoffee` y `printInfo`. Subclases como `Espresso` y `Latte` heredaron estos atributos y métodos, mientras añadían sus propios detalles únicos como el número de shots para el Espresso y el tipo de leche y sabor del sirope para el Latte.

Al aprovechar la herencia, logras la reutilización y la mantenibilidad del código. En este caso, la clase Coffee sirvió como un plano, reduciendo la redundancia al crear subclases para tipos de café específicos.

## Nota importante

> Este laboratorio es una adaptación al español de la practica **Creating Multiples Classes** del curso **Introduction to Software Development** ([link](https://www.coursera.org/learn/introduction-to-software-development)).

## Referencias de utilidad

1. The Java™ Tutorials (https://docs.oracle.com/javase/tutorial/)
2. CS 61 series is an introduction to Computer Science (https://sp25.datastructur.es/)
3. Java Syntax (https://sp25.datastructur.es/homeworks/hw0/hw0a/)
4. Foundations of Software Engineering (https://ocw.mit.edu/courses/1-124j-foundations-of-software-engineering-fall-2000/pages/lecture-notes/programming_in_java/)
5. Learning Java (https://ocw.mit.edu/ans7870/6/6.005/s16/getting-started/java.html)
6. CS106A - Programming Methodology (https://see.stanford.edu/course/cs106a)
7. CS193J -- Programming in Java (https://web.stanford.edu/class/cs193j/)
8. COS 226 - Algorithms and Data Structures (https://www.cs.princeton.edu/courses/archive/spring21/cos226/)
9. COS 423 - Theory of Algorithms (https://www.cs.princeton.edu/courses/archive/spring18/cos423/)
10. Java in One Day (https://www.paradise.caltech.edu/~cook/Workshop/Java/Overview.html)
11. Java track: introduction (https://courses.cms.caltech.edu/cs11/material/java/mike/)
12. CS 1: Introduction to Computer Programming (https://cs1.caltech.codes/25sp/)

