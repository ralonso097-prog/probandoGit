import java.util.Scanner;

public class App {
    public static void main(String[] args) throws Exception {
        Scanner scanner = new Scanner(System.in);

        System.out.println("Bienvenido a la maquina exprendedora de bebidas");
        System.out.println("Elige una opcion de las siguientes:");
        System.out.println("1 - Cafe");
        System.out.println("2 - Mate");
        System.out.println("3 - Gaseosa");
        System.out.println("4 - Vino");
        int opcion = scanner.nextInt();

        switch (opcion) {
            case 1:
                System.out.println("Cafe! Buenisima eleccion, de paso combina con el curso de Java que estoy cursando");

                break;

            case 2:
                System.out.println("Mate! Debes de ser argentino o uruguasho, buena eleccion!");
                break;

            case 3:
            System.out.println("Alto en Azucar, tomar con moderacion");
                break;
            case 4:
            System.out.println("Prohibida la venta a menores, si toma no maneje");
                break;
            default:
            System.out.println("Eleccion invalida, terminando programa");
                break;
        }
        if(opcion <=4 & opcion>=1){
            System.out.println("Disfrute su bebida");
        }
        System.out.println("Fin de la ejecucion");
        scanner.close();
    }
}