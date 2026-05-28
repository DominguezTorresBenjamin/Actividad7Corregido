package Problema1;

import java.time.LocalDate;
import java.util.Collections;
import java.util.List;

public class Main {

    public static void main(String[] args) {

        Prenda p1 = new Prenda(
                "CAM001",
                "Algodon",
                120,
                "Masculino",
                "Invierno"
        );

        Prenda p2 = new Prenda(
                "PAN001",
                "Mezclilla",
                200,
                "Femenino",
                "Verano"
        );

        // Crear lotes
        Lote l1 = new Lote(
                1,
                50,
                LocalDate.now(),
                p1
        );

        Lote l2 = new Lote(
                2,
                30,
                LocalDate.now(),
                p2
        );

        // Asociar lotes
        p1.agregarLote(l1);
        p2.agregarLote(l2);

        // Mostrar datos
        System.out.println(p1);
        System.out.println(l1);

        // Cálculos
        System.out.println("Precio venta: "
                + p1.calcularPrecioVenta());

        System.out.println("Costo lote: "
                + l1.calcularCostoProduccion());

        System.out.println("Monto recuperación: "
                + l1.calcularMontoRecuperacion());

        // equals
        System.out.println("Equals:");
        System.out.println(p1.equals(p2));

        // compareTo
        System.out.println("CompareTo:");
        System.out.println(p1.compareTo(p2));

        // Archivos
        ArchivoPrenda archivoPrenda =
                new ArchivoPrenda("prendas.txt");

        ArchivoLote archivoLote =
                new ArchivoLote("lotes.txt");

        archivoPrenda.guardarPrenda(p1);
        archivoPrenda.guardarPrenda(p2);

        archivoLote.guardarLote(l1);
        archivoLote.guardarLote(l2);

        // Leer archivos
        System.out.println("\nPRNDAS GUARDADAS:");

        List<String> prendas =
                archivoPrenda.leerPrendas();

        for (String p : prendas) {
            System.out.println(p);
        }

        System.out.println("\nLOTES GUARDADOS:");

        List<String> lotes =
                archivoLote.leerLotes();

        for (String l : lotes) {
            System.out.println(l);
        }
    }
}