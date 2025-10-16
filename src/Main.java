import java.util.Scanner;
public class Main {
    public static void main(String[] args) {
        Scanner scan = new Scanner(System.in);
        int numeroEj = 0;
        do {
            System.out.println("Elije el ejercicio del 1 al 9 que quieras revisar:");
            try {
                numeroEj = scan.nextInt();
                switch (numeroEj) {
                    case 1 -> ejercicio1();
                    case 2 -> ejercicio2();
                    case 3 -> ejercicio3();
                    case 4 -> ejercicio4();
                    case 5 -> ejercicio5();
                    case 6 -> ejercicio6();
                    case 7 -> ejercicio7();
                    case 8 -> ejercicio8();
                    case 9 -> ejercicio9();
                    case 0 -> System.out.println("Saliendo del programa");
                    default -> System.out.println("Hubo un error intentalo de nuevo");
                }
            } catch (Exception e) {
                System.out.println(numeroEj+ "no era un numero valido, vuelve a elegir porfavor");
                scan.nextLine();
                numeroEj = -1;
            }
        }while(numeroEj !=0);



    }

    /*Ejercicio 1*/
    public static void ejercicio1(){
        int a = 2;
        int b = 1;
        System.out.println("La suma de "+a+" y "+b+" es = "+(a+b));
        System.out.println("La resta de "+a+" y "+b+" es = "+(a-b));
        System.out.println("La multiplicacion de "+a+" y "+b+" es = "+(a*b));
        System.out.println("La división de "+a+" y "+b+" es = "+(a/b));
    }
    /*Ejercicio 2*/
    public static void ejercicio2(){
        Scanner scan = new Scanner(System.in);
        int a;
        int b;
        System.out.println("Elige un numero: ");
        a = scan.nextInt();
        System.out.println("Elige otro numero: ");
        b = scan.nextInt();

        if (a<b){
            System.out.println(a+" Es menor que "+b);
        }else if (a>b){
            System.out.println(a+" Es mayor que "+b);
        }else {
            System.out.println("Son el mismo numero a= "+a+" b= "+b);
        }

    }

    /*Ejercicio 3*/
    public static void ejercicio3(){
        Scanner scan = new Scanner(System.in);
        String nombre;
        System.out.println("introduce tu nombre:");
        nombre = scan.nextLine();
        System.out.println("“Bienvenido a la clase de Ciberseguridad, "+nombre);
    }
    public static void ejercicio4(){
        int i = 1;
        while (i<=100){
            System.out.println(i);
            i++;
        }
    }
    public static void ejercicio5(){
        for (int i = 1; i<=100; i++){
            System.out.println(i);
        }
    }
    public static void ejercicio6(){
        Scanner scan = new Scanner(System.in);
        int numero;
        do {
            System.out.println("Introduce un numero:");
            numero= scan.nextInt();


        }while (numero<=0);
        System.out.println("Tu numero mayor que 0 es : "+numero);
    }
    public static void ejercicio7(){
        Scanner scan = new Scanner(System.in);
        String intento;
        String contraseña= "1234";
        int intentos = 3;
        do {
            System.out.println("Introduce la contraseña: ");
            intento= scan.nextLine();
            if (intento.equals(contraseña)){
                System.out.println("Enhorabuena");
                break;
            }else {
                intentos--;
                System.out.println("Te quedan "+intentos+" intentos");
            }

        }while (intentos>0);

    }
    public static void ejercicio8(){
        Scanner scan = new Scanner(System.in);
        System.out.println("Escribe un dia de la semana: ");
        String dia = scan.nextLine();
        switch (dia){
            case "lunes","martes","miercoles","jueves","viernes"-> System.out.println("Dia laboral ;(");
            case "sabado","domingo" -> System.out.println("Dia no laboral :D");
        }
    }
    public static void ejercicio9(){
        Scanner scan = new Scanner(System.in);
        String frase;
        System.out.println("Escribe una frase para contar sus espacios:");
        frase= scan.nextLine();
        int espacios = 0;
        for (int i =0;i<frase.length();i++){
            if (frase.charAt(i)== ' '){
                espacios++;
            }
        }
        System.out.println("Numero de espacios: "+espacios);
    }
}