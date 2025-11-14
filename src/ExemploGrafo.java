package src;
public class ExemploGrafo {

    public static Grafo criarGrafo() {
        Grafo g = new Grafo();

        // cria vértices A, B, C ... X, Y
        for (char c = 'A'; c <= 'Z'; c++) {
            g.adicionarVertice(String.valueOf(c));
        }

        // Arestas do mapa da atividade
        g.adicionarAresta("A","B",300);
        g.adicionarAresta("A","C",317);
        g.adicionarAresta("A","V",370);
        g.adicionarAresta("A","X",107);

        g.adicionarAresta("B","C",47);

        g.adicionarAresta("C","D",62);
        g.adicionarAresta("C","H",141);

        g.adicionarAresta("D","E",13);
        g.adicionarAresta("E","F",8);
        g.adicionarAresta("E","G",230);

        g.adicionarAresta("F","Y",138);
        g.adicionarAresta("G","J",153);

        g.adicionarAresta("H","Y",138);

        g.adicionarAresta("J","K",512);
        g.adicionarAresta("K","L",135);
        g.adicionarAresta("L","M",50);
        g.adicionarAresta("M","N",187);
        g.adicionarAresta("N","O",108);
        g.adicionarAresta("O","P",82);
        g.adicionarAresta("P","Q",215);
        g.adicionarAresta("Q","R",97);
        g.adicionarAresta("R","S",33);

        g.adicionarAresta("S","V",38);
        g.adicionarAresta("S","T",207);

        g.adicionarAresta("T","U",22);
        g.adicionarAresta("U","V",210);
        g.adicionarAresta("U","X",107);

        return g;
    }
}
