public class Bicicleta {

        public String toString() {
            return "----- Bicicletas -----" +
                    " \nMarca = " + marca +
                    " \nModelo = " + modelo +
                    " \nAno = " + cor +
                    " \nTamanho = " + tamanho;
        }

        //atributos
        public String marca;
        public String modelo;
        public String cor;
        public String tamanho;

        //construtor 1
        public Bicicleta(String marca, String modelo, String cor, String tamanho) {
            this.marca = marca;
            this.modelo = modelo;
            this.cor = cor;
            this.tamanho = tamanho;
        }

        //construtor 2
        public Bicicleta(String marca, String modelo, String cor){
            this.marca = marca;
            this.modelo = modelo;
            this.cor = cor;
        }

        //metodo
        public String Acelerar(){
            return "Estou Andando";
        }
        public String Freiar(){
            return "Parei";
        }
    }

