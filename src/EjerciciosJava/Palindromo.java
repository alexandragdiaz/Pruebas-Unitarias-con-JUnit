package EjerciciosJava;

import javax.sound.midi.Soundbank;
import java.sql.SQLOutput;

public class Palindromo {
    public static boolean esPalindromo(String texto) {
        for (int i = 0; i < texto.length() / 2; i++) {

            if  (texto.charAt(i) != texto.charAt(texto.length() -1- i)) {
                return false;
            }
        }
        return true;
    }
    public static void main(String[] args) {
        System.out.println(esPalindromo("radar")); // true
        System.out.println(esPalindromo("java"));
    }
}
