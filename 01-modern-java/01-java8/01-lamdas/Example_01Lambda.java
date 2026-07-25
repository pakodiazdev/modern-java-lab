

@FunctionalInterface
abstract interface Mensaje {
    public void mensaje (String msj);
}

class Example_01Lambda {
    public static void main(String[] args) {
        // Java 7
        Mensaje mensajeJ7 = new Mensaje() {
            @Override
            public void mensaje(String msj) {
                System.out.println(msj);
            }
        };
        mensajeJ7.mensaje("Hola mundo desde Java 7");

       // Lamda expression Java 8
       Mensaje lambdaJ8 = (x) -> System.out.println(x);
       lambdaJ8.mensaje("Hola mundo desde Lambda Java +8");
       
    }
}