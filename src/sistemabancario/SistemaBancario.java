package sistemabancario;
import java.util.Scanner;
public class SistemaBancario {
    public static void main(String[] args) {
       int option;
        Scanner scan = new Scanner(System.in);
        do{
            System.out.println("\t\tMenu de opções ");
            System.out.println("\t1.Ver o Menu ");
            System.out.println("\t2.Ler o Menu ");
            System.out.println("\t3.Repetir o Menu ");
            System.out.println("\t4.Tudo de Novo ");
            System.out.println("\t5.Favor inserir o dado novamente");
            System.out.println("\t0.Sair ");
            System.out.println("\nInsira sua opção ");
            option = scan.nextInt();
        }while(option != 0);
            System.out.println("Programa Finalizado");
    }
    
}
