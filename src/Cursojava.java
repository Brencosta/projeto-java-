public class Cursojava {
    public static void main(String[] args) {



        carro c1 = new carro("Carro 1", 1000); // so inicio aqui, pois criei um construtor.
        carro c2 = new carro("Carro 2", 800);
        carro c3 = new carro("Carro 3", 500);

        System.out.println("=== CARRO 1 ===");
        c1.info();

        System.out.println("=== CARRO 2 ===");
        c2.info();

        System.out.println("=== CARRO 3 ===");
        c3.info();

        // testando ações
        c1.atirar();
        c2.atirar();

        System.out.println("=== APÓS ATIRAR ===");
        c1.info();
        c2.info();


    }
}