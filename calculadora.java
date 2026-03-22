import java.util.Scanner;
public class calculadora{
    public static void main(String[] args){

        Scanner sc = new Scanner(System.in);
        System.out.println("Bem vindo(a) a calculadora Mc&JM!!!");

        int num1;
        int num2;
        char operador;
        int resultado = 0;
        boolean operação = true;
        String repetir = "s";

        while(repetir.equals("s") || repetir.equals("S")){
        System.out.println("%n Digite o primeiro número: ");
        num1 = sc.nextInt();
        
        System.out.println("%n Digite o operador (+, -, *, /): ");
        operador = sc.next().charAt(0);

            
        System.out.println("%n Digite o segundo número: ");
        num2 = sc.nextInt();

        switch(operador){
            case '+' -> resultado = num1 + num2;
            case '-' -> resultado = num1 - num2;
            case '*' -> resultado = num1 * num2;
            case '/' -> resultado = num1 / num2;
        }

        System.out.printf("Resultado: " + resultado);
        System.out.println();
        System.out.println("Deseja fazer outra operação?: ");
        sc.nextLine();
        repetir = sc.next();
    
        }
        
        System.out.println("---Obrigado por usar nossa calculadora!---");
        
    }
}