
public class Caminhao extends Veiculo {
    
    private String nivelConforto;
    private double capacidadeCarga;
    private int numeroEixo;
    
    //Constructor
    public Caminhao(String marca, String modelo, int ano, double valor,
            String nivelConforto, double capacidadeCarga, int numeroEixo) {
        
        super(marca, modelo, ano, valor);
        this.nivelConforto = nivelConforto;
        setCapacidadeCarga(capacidadeCarga);
        setNumeroEixo(numeroEixo);
        
    }

    //Metodos
    public String getNivelConforto() {
        return nivelConforto;
    }

    public void setNivelConforto(String nivelConforto) {
        this.nivelConforto = nivelConforto;
    }

    public double getCapacidadeCarga() {
        return capacidadeCarga;
    }

    public void setCapacidadeCarga(double capacidadeCarga) {
        this.capacidadeCarga = (capacidadeCarga < 0) ? 0: capacidadeCarga;
    }

    public int getNumeroEixo() {
        return numeroEixo;
    }

    public void setNumeroEixo(int numeroEixo) {
        this.numeroEixo = (numeroEixo < 2 || numeroEixo > 5) ? 2: numeroEixo;
    }
    
    public String tipoCaminhao() {
     
        if(numeroEixo == 2) {
            return "Caminhao Leve";
        } else if(numeroEixo == 3) {
            return "Caminhao Truck";
        } else if(numeroEixo == 4) {
            return "Caminhao Pesado";
        } else {
            return "Carreta";
        }
        
    }
    
    @Override
    public String toString() {
        
        return String.format("%s \n%s: %s \n%s: %.1f \n%s: %s \n%s: %s", 
                super.toString(),
                "Conforto", nivelConforto,
                "Capacidade", capacidadeCarga,
                "Eixo", numeroEixo,
                "Tipo", tipoCaminhao());
        
    }
   
    
}
