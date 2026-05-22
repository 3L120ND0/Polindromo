
package palindromo;
import java.util.Scanner;

public class Palindromo {

   public static boolean esPalindromo(String texto){
       
       String limpio = texto.toLowerCase().replaceAll("\\s+", "");
       
       String invertido = new StringBuilder(limpio).reverse().toString();
       
       return limpio.equals(invertido);
   }
    public static void main(String[] args) {
      Scanner scanner = new Scanner(System.in);
      
      System.out.print("Ingrese una cadena de texto: ");
      String cadena = scanner.nextLine();
      
      if(esPalindromo(cadena)){
          System.out.println("Es un Palindromo");
      }else{
          System.out.print("No es Palindromo");
      }
      scanner.close();
    }
    
}
