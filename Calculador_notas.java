import java.util.Arrays;
import java.util.Scanner;

public class Calculador_notas {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        float[] Notas = new float[3];
        float promedio;
        String categoria;
        String tendencia;


        for (int i = 0; i < 3; i++) {
            Notas[i] = pedirNota(scanner, i + 1);
        }

        promedio = calcularPromedio(Notas);
        categoria = clasificarPromedio(promedio);
        tendencia=Tendencia(Notas);
        float[] masBaja_masAlta = notaBaja_Alta(Notas);
        float notaMinima = masBaja_masAlta[0];
        float notaMaxima = masBaja_masAlta[1];
        

        System.out.println("\n--- Resultados ---");
        System.out.printf("Notas ingresadas: "+ Arrays.toString(Notas)+ "\n");
        System.out.printf("Promedio: "+ promedio + "\n");
        System.out.println("Clasificación: " + categoria);
        System.out.printf("Nota más baja: "+ notaMinima + "\n");
        System.out.printf("Nota más alta: "+ notaMaxima + "\n");
        System.out.println("Tendencia: "+ tendencia + "\n");
    }


    private static float pedirNota(Scanner scanner, int numeroNota) {
        float nota;
        while (true) {
            System.out.print("Ingrese la nota " + numeroNota + " (Valor entre 0 y 5): ");
            if (scanner.hasNextFloat()) {
                nota = scanner.nextFloat();
                if (nota >= 0 && nota <= 5) {
                    break;
                }else{
                    System.out.println("Nota fuera de rango. Intente nuevamente.");
                }
            } else {
                System.out.println("Entrada inválida. Debe ser un número decimal.");
                scanner.next();
            }
        }
        return nota;
    }

    private static float calcularPromedio(float[] Notas) {
        float suma = 0;
        int tamaño_notas=Notas.length;
        for (float nota : Notas) {
            suma += nota;
        }
        return suma / tamaño_notas;
    }

    private static String clasificarPromedio(float promedio) {
        if (promedio >= 4.5) {
            return "Sobresaliente";
        } else if (promedio >= 3.5 && promedio <=4.4) {
            return "Bueno";
        } else if (promedio >= 3 && promedio <=3.4) {
            return "Regular";
        } else {
            return "Deficiente";
        }
    }

    private static float[] notaBaja_Alta(float []Notas){
        float maxNota = Notas[0];
        float minNota = Notas[0];
        float[]ArrayNotas=new float[2];

        for (int i = 1; i < Notas.length; i++) {
            if (Notas[i] > maxNota) {
                maxNota = Notas[i];
            }
            if (Notas[i] < minNota) {
                minNota = Notas[i];
            }
        }
        ArrayNotas[1]=maxNota;
        ArrayNotas[0]=minNota;
        return ArrayNotas;
    }


    private static String Tendencia(float[] Notas){
        String tendencia;
        //if(Notas[0]<=Notas[1] && Notas[1]<=Notas[2])
        if(Notas[0]<Notas[1] && Notas[1]<Notas[2]){
            tendencia="Mejorando";
        }
        else if(Notas[0]>=Notas[1] && Notas[1]>=Notas[2]){
            tendencia="Empeorando";
        }else
            tendencia="Inestable";

        return tendencia;
        }
    }



