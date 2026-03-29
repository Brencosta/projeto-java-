public class Jogador {
    private String nome;
    public void  participantes(int n){
        this.nome = "pedro";

        System.out.println("jogador criado" + n);
    }
    // metodo get serve para exibir valores.
    public String getNome(){
        return this.nome;
    }
    // metodo set serve paea alterar o valor private.
    // this serve exclusivamente para refernciar esse atributo public or private a um parametro da função.
    public void setNome(String nome) {
        this.nome = nome;
    }
}