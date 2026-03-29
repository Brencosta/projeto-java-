public class carro extends usuario{
    private final int armamento =100;
    private final int minimarmamento= 0;
    private int qtd;
    public carro(String nome, int blindagem){ // construtor da classe pai.
        super(nome);  // chama o construtor da classe pai/base. ( passando dentro o parametro que ele espera.)
         super.setArmamento(true);
         super.setBlindagem(1000);
         this.qtd =100;


    }
   public void setQtd(int qtd){
        this.qtd = qtd;
        if (this.qtd>armamento){
            this.qtd = armamento;
        }
        if (this.qtd<armamento){
            this.qtd = minimarmamento;
        }
   }
   public void setqtd(int qtd){
        this.qtd = qtd;
   }


    public void atirar() {
        if (this.qtd>0){
            this.qtd --; //(--) operador decremento, podendo ser this.qtd = qtd -1
        } else{
            System.out.println("sem armamento");
        }
    }
    public void info(){
        super.info();
        System.out.println( "Munição: " + this.qtd);

    }
}
