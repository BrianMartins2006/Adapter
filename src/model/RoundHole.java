package model;

public class RoundHole {
	  private double radius;

	    public RoundHole(double radius) {
	        this.radius = radius;
	    }

	    public double getRadius() {
	        return radius;
	    }

	    /**
	     * Verifica se o pino cabe no buraco.
	     * @param peg O pino a ser verificado (deve ser compatível com RoundPeg).
	     * @return true se encaixar, false caso contrário.
	     */
	    public boolean fits(RoundPeg peg) {
	        return this.getRadius() >= peg.getRadius();
	    }
	}

	/**
	 * Classe Compatível: RoundPeg (Pino Redondo)
	 * Define a interface que o RoundHole espera (método getRadius).
	 */


