import java.util.Scanner;

public class RomanoParaInt {
    
    // Método auxiliar para retornar o valor inteiro de cada símbolo romano
    private static int obterValorSimbulo(char simbolo) {
        switch (Character.toUpperCase(simbolo)) {
            case 'I': return 1;
            case 'V': return 5;
            case 'X': return 10;
            case 'L': return 50;
            case 'C': return 100;
            case 'D': return 500;
            case 'M': return 1000;
            default: return 0;
        }
    }

    // Implementação da lógica solicitada
    public static int AlgarismoRomanoParaInteiro(String s) {
        int total = 0;
        
        for (int i = 0; i < s.length(); i++) {
            int valorAtual = obterValorSimbulo(s.charAt(i));
            
            // Se houver um próximo caractere e o valor atual for menor que ele (Regra da Subtração)
            if (i < s.length() - 1 && valorAtual < obterValorSimbulo(s.charAt(i + 1))) {
                total -= valorAtual;
            } else {
                // Caso contrário, apenas soma (Regra da Adição normal)
                total += valorAtual;
            }
        }
        
        return total;
    }

    public static void main(String[] args) {
        // Passando argumento.
        if (args.length > 0) {
            String algarismos = String.join("", args);
            int valor = AlgarismoRomanoParaInteiro(algarismos);
            System.out.println(valor);
            return;
        }
        
        // Por pipe | ou interação com usuário.
        Scanner sc = new Scanner(System.in);
        System.out.print("Informe o algarismo: ");
        String algarismos = sc.nextLine();

        int valor = AlgarismoRomanoParaInteiro(algarismos);
        System.out.println(valor);
        
        sc.close();
    }
}