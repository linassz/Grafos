package src;
import java.util.*;


public class Grafo {
    // lista de adjacências: cada vertice aponta para suas arestas.
    private Map<String, List<Aresta>> adjacencia = new HashMap<>();

    // Adciona um vertice ao grafo.
    public void adicionarVertice(String nome) {
        adjacencia.putIfAbsent(nome, new ArrayList<>());
    }

    // Adiciona uma aresta (o grafo é não direcionado, ou seja ele vai e volta)
    public void adicionarAresta(String origem, String destino, int peso){
        adjacencia.get(origem).add(new Aresta(destino, peso));
        adjacencia.get(destino).add(new Aresta(destino, peso));
    }

    // Retorna a lista de vizinhos de um vértices.
    public List<Aresta> getAdjacentes(String vertice){
        return adjacencia.getOrDefault(vertice, new ArrayList<>());
    }

    public Set<String> getVertices(){
        return adjacencia.keySet();
    }
}
