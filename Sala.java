import java.util.ArrayList;

public class Sala {
    private Tipo tipo;
    private Predio predio;
    private ArrayList <Mesa> mesa;
    private int numero;
 
    public Tipo getTipo() {
        return tipo;
    }
    public void setTipo(Tipo tipo) {
        this.tipo = tipo;
    }
    public Predio getPredio() {
        return predio;
    }
    public void setPredio(Predio predio) {
        this.predio = predio;
    }
    public int getNumero() {
        return numero;
    }
    public void setNumero(int numero) {
        this.numero = numero;
    }
    public ArrayList<Mesa> getMesa() {
        return mesa;
    }
    public void setMesa(ArrayList<Mesa> mesa) {
        this.mesa = mesa;
    }

   

}