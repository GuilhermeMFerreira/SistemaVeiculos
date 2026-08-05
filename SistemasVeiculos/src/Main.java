void main(){

    Moto moto1 = new Moto("motoum", "modeloum",1997);
    Moto moto2 = new Moto("motodois","modelodois");

    IO.println("-----------------");
    IO.println(moto1);
    IO.println("-----------------");
    IO.println(moto2);
    IO.println("------------------");

    Carros carro1 = new Carros("carroum", "modeloum",1998);
    Carros carro2 = new Carros("carrodois","modelodois");

    IO.println(carro1);
    IO.println("------------------");
    IO.println(carro2);
    IO.println("---------------------");

    Caminhao caminhao1 = new Caminhao("motoum", "modeloum",1999);
    Caminhao caminhao2 = new Caminhao("motodois","modelodois");

    IO.println(caminhao1);
    IO.println("---------------------");
    IO.println(caminhao2);
    IO.println("----------------------");

    Bicicleta bicicleta1 = new Bicicleta("bicicletaum", "modeloum","amarela");
    Bicicleta bicicleta2 = new Bicicleta("bicicletadois","modelodois");

    IO.println(bicicleta1);
    IO.println("----------------------");
    IO.println(bicicleta2);
    IO.println("----------------------");

}