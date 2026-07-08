package martinez;

public class Guerrero extends Personaje {
	private String arma ;

	

	public Guerrero(String nombre, int nivel, int hp, int ataque, String arma) {
	    super(nombre, nivel, hp, ataque);
	    this.arma = arma;
	}

	public String getArma() {
		return arma;
	}

	public void setArma(String arma) {
		this.arma = arma;
	}
    
	public void atacar(Personaje objetivo) {
	    objetivo.recibirDanio(getAtaque());
	}
	
	@Override
    public void mostrarInfo() {
        super.mostrarInfo();
        System.out.println("Arma: " + arma);
    }

    @Override
    public String toString() {
        return super.toString() + " Arma=" + arma;
    }
}