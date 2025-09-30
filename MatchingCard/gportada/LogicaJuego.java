
package gportada;

import java.util.Random;

public class LogicaJuego {
    public int[] getCardNumbers(int cantidad) {
        int[] numbers = new int[cantidad];
        int count = 0;
        
        while (count < cantidad) {
            Random r = new Random();
            int na = r.nextInt(cantidad / 2) + 1; // Asegura pares
            int nvr = 0;

            for (int i = 0; i < count; i++) { // Debe recorrer hasta `count`
                if (numbers[i] == na) {
                    nvr++;
                }
            }
            if (nvr < 2) { // Permite solo dos repeticiones
                numbers[count] = na;
                count++;
            }
        }
        return numbers;
    }
}

