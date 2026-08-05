public class Caminhao {

        public String toString() {
            return "----- Caminhões -----" +
                    " \nMarca = " + marca +
                    " \nModelo = " + modelo +
                    " \nAno = " + ano +
                    " \nBau = " + bau;
        }

        //atributos
        public String marca;
        public String modelo;
        public int ano;
        public String bau;




        //construtor 1
        public Caminhao(String marca, String modelo, int ano, String bau) {
            this.marca = marca;
            this.modelo = modelo;
            this.ano = ano;
            this.bau = bau;

        }

        //construtor 2
        public Caminhao(String marca, String modelo, int ano){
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

