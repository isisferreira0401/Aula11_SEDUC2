import static java.lang.IO.*;

void main() {
    int varA = Integer.parseInt(readln("Digite varA: "));
    int varB = Integer.parseInt(readln("Digite varB: "));
    int varC = Integer.parseInt(readln("Digite varC: "));

    if (varA + varB + varC >= 100) {
        print("O resultado é esse: " + (varA + varB + varC));

    } else {
        print("Valor não encontrado!");
    }
}