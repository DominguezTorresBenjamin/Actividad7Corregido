package Problema1;

import java.io.*;
import java.util.ArrayList;
import java.util.List;

public class ArchivoLote {

    private String rutaArchivo;

    public ArchivoLote(String rutaArchivo) {
        this.rutaArchivo = rutaArchivo;
    }

    public void guardarLote(Lote lote) {

        try (BufferedWriter bw = new BufferedWriter(
                new FileWriter(rutaArchivo, true))) {

            bw.write(lote.toString());
            bw.newLine();

        } catch (IOException e) {
            System.out.println("Error al guardar lote");
        }
    }

    public List<String> leerLotes() {

        List<String> lotes = new ArrayList<>();

        try (BufferedReader br = new BufferedReader(
                new FileReader(rutaArchivo))) {

            String linea;

            while ((linea = br.readLine()) != null) {
                lotes.add(linea);
            }

        } catch (IOException e) {
            System.out.println("Error al leer archivo");
        }

        return lotes;
    }
}