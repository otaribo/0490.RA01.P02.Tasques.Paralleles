package oriol.marcos.ra1.aea12.p02;

import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.CompletableFuture;

public class CalculLloguerEnParalelAmbRetorn {

    private static final List<Immoble> llistaCompartida = new ArrayList<>();

    public static void main(String[] args) {

        System.out.println("=== Exemple 1: CompletableFuture amb retorn ===");

        List<Immoble> immobles = List.of(
                new Immoble(1, "Carrer Major 10", "Pis", 1200, 19.0, 5.0),
                new Immoble(2, "Plaça Catalunya 5", "Local", 2500, 19.0, 10.0),
                new Immoble(3, "Avinguda Diagonal 50", "Garatge", 150, 19.0, 2.0)
        );

        List<CompletableFuture<Double>> futures = new ArrayList<>();

        for (Immoble i : immobles) {
            futures.add(calcularIngresNetRetornant(i));
        }

        CompletableFuture.allOf(futures.toArray(new CompletableFuture[0])).join();

        System.out.println("\nResultats retornats:");
        futures.forEach(f -> System.out.println("Ingrés net: " + f.join()));

        System.out.println("\nLlista compartida:");
        synchronized (llistaCompartida) {
            llistaCompartida.forEach(System.out::println);
        }
    }

    private static CompletableFuture<Double> calcularIngresNetRetornant(Immoble i) {
        return CompletableFuture.supplyAsync(() -> {
            i.calcularIngresNet();

            synchronized (llistaCompartida) {
                llistaCompartida.add(i);
            }

            return i.getIngresNet();
        });
    }
}