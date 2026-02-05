import java.io.File;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.io.PrintWriter;
import java.nio.file.Files;
import java.nio.file.Paths;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Scanner;

public class AtacDiccionari {
	int separacionsFitxer;
	String[] contrasenyesHash = {};
	
	public AtacDiccionari(int separacionsFitxer, String[] contrasenyesHash) {
		super();
		this.separacionsFitxer = separacionsFitxer;
		this.contrasenyesHash = contrasenyesHash;
	}

	private double LecturaFitxer() {
		double liniesALlegir = 0;
	    try (Scanner lectorFitxer = new Scanner(new File("diccionari.txt"))) {

	        int liniesDiccionari = 0;

	        if (lectorFitxer.hasNextInt()) {
	            liniesDiccionari = lectorFitxer.nextInt();
	            lectorFitxer.nextLine();
	        }
	        
	        System.out.println(liniesDiccionari);
	        liniesALlegir = (double) liniesDiccionari / this.separacionsFitxer;
	        
	    } catch (FileNotFoundException ex) {
	        System.out.println("No s'ha trobat cap fitxer.");
	    }
	    
		return liniesALlegir;
	}
	
	private void atacDiccionari() {
		int fils = this.separacionsFitxer;
		List<String> linies = new ArrayList<>();
		if (fils == 1) {
			try {
				linies = Files.readAllLines(Paths.get("diccionari.txt"));
			} catch (IOException e) {
				// TODO Auto-generated catch block
				for (String linia : linies) {
					for (int i = 0; i<this.contrasenyesHash.length; i++) {
						
						// Comprobació de si donen el mateix hash
						if (contrasenyesHash[i] == GeneradorHash.sha256(linia)) {
							String usuari = "Usuari " + i;
							escriureAFitxer(usuari, linia);
						}
					}
				}
				e.printStackTrace();
			}
		} else {
			
		}
	}
	
	private void escriureAFitxer(String usuari, String contrasenya) {
		PrintWriter fitxerSortida = null;
		try {
			fitxerSortida = new PrintWriter(new File("contrasenyes_resoltes"));
		} catch (FileNotFoundException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		
		fitxerSortida.println(usuari + " : " + contrasenya);
	}

	
}
