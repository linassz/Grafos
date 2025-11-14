package src;
import java.util.*;

public class Dijkstra {
    public static Map<String, Integer> menorDistancia(Grafo grafo, String inicio, Map<String, String> anterior) {
     // guardando a menor distância de cada vértice  
        Map<String, Integer> dist = new HashMap<>();

// Inicializa as distâncias como infinito
        for (String v : grafo.getVertices()) {
            dist.put(v, Integer.MAX_VALUE);
            anterior.put(v, null);
        }

        // distância do início para ele mesmo é 0
        dist.put(inicio, 0);

        // fila de prioridade que sempre pega o menor caminho ainda não visitado
        PriorityQueue<String> fila = new PriorityQueue<>(Comparator.comparingInt(dist::get));
        fila.add(inicio);

        while (!fila.isEmpty()) {
            String atual = fila.poll();

            for (Aresta aresta : grafo.getAdjacentes(atual)) {
                int novaDist = dist.get(atual) + aresta.peso;

                // relaxamento: achou caminho menor → atualiza
                if (novaDist < dist.get(aresta.destino)) {
                    dist.put(aresta.destino, novaDist);
                    anterior.put(aresta.destino, atual);
                    fila.add(aresta.destino);
                }
            }
        }

        return dist;
    }

    // monta o caminho final usando o mapa "anterior"
    public static List<String> reconstruirCaminho(String destino, Map<String, String> anterior) {
        List<String> caminho = new ArrayList<>();

        for (String v = destino; v != null; v = anterior.get(v)) {
            caminho.add(v);
        }

        Collections.reverse(caminho);
        return caminho;
    }
}