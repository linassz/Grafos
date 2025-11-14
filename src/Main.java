package src;

import java.util.*;

public class Main {

    public static void main(String[] args) {

        Grafo grafo = ExemploGrafo.criarGrafo();
        Scanner teclado = new Scanner(System.in);

        System.out.println("===== MENOR CAMINHO ENTRE DOIS PONTOS =====");

        System.out.print("Digite o ponto inicial: ");
        String inicio = teclado.nextLine().trim().toUpperCase();

        System.out.print("Digite o ponto final: ");
        String fim = teclado.nextLine().trim().toUpperCase();

        Map<String, String> anterior = new HashMap<>();

        // roda dijkstra
        Map<String, Integer> dist = Dijkstra.menorDistancia(grafo, inicio, anterior);

        // pega caminho
        List<String> caminho = Dijkstra.reconstruirCaminho(fim, anterior);

        System.out.println("\n► Menor caminho encontrado:");
        System.out.println(caminho);
        System.out.println("► Distância total: " + dist.get(fim) + " metros");
    }
    
}
