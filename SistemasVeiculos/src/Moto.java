    public class Moto {

    @Override
    public String toString() {
        return "----- Motos -----" +
                " \nMarca = " + marca +
                " \nModelo = " + modelo +
                " \nAno = " + ano +
                " \nPotencia = " + potencia +
                " cc";
    }

    //atributos
    public String marca;
    public String modelo;
    public int ano;
    public int potencia;


    //construtor 1
    public Moto(String marca, String modelo, int ano, int potencia) {
        this.marca = marca;
        this.modelo = modelo;
        this.ano = ano;
        this.potencia = potencia;
    }

    //construtor 2
    public Moto(String marca, String modelo, int ano){
            this.marca = marca;
            this.modelo = modelo;
            this.ano = ano;
    }

    //metodo
    public String Acelerar(){
        return "Estou Andando";
    }
    public String Freiar(){
        return "Parei";
    }
}
