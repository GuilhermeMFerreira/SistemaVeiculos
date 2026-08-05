public class Caminhao {

        public String toString() {
            return "----- Caminhões -----" +
                    " \nMarca = " + marca +
                    " \nModelo = " + modelo +
                    " \nAno = " + ano;
        }

        //atributos
        public String marca;
        public String modelo;
        public int ano;

        //construtor 1
        public Caminhao(String marca, String modelo, int ano) {
            this.marca = marca;
            this.modelo = modelo;
            this.ano = ano;
        }

        //construtor 2
        public Caminhao(String marca, String modelo){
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

