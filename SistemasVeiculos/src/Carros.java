public class Carros {

        @Override
        public String toString() {
            return "----- Carros -----" +
                    " \nMarca = " + marca +
                    " \nModelo = " + modelo +
                    " \nAno = " + ano +
                    " \nAerofolio = " + aerofolio;
        }

        //atributos
        public String marca;
        public String modelo;
        public int ano;
        public String aerofolio;

        //construtor 1
        public Carros(String marca, String modelo, int ano, String aerofolio) {
            this.marca = marca;
            this.modelo = modelo;
            this.ano = ano;
            this.aerofolio = aerofolio;
        }

        //construtor 2
        public Carros(String marca, String modelo, int ano){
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

