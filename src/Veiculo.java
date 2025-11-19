
public class Veiculo {
    
    private String marca;
    private String modelo;
    private int ano;
    private double valor;

    //Constructor
    public Veiculo(String marca, String modelo, int ano, double valor) {
        this.marca = marca;
        this.modelo = modelo;
        setAno(ano);
        setValor(valor);
    }

    //Metodos
    public String getMarca() {
        return marca;
    }

    public void setMarca(String marca) {
        this.marca = marca;
    }

    public String getModelo() {
        return modelo;
    }

    public void setModelo(String modelo) {
        this.modelo = modelo;
    }

    public int getAno() {
        return ano;
    }

    public void setAno(int ano) {
        this.ano = (ano < 1000 || ano > 2026) ? 0: ano;
    }

    public double getValor() {
        return valor;
    }

    public void setValor(double valor) {
        this.valor = (valor < 0) ? 0: valor;
    }
    
    @Override
    public String toString() {
        
        return String.format("%s: %s \n%s: %s \n%s: %s \n%s: %.2f", 
                "Marca", marca,
                "Modelo", modelo,
                "Ano", ano,
                "Valor", valor);
        
    }
    
    
}
