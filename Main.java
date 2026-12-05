import java.util.ArrayList;

public class Main {
    public static void main(String[] args) {
        ArrayList<Integer> numeri = new ArrayList<>();
        int nCorrente = 0;
        int multiplo = 0;

        // ciclo che inserisce i numeri da 2 a 100
        for (int i = 0; i < 99; i++) {
            numeri.add(i + 2);
        }

        // ciclo che rimuove i multipli del numero primo corrente
        for (int i = 0; i < 99; i++) {
            nCorrente = numeri.get(i);

            if (nCorrente == 0) {
                continue;
            }

            for (int j = 2; j < 99; j++) {
                multiplo = nCorrente * j;

                if (multiplo <= 100) {
                    numeri.set(multiplo - 2, 0);
                    multiplo = 0;
                } else {
                    break;
                }
            }
        }

        // ciclo che rimuove gli zeri
        for (int i = numeri.size() - 1; i >= 0; i--) {
            if (numeri.get(i) == 0) {
                numeri.remove(i);
            }
        }

        System.out.println(numeri);
    }
}