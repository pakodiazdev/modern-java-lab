
<- [README.md](../../../README.md) 

# Lambdas


A lambda expression provides a way to implement an interface with only one abstract method, also known as a Single Abstract Method (SAM) Interface  without needing to build an anonymous class instance.

Interface SAM

```java
public interface Messenger {
    void say(String msj);
}

```


Before: Java 8:
```java
Messenger messenger = new Messenger() {
    @Override
    public void say(String msj) {
        System.out.println(msj);
    }
};
messenger.say("Hola mundo desde Java 7");

```

Since Java 8:

```java
Messenger messenger = x -> System.out.println(x);
messenger.say("Hola mundo desde Lambda Java +8");
```

Variant:

```java
    () -> expression;

    param -> expression;
    
    (param1, param2) -> expression;
    
    param -> {
        statement1;
        statement2:
    } 

    (param1, param2) -> {
        statement1;
        statement2:
    } 

    () -> {
        statement1;
        statement2;
    } 

```
 
Example  
- [Example_01Lambda.java](Example_01Lambda.java)

Execise  
- [Exercise01_LambdaExpressions.java](Exercise01_LambdaExpressions.java) 

<- [README.md](../../../README.md) 