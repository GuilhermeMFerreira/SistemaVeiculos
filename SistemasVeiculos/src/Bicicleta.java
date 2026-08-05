public class Bicicleta {

        public String toString() {
            return "----- Bicicletas -----" +
                    " \nMarca = " + marca +
                    " \nModelo = " + modelo +
                    " \nAno = " + cor;
        }

        //atributos
        public String marca;
        public String modelo;
        public String cor;

        //construtor 1
        public Bicicleta(String marca, String modelo, String cor) {
            this.marca = marca;
            this.modelo = modelo;
            this.cor = cor;
        }

        //construtor 2
        public Bicicleta(String marca, String modelo){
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

