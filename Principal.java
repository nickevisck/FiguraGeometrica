
import javax.swing.*;

public class Principal {
    
     public static void main(String[] args){
    }
    private String cor;

    public Principal() {
        this("");
    }

    public Principal(String cor){
        setCor(cor);
    }

    public String getCor() {
        return cor;
    }

    public void setCor(String cor) {
        this.cor = cor;
    }

    public void leitura() {
        setCor(JOptionPane.showInputDialog("Digite a Cor"));
    }

    public void imprimir() {
        JOptionPane.showMessageDialog(null, "A cor é " + getCor());
    }

    public String paraString() {
        return ("Cor : " + getCor());
    }
}
