package Problema1;

import java.io.*;
import java.util.ArrayList;
import java.util.List;

public class ArchivoPrenda {

    private String rutaArchivo;

    public ArchivoPrenda(String rutaArchivo) {
        this.rutaArchivo = rutaArchivo;
    }

    public void guardarPrenda(Prenda prenda) {

        try (BufferedWriter bw = new BufferedWriter(
                new FileWriter(rutaArchivo, true))) {

            bw.write(prenda.toString());
            bw.newLine();

        } catch (IOException e) {
            System.out.println("Error al guardar prenda");
        }
    }

    public List<String> leerPrendas() {

        List<String> prendas = new ArrayList<>();

        try (BufferedReader br = new BufferedReader(
                new FileReader(rutaArchivo))) {

            String linea;

            while ((linea = br.readLine()) != null) {
                prendas.add(linea);
            }

        } catch (IOException e) {
            System.out.println("Error al leer archivo");
        }

        return prendas;
    }
}