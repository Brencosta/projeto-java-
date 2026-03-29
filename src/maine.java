public class maine {
    public static void main(String[] args) {
        Testes testes = new Testes(7);
  testes.adicionar(7);
  testes.adicionar(9);
        testes.adicionar(10);
        testes.adicionar(11);

  System.out.println(testes.exibir());

  System.out.println(testes.buscar(40));
  System.out.println(testes.buscar(7));
  System.out.println(testes.buscar(11));
    }
}