package Problema1;

import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

public class Prenda implements Comparable<Prenda> {

    private String modelo;
    private String tela;
    private double costoProduccion;
    private String genero;
    private String temporada;
    private List<Lote> listaLotes;

    public Prenda(String modelo, String tela, double costoProduccion,
                  String genero, String temporada) {

        this.modelo = modelo;
        this.tela = tela;
        this.costoProduccion = costoProduccion;
        this.genero = genero;
        this.temporada = temporada;
        this.listaLotes = new ArrayList<>();
    }

    public void agregarLote(Lote lote) {
        listaLotes.add(lote);
    }

    public void eliminarLote(Lote lote) {
        listaLotes.remove(lote);
    }

    public double calcularPrecioVenta() {
        return costoProduccion * 1.15;
    }

    public String getModelo() {
        return modelo;
    }

    public double getCostoProduccion() {
        return costoProduccion;
    }

    @Override
    public int compareTo(Prenda otra) {
        return this.modelo.compareTo(otra.modelo);
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (!(o instanceof Prenda)) return false;
        Prenda prenda = (Prenda) o;
        return Objects.equals(modelo, prenda.modelo);
    }

    @Override
    public int hashCode() {
        return Objects.hash(modelo);
    }

    @Override
    public String toString() {
        return "Prenda{" +
                "modelo='" + modelo + '\'' +
                ", tela='" + tela + '\'' +
                ", costoProduccion=" + costoProduccion +
                ", genero='" + genero + '\'' +
                ", temporada='" + temporada + '\'' +
                '}';
    }
}