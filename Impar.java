import java.util.Scanner;
public class Impar{
    public static void main (String[] args){
        int i=1;
        Scanner entrada = new Scanner(System.in);
        System.out.println("""
                \n\tEste programa imprime los numeros impares
                \tutilizando ciclo Do-While
                """);
        System.out.print("\t¿Hasta que numero quieres imprimir? ");
        int numero = entrada.nextInt();
        do{
            if(!(i%2==0)){
                System.out.print("\t" + i);
            }
            i++;
        }while(i<=numero);
    }
}