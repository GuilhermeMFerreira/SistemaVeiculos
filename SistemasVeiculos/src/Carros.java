public class Carros {

        @Override
        public String toString() {
            return "----- Carros -----" +
                    " \nMarca = " + marca +
                    " \nModelo = " + modelo +
                    " \nAno = " + ano;
        }

        //atributos
        public String marca;
        public String modelo;
        public int ano;

        //construtor 1
        public Carros(String marca, String modelo, int ano) {
            this.marca = marca;
            this.modelo = modelo;
            this.ano = ano;
        }

        //construtor 2
        public Carros(String marca, String modelo){
            this.marca = marca;
            this.modelo = modelo;
        }

        //metodo
        public String Acelerar(){
            return "Estou Andando";
        }
        public String Freiar(){
            return "Parei";
        }
    }

