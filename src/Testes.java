public class Testes {

   private int [] idades;
   private int capaciddae;
   private int tamanho;
   private String resultado = "";
   public Testes(int tamanho){
       this.idades = new int[tamanho];
       this.capaciddae =0;
   }
  /* public void adicionar(int idade){  forma de adicionar que percorre
       for(int i=0; i< this.idades.length; i++){
           if(this.idades[i] == 0){  esse 0 representa espaços vazios.
               this.idades[i] = idade;
               break;

           }

       }
   }
   */
   public boolean adicionar(int idade){ // adiciona elemento no final sem percorrer-lo
       if (capaciddae < this.idades.length) {
           this.idades[capaciddae] = idade;
           capaciddae++;
           return true;

       } else{
           return false;
       }
   }
   public String exibir(){
       for (int i =0; i< this.idades.length; i++){
           resultado += this.idades[i];

       } return  resultado;
   }
   public boolean buscar(int idade){
       for (int i=0; i< this.capaciddae; i++){
           if(this.idades[i] == idade){
               return true;
           }

       }
       return false;
   }
}
