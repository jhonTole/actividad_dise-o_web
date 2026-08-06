
public class App {
    public static void main(String[] args) throws Exception {

       Sum sumVector = new Sum();
       Primos primos = new Primos();
       
       sumVector.asignar();
       System.out.println("la suma de los elementos del vector es : " + sumVector.sumarNumeros());
        if (primos.esPrimo(sumVector.sumarNumeros())) {
            System.out.println(sumVector.sumarNumeros() + " es un número primo.");
        } else {
            System.out.println(sumVector.sumarNumeros() + " NO es un número primo.");
        }
    }
}
