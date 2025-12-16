package view;

import model.RoundHole;
import model.RoundPeg;
import model.SquarePeg;
import model.SquarePegAdapter;

public class Main {
    public static void main(String[] args) {
        RoundHole hole = new RoundHole(5);
        RoundPeg rpeg = new RoundPeg(5);

        // Teste com objeto compatível
        if (hole.fits(rpeg)) {
            System.out.println("Pino redondo de raio 5 encaixa no buraco de raio 5.");
        }

        // 2. Criação dos objetos incompatíveis
        SquarePeg smallSqPeg = new SquarePeg(2);
        SquarePeg largeSqPeg = new SquarePeg(20);

        // hole.fits(smallSqPeg); // ERRO DE COMPILAÇÃO: Tipos incompatíveis.

        // 3. Uso do Adaptador
        // Envolvemos os pinos quadrados com o adaptador
        SquarePegAdapter smallSqPegAdapter = new SquarePegAdapter(smallSqPeg);
        SquarePegAdapter largeSqPegAdapter = new SquarePegAdapter(largeSqPeg);

        // Agora podemos passar os adaptadores para o método fits
        if (hole.fits(smallSqPegAdapter)) {
            System.out.println("Pino quadrado de largura 2 encaixa no buraco de raio 5.");
        }

        if (!hole.fits(largeSqPegAdapter)) {
            System.out.println("Pino quadrado de largura 20 não encaixa no buraco de raio 5.");
        }
    }
}
