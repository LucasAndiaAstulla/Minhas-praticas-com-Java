package pckveiculos;

public class Veiculo implements Comparable {
    private String placa, marca, modelo;
    private int ano;

    public Veiculo(String placa, String marca, String modelo, int ano) {
        this.placa = placa;
        this.marca = marca;
        this.modelo = modelo;
        this.ano = ano;
    }

    public String getPlaca() {
        return placa;
    }

    public void setPlaca(String placa) {
        this.placa = placa;
    }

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
        this.ano = ano;
    }

    @Override
    public String toString() {
        return "Veículo{" + "placa=" + placa + ", marca=" + marca + ", modelo=" + modelo + ", ano=" + ano + '}';
    }
    
    public int compareTo(Object outro) {  
        //Para ter uma lista ordenada pelas placas dos veículos
        Veiculo ve = (Veiculo)outro;
        if(getPlaca().compareToIgnoreCase(ve.getPlaca()) < 0)return -1;
           else if (getPlaca().compareToIgnoreCase(ve.getPlaca()) == 0)return 0;
             else return 1;
    }
    
}
