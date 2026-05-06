package oriol.marcos.ra1.aea12.p02;

import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.CompletableFuture;

public class CalculLloguerEnParalelSenseRetorn {

    private static final List<Immoble> llistaCompartida = new ArrayList<>();

    public static void main(String[] args) {

        System.out.println("=== Exemple 2: CompletableFuture amb Runnable (sense retorn) ===");

        List<Immoble> immobles = List.of(
                new Immoble(1, "Carrer Major 10", "Pis", 1200, 19.0, 5.0),
                new Immoble(2, "Plaça Catalunya 5", "Local", 2500, 19.0, 10.0),
                new Immoble(3, "Avinguda Diagonal 50", "Garatge", 150, 19.0, 2.0)
        );

        List<CompletableFuture<Void>> futures = new ArrayList<>();

        for (Immoble i : immobles) {
            futures.add(calcularIngresNetSenseRetorn(i));
        }

        CompletableFuture.allOf(futures.toArray(new CompletableFuture[0])).join();

        System.out.println("\nLlista compartida:");
        synchronized (llistaCompartida) {
            llistaCompartida.forEach(System.out::println);
        }

        System.out.println("Execució finalitzada.");
    }
    private static CompletableFuture<Void> calcularIngresNetSenseRetorn(Immoble i) {
        return CompletableFuture.runAsync(() -> {
            i.calcularIngresNet();

            synchronized (llistaCompartida) {
                llistaCompartida.add(i);
            }
        });
    }
}