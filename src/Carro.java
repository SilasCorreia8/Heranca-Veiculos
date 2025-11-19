
public class Carro extends Veiculo {
    
    private int numeroPortas;
    private String tipoCombustivel;
    
    public Carro(String marca, String modelo, int ano, double valor,
            int numeroPortas, String tipoCombustivel) {
        
        super(marca, modelo, ano, valor);
        setNumeroPortas(numeroPortas);
        this.tipoCombustivel = tipoCombustivel;
    }

    //Metodos
    public int getNumeroPortas() {
        return numeroPortas;
    }

    public void setNumeroPortas(int numeroPortas) {
        this.numeroPortas = (numeroPortas < 0 || numeroPortas > 4) ? 0: numeroPortas;
    }

    public String getTipoCombustivel() {
        return tipoCombustivel;
    }

    public void setTipoCombustivel(String tipoCombustivel) {
        this.tipoCombustivel = tipoCombustivel;
    }
    
    public double ipva() {
        
        if(super.getAno() > 2018) {
            return super.getValor() * 0.04;
        } else {
            return super.getValor() * 0.02;
        }
        
    }
    
    @Override
    public String toString() {
        
        return String.format("%s \n%s: %s \n%s: %s \n%s: %.2f", 
                super.toString(),
                "Portas", numeroPortas,
                "Combustivel", tipoCombustivel,
                "IPVA", ipva());
        
    }
    
    
}
