package model;

public class SquarePegAdapter extends RoundPeg{
	  private SquarePeg peg;

	    public SquarePegAdapter(SquarePeg peg) {
	        this.peg = peg;
	    }

	    /**
	     * Implementação do método da interface alvo (Target).
	     * Converte a largura do quadrado para o raio do círculo circunscrito.
	     */
	    @Override
	    public double getRadius() {
	        // R = (L * sqrt(2)) / 2
	        return (Math.sqrt(Math.pow((peg.getWidth() / 2), 2) * 2));
	    }
	}

	

