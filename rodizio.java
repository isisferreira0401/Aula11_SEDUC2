import static java.lang.IO.*;

void main() {
    int placa = Integer.parseInt(readln("Digite o final da placa: "));

    if (placa == 1 || placa == 2){
        print("Segunda-feira!");
    }else if (placa == 3 || placa == 4){
    print("Terça-feira!");
} else if(placa == 5 || placa == 6){
    print("Quarta-feira!");
} else if(placa == 7 || placa == 8){
  print("Quinta-feira!");
} else if(placa == 9 || placa == 0){
 print("Sexta-feira!");
}
}