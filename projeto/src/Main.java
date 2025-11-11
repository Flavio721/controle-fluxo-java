import java.util.Scanner;
public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.println("Digite o primeiro parâmetro: ");
        int numero1 = scanner.nextInt();

        System.out.println("Digite o segundo parâmetro: ");
        int numero2 = scanner.nextInt();

        try {
            contar(numero1, numero2);
        }
        catch (ParametrosInvalidosException e){
            throw new RuntimeException(e);
        }
    }
    static void contar(int n1, int n2) throws ParametrosInvalidosException{
        int max = n2 - n1;
        if(n1 >= n2){
            throw new ParametrosInvalidosException("O segundo parâmetro deve ser maior que o primeiro!");
        }
        else{
            for(int c = 0; c <= max; c++){
                System.out.println(c);
            }
        }
    }
}
class ParametrosInvalidosException extends Exception{
    public ParametrosInvalidosException(String mensagem){
        super(mensagem);
    }
}