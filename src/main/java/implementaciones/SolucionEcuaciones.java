/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package implementaciones;

import java.text.DecimalFormat;
import java.text.DecimalFormatSymbols;
import java.util.Locale;

/**
 *
 * @author Edith Ramirez
 */
    public class SolucionEcuaciones {
        private StringBuilder pasos;
        private DecimalFormat df6;
        private double[] lastEa = null; 

    public SolucionEcuaciones() {
        pasos = new StringBuilder();
        DecimalFormatSymbols dfs = new DecimalFormatSymbols(Locale.US);
        df6 = new DecimalFormat("0.000000", dfs);
    }

    public double[] eliminacionGauss(double[][] a) {
        pasos.setLength(0);
        pasos.append("Pasos - Eliminacion de Gauss\n\n");
        eliminacionAdelante(a);
        return sustitucionAtras(a);
    }

    private void eliminacionAdelante(double[][] a) {
        int n = a.length;
        for (int i = 0; i < n - 1; i++) {
            pivotea(a, i);
            for (int j = i + 1; j < n; j++) {
                double m = a[j][i] / a[i][i];
                pasos.append("R").append(j + 1).append(" = R").append(j + 1)
                        .append(" - ").append(df6.format(m))
                        .append(" * R").append(i + 1).append("  = ");
                for (int k = i; k <= n; k++) {
                    a[j][k] -= m * a[i][k];
                }
                pasos.append(filaToString(a[j])).append("\n");
            }
        }
    }

    private double[] sustitucionAtras(double[][] a) {
        int n = a.length;
        double[] x = new double[n];
        for (int i = n - 1; i >= 0; i--) {
            double suma = 0;
            for (int j = i + 1; j < n; j++) {
                suma += a[i][j] * x[j];
            }
            x[i] = (a[i][n] - suma) / a[i][i];
        }
        return x;
    }

    public double[] gaussJordan(double[][] a) {
        pasos.setLength(0);
        int n = a.length;
        double[] x = new double[n];
        pasos.append("Pasos - Gauss-Jordan\n\n");

        for (int i = 0; i < n; i++) {
            pivotea(a, i);
            double pivote = a[i][i];
            pasos.append("R").append(i + 1).append(" = R").append(i + 1)
                    .append(" / ").append(df6.format(pivote)).append("  = ");
            for (int k = 0; k <= n; k++) {
                a[i][k] /= pivote;
            }
            pasos.append(filaToString(a[i])).append("\n");

            for (int j = 0; j < n; j++) {
                if (j != i) {
                    double factor = a[j][i];
                    pasos.append("R").append(j + 1).append(" = R").append(j + 1)
                            .append(" - ").append(df6.format(factor))
                            .append(" * R").append(i + 1).append("  = ");
                    for (int k = 0; k <= n; k++) {
                        a[j][k] -= factor * a[i][k];
                    }
                    pasos.append(filaToString(a[j])).append("\n");
                }
            }
            pasos.append("\n");
        }

        for (int i = 0; i < n; i++) {
            x[i] = a[i][n];
        }
        return x;
    }

    private void pivotea(double[][] a, int i) {
        int n = a.length;
        int max = i;
        for (int j = i + 1; j < n; j++) {
            if (Math.abs(a[j][i]) > Math.abs(a[max][i])) max = j;
        }
        if (max != i) {
            double[] tmp = a[i];
            a[i] = a[max];
            a[max] = tmp;
        }
    }

    private String filaToString(double[] fila) {
        StringBuilder sb = new StringBuilder("[ ");
        for (int i = 0; i < fila.length; i++) {
            sb.append(df6.format(fila[i]));
            if (i < fila.length - 1) sb.append(" , ");
        }
        sb.append(" ]");
        return sb.toString();
    }

    public String getPasos() {
        return pasos.toString();
    }

    public String getResultados(double[] x) {
        StringBuilder sb = new StringBuilder();
        sb.append("Resultados:\n");
        for (int i = 0; i < x.length; i++) {
            sb.append("X").append(i + 1).append(" = ").append(df6.format(x[i])).append("\n");
        }
        return sb.toString();
    }

    public double[][] gaussSeidelCompleto(double[][] a, double eaMax, StringBuilder pasosOut) {
        int n = a.length;
        double[] x = new double[n];
        double[] ea = new double[n];
        double[] xv = new double[n];

        
        for (int i = 0; i < n; i++) {
            x[i] = 0.0;
            ea[i] = 1.0;
            xv[i] = 0.0;
        }

        pasosOut.setLength(0);
        pasosOut.append("Pasos - Gauss-Seidel\n\n");

        
        java.util.List<double[]> iteraciones = new java.util.ArrayList<>();

        int iter = 0;
        final int MAX_ITER = 10000;
        boolean terminar;

        do {
            iter++;
            terminar = true;
            pasosOut.append("Iteracion ").append(iter).append(":\n");

            for (int i = 0; i < n; i++) {
                xv[i] = x[i]; 
                double suma = 0.0;
                for (int j = 0; j < n; j++) if (j != i) suma += a[i][j] * x[j];

                if (Math.abs(a[i][i]) < 1e-14) {
                    pasosOut.append("Error: pivote (a[").append(i).append("][").append(i).append("]) es cero\n");
                    lastEa = ea.clone();
                    break;
                }

                x[i] = (a[i][n] - suma) / a[i][i];

                if (Math.abs(x[i]) > 1e-14) ea[i] = Math.abs((x[i] - xv[i]) / x[i]);
                else ea[i] = Math.abs(x[i] - xv[i]);
                pasosOut.append(String.format("  X%d = %s    EA%d = %s\n",
                        i + 1, df6.format(x[i]), i + 1, df6.format(ea[i])));
            }

            double[] fila = new double[n * 2];
            for (int i = 0; i < n; i++) {
                fila[i] = x[i];
                fila[i + n] = ea[i];
            }
            iteraciones.add(fila);

            for (double val : ea) if (val > eaMax) terminar = false;

            pasosOut.append("\n");
            if (iter >= MAX_ITER) {
                pasosOut.append("Advertencia: se alcanzo el limite de iteraciones (").append(MAX_ITER).append(")\n");
                break;
            }
        } while (!terminar);

        lastEa = ea.clone();

        double[][] resultado = new double[iteraciones.size()][n * 2];
        for (int i = 0; i < iteraciones.size(); i++) resultado[i] = iteraciones.get(i);

        pasosOut.append("Solucion aproximada tras ").append(iter).append(" iteraciones:\n");
        for (int i = 0; i < n; i++) {
            pasosOut.append("  X").append(i + 1).append(" = ").append(df6.format(x[i]))
                    .append("    EA").append(i + 1).append(" = ").append(df6.format(ea[i])).append("\n");
        }

        return resultado;
    }

    public double[] getLastEa() {
        return lastEa == null ? null : lastEa.clone();
    }

    public String getResultadosFinales(double[] x) {
        if (x == null) return "No hay resultados";
        StringBuilder sb = new StringBuilder();
        sb.append("Resultados finales del sistema:\n\n");
        for (int i = 0; i < x.length; i++) {
            sb.append("X").append(i + 1)
                    .append(" = ").append(df6.format(x[i]))
                    .append("\n");
        }
        return sb.toString();
    }
}