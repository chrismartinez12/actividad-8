package martinez;

public class main {

	public static void main(String[] args) {
		 Guerrero Guerrero1 = new Guerrero("melli",  1, 10, 2, "espada");

		 Guerrero Guerrero2 = new Guerrero("chris",  1, 10, 2, "katana");
		
		 System.out.println("info inicial:");
		 
		 Guerrero1.mostrarInfo();
		 Guerrero2.mostrarInfo();
		 
		 System.out.println("ataque:");
		 
		 Guerrero1.atacar(Guerrero2);
		 Guerrero2.atacar(Guerrero1);
		 
		 System.out.println("info actualizada despues del ataque:");
		 Guerrero1.mostrarInfo();
		 Guerrero2.mostrarInfo();
		 
		 System.out.println("subida de nivel:");
		 
		 Guerrero1.subirNivel();
		 Guerrero2.subirNivel();
		 
		 System.out.println("info actualizada despues de subir de nivel:");
		 Guerrero1.mostrarInfo();
		 Guerrero2.mostrarInfo();
	}

}
