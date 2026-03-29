import java.util.Scanner;
import java.util.Locale;

public class calculadora {
    static public void main (String[]args) {



        boolean continuar = true;

        while (continuar) {

            Scanner entrada = new Scanner(System.in).useLocale(Locale.US); // spo para n usar virgula no double e usar ponto

            numero n1 = new numero();
            numero n2 = new numero();
            numero res = new numero();
            numero sinal = new numero();
            System.out.println("digite um valor 1: ");
            n1.setNum(entrada.nextDouble());
            System.out.println("digite o valor 2: ");
            n2.setNum(entrada.nextDouble());
            entrada.nextLine();
            System.out.println("digite a operação: ");
            sinal.setOp(entrada.next());


            if (sinal.getOp().equals("+")) {
                res.setNum(n1.getNum() + n2.getNum());
                System.out.println("A soma é  " + res.getNum());
            } else if (sinal.getOp().equals("/")) {
                res.setNum(n1.getNum() / n2.getNum());
                System.out.println("A divisao é  " + res.getNum());

            } else if (sinal.getOp().equals("*")) {
                res.setNum(n1.getNum() * n2.getNum());
                System.out.println("A multiplicação é  " + res.getNum());
            } else if (sinal.getOp().equals("-")) {
                res.setNum(n1.getNum() - n2.getNum());
                System.out.println("A subtração é  " + res.getNum());

            }else if (sinal.getOp().equals("^")) {
                res.setNum(Math.pow(n1.getNum(), n2.getNum()));
                System.out.println("O resultado da potência é: " + res.getNum());
            } else if (sinal.getOp().equals("sin")) {
                res.setNum(Math.sin(Math.toRadians(n1.getNum())));
                System.out.println("o seno é " + res.getNum());

            } else {
                System.out.println("digite algo valido");
            }


            System.out.println("Deseja fazer outra conta? (s/n)");
            String resposta = entrada.next();
            if (resposta.equalsIgnoreCase("n")) {
                continuar = false;
                System.out.println("Calculadora encerrada!");
            }
        }








    }
}
