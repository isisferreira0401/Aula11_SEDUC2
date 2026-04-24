import static java.lang.IO.*;

void main() {
    int varN = Integer.parseInt(readln("Digite um número: "));

    if(varN >= 1 && varN <= 9){
        print("O valor está na faixa permitida!");
    } else {
        print("O valor está fora da faixa!");
    }

}