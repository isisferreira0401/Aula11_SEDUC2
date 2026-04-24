import static java.lang.IO.*;

void main() {
    int via = Integer.parseInt(readln("Digite a velocidade da via: "));
    int velocidade =  Integer.parseInt(readln("Digite a velocidade: "));

    if(velocidade <= via){
        print("Sem multa!");
    }else if (velocidade <= via + 20) {
        print("Multa leve!");
    } else {
        print("Multa grave!");
    }
}