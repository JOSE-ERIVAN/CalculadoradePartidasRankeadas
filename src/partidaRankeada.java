
public class partidaRankeada {

    public static int[] soma(int vitorias, int derrotas) {
        int resultadoJogador = vitorias - derrotas;
        return new int[]{resultadoJogador};
    }

    public static void main(String[] args) {
        int[] saldoVitorias = soma(100, 10);
        String nivel;

        if (saldoVitorias[0] <= 10) {
            nivel = "Ferro";

        } else if (saldoVitorias[0] <= 20) {
            nivel = "Bronze";

        } else if (saldoVitorias[0] <= 50) {
            nivel = "Prata";

        } else if (saldoVitorias[0] <= 80) {
            nivel = "Ouro";

        } else if (saldoVitorias[0] <= 90) {
            nivel = "Diamante";

        } else if (saldoVitorias[0] <= 100) {
            nivel = "Lendário";

        } else {
            nivel = "Radiante";

        }
        System.out.println("O heroi tem saldo " + saldoVitorias[0] + " e está no nivel de " + nivel + ".");

    }
}
