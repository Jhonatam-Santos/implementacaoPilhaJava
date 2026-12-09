
public class Pilha {
    private No topo;

    public No getTopo() {
        return topo;
    }

    public void setTopo(No no) {
        this.topo = no;
    }

    public void push(int valor) {
        No no = new No(valor);
        no.setProximo(null);
        No anterior = getTopo();
        anterior.setProximo(no);
        setTopo(no);
    }
}
