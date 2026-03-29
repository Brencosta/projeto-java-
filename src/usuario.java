public class usuario {
   private String nome;
   private boolean ligado;
   private boolean destruido;
   private int blindagem;
   private boolean armamento;
   public usuario (String nome){ // construtor
      this.nome = nome;
      this.ligado = false;
      this.destruido = false;
      this.blindagem= 0;
      this.armamento = false;


   }

   public String getNome() {
      return nome;
   }
   public boolean getligado(){
      return ligado;
   }

   public void setLigado(boolean ligado) {
      this.ligado = ligado;
   }

   public void setBlindagem(int blindagem) {
      this.blindagem = blindagem;
   }

   public void setArmamento(boolean armamento) {
      this.armamento = armamento;
   }
   public boolean getdestruido(){
      return destruido;
   }

   public void Sofrerdano(int dano){
      this.blindagem =- dano;
      if (this.blindagem <=0){
         this.blindagem=0;
         this.ligado = false;
         this.destruido = true;
      }


   }
   public void info(){
      System.out.println(this.nome);
      System.out.println(this.ligado);
      System.out.println(this.destruido);
      System.out.println(this.armamento);
   }
}
