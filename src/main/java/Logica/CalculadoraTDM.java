package Logica;

import java.util.ArrayList;
import java.util.List;

public final class CalculadoraTDM {

    private CalculadoraTDM() { }

    public static String generarResultado(List<String> entradas, int ranuras) {
        if (entradas == null || entradas.isEmpty()) {
            throw new IllegalArgumentException("Se requiere al menos una entrada.");
        }
        if (ranuras < 1) {
            throw new IllegalArgumentException("El número de ranuras debe ser mayor que cero.");
        }

        List<String> unidades = new ArrayList<>();
        int maxLongitud = entradas.stream().mapToInt(String::length).max().orElse(0);
        for (int ronda = 0; ronda < maxLongitud; ronda++) {
            for (int i = 0; i < entradas.size(); i++) {
                String texto = entradas.get(i);
                if (ronda < texto.length()) {
                    unidades.add("E" + (i + 1) + ":" + texto.charAt(ronda));
                }
            }
        }
        if (unidades.isEmpty()) {
            throw new IllegalArgumentException("Escribe al menos un carácter en las entradas.");
        }

        int entradasCount = entradas.size();
        int bitsDireccion = entradasCount <= 1 ? 1 : (int) Math.ceil(Math.log(entradasCount) / Math.log(2));
        int totalCaracteres = unidades.size();
        int numTramas = (int) Math.ceil((double) totalCaracteres / ranuras);
        int relleno = (numTramas * ranuras) - totalCaracteres;
        int bitsReales = totalCaracteres * 8;
        int bitsDireccionTotal = totalCaracteres * bitsDireccion;
        int bitsPorTrama = (ranuras * 8) + (ranuras * bitsDireccion) + 1;
        
        StringBuilder salida = new StringBuilder();
        


        int indice = 0;
        for (int t = 1; t <= numTramas; t++) {
            String[] slots = new String[ranuras];
            for (int r = ranuras - 1; r >= 0; r--) {
                slots[r] = indice < unidades.size() ? "[" + unidades.get(indice++) + "]" : "[---]";
            }
            salida.append("Trama ").append(t).append(": ");
            for (String slot : slots) salida.append(slot).append(' ');
            salida.append("| Bit Tramado: ").append(t % 2 == 1 ? 0 : 1).append("]\n");
        }
        
        salida.append('\n').append("Ranuras de Tiempo: ").append(ranuras).append('\n')
                .append("Total de Tramas: ").append(numTramas).append('\n')
                .append("Caracteres Enviados: ").append(totalCaracteres).append('\n')
                .append("Bits Direccionamiento por Caractér: ").append(bitsDireccion).append('\n')
                .append("Bits de Direccionamiento Totales: ").append(bitsDireccionTotal).append('\n')
                .append("Bits de Tramado Totales: ").append(numTramas).append('\n')
                .append("Reales: ").append(bitsReales).append('\n')
                .append("Bits por Trama: ").append(bitsPorTrama).append('\n')
                .append("Bits de Relleno: ").append(relleno).append("\n\n");
        
        return salida.toString();

    }
}
