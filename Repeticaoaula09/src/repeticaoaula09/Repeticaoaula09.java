
package repeticaoaula09;

public class Repeticaoaula09 {

    public static void main(String[] args) {
       /* int valor = 1;
        while (valor <= 100) {
            System.out.println("O valor atual é de " + valor);
            valor++;
       
        }*/
       /*int valor = 0;
       while (valor <= 10) {
        valor++;
        if (valor == 5){
        continue;
        
         System.out.println("O valor atual é de " + valor);*/
       int valor = 0;
       while(valor<= 10) {
           valor++;
           if (valor == 2 || valor == 4 || valor == 6) {
               continue;
           }
           if (valor == 8) {
               break;
           }
           System.out.println("O valor atual é de " + valor);
           
           }
           }
       }